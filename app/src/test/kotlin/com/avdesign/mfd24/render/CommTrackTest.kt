// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 R. Kravcov

package com.avdesign.mfd24.render

import com.avdesign.mfd24.style.StyleSchema
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * The comm lines' collision arithmetic, held against the shipped constants: the two tracks were
 * placed by hand into the only clear radial ground the dial has, and a casual nudge to any of
 * the five numbers involved would put a line through the ticks or the minute ring
 * on a wrist rather than in a diff.
 */
class CommTrackTest {

    @Test
    fun `the direct line rides the outer ring, outside the minute ticks and inside the glass`() {
        val innerEdge = Geometry.COMM_DTE_RADIUS - Geometry.COMM_STROKE / 2f
        val outerEdge = Geometry.COMM_DTE_RADIUS + Geometry.COMM_STROKE / 2f
        assertTrue("direct line touches the minute ticks", innerEdge > Geometry.TICK_MINUTE_OUTER)
        assertTrue("direct line runs off the screen", outerEdge < 1f)
        assertEquals(Geometry.RING_RADIUS, Geometry.COMM_DTE_RADIUS, 0f)
    }

    /**
     * What moved the direct line out: on the hour ticks' root it lay half a pixel from the duty
     * arc. Nothing the comm lines draw may come near the arc again.
     */
    @Test
    fun `both comm lines stand well clear of the duty arc`() {
        val dutyOuterEdge = Geometry.DUTY_ARC_RADIUS + StyleSchema.DUTY_ARC_WIDTH_FRACTION / 2f
        val relayInnerEdge = Geometry.COMM_RELAY_RADIUS - Geometry.COMM_STROKE / 2f
        assertTrue(relayInnerEdge - dutyOuterEdge > 0.1f)
    }

    @Test
    fun `the relay line stays between the cardinal tips and the minute ring`() {
        val innerEdge = Geometry.COMM_RELAY_RADIUS - Geometry.COMM_STROKE / 2f
        val outerEdge = Geometry.COMM_RELAY_RADIUS + Geometry.COMM_STROKE / 2f
        assertTrue("relay line touches the cardinal ticks", innerEdge >= Geometry.TICK_CARDINAL_OUTER)
        assertTrue("relay line touches the minute ring", outerEdge <= Geometry.TICK_MINUTE_INNER)
    }
}
