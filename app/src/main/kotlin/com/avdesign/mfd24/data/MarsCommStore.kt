// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 R. Kravcov

package com.avdesign.mfd24.data

import android.content.Context
import android.content.SharedPreferences

/**
 * The relay-window cache, in device-protected storage for the same reason the telemetry cache
 * is: the face is direct-boot aware, and windows fetched yesterday are exactly what a rebooted,
 * still-locked watch should draw. Keyed per rover *and* per satellite — the windows are the
 * geometry of one site's sky, so a rover switch must not read the other site's passes, and each
 * satellite refreshes on its own clock. The satellite is its Horizons id, not its place in the
 * list: the list changes when a mission ends, and a key that was a position would then hand one
 * orbiter's passes to its neighbour. The positional keys of 0.2.1 and earlier are dropped once.
 */
class MarsCommStore(context: Context) {

    private val prefs: SharedPreferences = context
        .createDeviceProtectedStorageContext()
        .getSharedPreferences(NAME, Context.MODE_PRIVATE)

    init {
        val legacy = prefs.all.keys.filter { LEGACY_KEY.matches(it) }
        if (legacy.isNotEmpty()) {
            val edit = prefs.edit()
            for (key in legacy) edit.remove(key)
            edit.apply()
        }
    }

    fun saveWindows(rover: Int, satellite: String, packed: String, coverageUntilMillis: Long) {
        prefs.edit()
            .putString(windowsKey(rover, satellite), packed)
            .putLong(coverageKey(rover, satellite), coverageUntilMillis)
            .apply()
    }

    fun windows(rover: Int, satellite: String): String =
        prefs.getString(windowsKey(rover, satellite), "") ?: ""

    /** Until when the cached table for this rover and satellite says anything; 0 when never fetched. */
    fun coverageUntil(rover: Int, satellite: String): Long =
        prefs.getLong(coverageKey(rover, satellite), 0L)

    private fun windowsKey(rover: Int, satellite: String) = "w_${rover}_$satellite"

    private fun coverageKey(rover: Int, satellite: String) = "cov_${rover}_$satellite"

    private companion object {
        const val NAME = "mfd24_mars_comm"

        /** `w_0_1`, `cov_1_3`: a satellite by position. A Horizons id is negative, `w_0_-74`. */
        val LEGACY_KEY = Regex("(w|cov)_\\d+_\\d+")
    }
}
