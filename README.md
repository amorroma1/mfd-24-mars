# MFD-24-Mars

*The MFD-24 instrument, one planet over: a rover's sol on a 24-hour dial.*

**English** · [Français](docs/i18n/README.fr.md) · [Deutsch](docs/i18n/README.de.md) · [Italiano](docs/i18n/README.it.md) · [日本語](docs/i18n/README.ja.md) · [中文](docs/i18n/README.zh.md)

A watch face that keeps the time of a place on Mars — **Jezero crater**, where Perseverance works,
or **Gale crater**, where Curiosity does — and the two things a rover's day actually runs on: when
Earth is in the sky, and when an orbiter passes overhead to carry the data home. Built for the
operators and the incurably curious.

It is a separate app that installs **beside** [MFD-24](https://github.com/amorroma1/mfd-24), the
Earth face, from the same source tree. The duty timer, the vigilance monitor and the incident log
come with it unchanged, running in the rover's time.

| Jezero crater, sol 2082, just after midnight, a watch under way |
|---|
| ![](docs/screenshots/mars.png) |

*On the emulator, with live ephemerides from JPL. The hour hand keeps Jezero's **Local Mean Solar
Time**. A sol is 24 h 39 m 35 s, and the scale stretches with it. The shaded band is the sol's
daylight. The hand's tip is the sun's place in its daily arc: it enters the band at the physical
sunrise and leaves it at the physical sunset, so there is no separate sun mark. The green lines
either side of the minute scale are the comm windows: the outermost ring is Earth in the rover's
sky, the line inside the scale is the orbiters' passes. The red arc is the watch under way.*

**Wear OS 3 and 4 (API 30–33)**, like the Earth face. Built and worn on a TicWatch Pro 3 Ultra
(454 × 454). **Wear OS 5 and newer refuse watch faces of this kind**: see
[Compatibility](https://github.com/amorroma1/mfd-24#compatibility) in the Earth face's README.

*Not a mission tool, not a medical device, not a substitute for certified equipment. Supplied as
is, under the GPL.*

**[Download the APK →](https://github.com/amorroma1/mfd-24-mars/releases/latest)** · **[Install guide →](docs/INSTALL.md)**

---

## What you get

**Read the dial from the outside in, from Earth to you.** The outer ring is Earth in the rover's
sky; then the minute scale, the orbiters' passes, the crater's daylight across the hour ticks, your
own watch as an arc, and at the centre the numerals and the readout.

| | |
|---|---|
| **Location** | `JEZERO` or `GALE` in the editor, each with its rover named underneath. The dial, the daylight, the comm windows and the sol all follow the choice. |
| **The rover's clock** | The hour hand keeps the crater's Local Mean Solar Time, one turn per sol. The minute hand counts Mars minutes, a little longer than ours. |
| **Mission sol and light time** | `SOL 2041`, the sol the rover itself counts from its landing. Behind a ground-station dish, `10:50`: the one-way light time to Earth, live, in real minutes and seconds. |
| **Season** | `JEZERO LS22`: the crater and Ls, the sun's longitude seen from Mars. Ls 0 is the northern spring equinox, 90 summer, 180 autumn, 270 winter. The dust-storm season runs roughly Ls 180–330. |
| **Daylight** | Sunrise and sunset from the Allison & McEwen (2000) chain, the algorithm behind NASA's Mars24 clock. Mars's orbit is eccentric enough to swing its equation of time through ±50 minutes, so no Earth arithmetic would do. Off by default, under `SKY → NADIR`. |
| **Direct-to-Earth line** | The dial's outermost ring, outside the minute scale, lights up for as long as Earth stands above 10° at the crater. It is pure celestial mechanics, computed offline. In solar conjunction the line thins to a hairline and the readout shows `CONJ`. The geometry still holds, but the sun is in the way. |
| **Relay line** | The line just inside the minute scale marks orbiter passes over the crater, from JPL Horizons ephemerides fetched every six hours. MRO and TGO are on by default; Mars Express is there to switch on. When the tables run out, the face shows `NO EPHEMERIS` rather than an empty sky. |
| **Motion** | Switch craters and the dial travels the short way round the sol over 3.2 seconds, one part after another like gears taking up play: the hands and the duty arc, then the direct-to-Earth line, then the daylight, then the relay passes. Always-on never catches it halfway. `ROLLING DIGITS`, off by default, turns each changed character on its own drum. |
| **From MFD-24** | The watch timer and its arc, the vigilance monitor with its SOS and incident log, the log export by QR or sound, Zulu, the battery, always-on with `AUTO`, direct boot. All of it in the rover's time. |

<details>
<summary><b>Why the hour hand is the sun: the arithmetic, for the incurably curious</b></summary>

<br>

The dial keeps the crater's Local Mean Solar Time, from the Mars Sol Date:

```
MSD  = (JD_TT − 2451549.5) / 1.0274912517 + 44796 − 0.0009626
MTC  = 24 h × frac(MSD)                      mean solar time at Mars's 0° meridian
LMST = MTC + λE / 15                         λE: the crater's east longitude, degrees
```

The hour hand's angle is the linear map `θ(t) = LMST(t) / 24 × 360°`. The daylight band's edges
are **the same map applied to the sunrise and sunset instants**. Substitute `t = t_rise` and the
two expressions coincide: the hand stands on the dawn edge at the moment of physical sunrise. That
holds by construction, to the accuracy of the model (Allison & McEwen 2000, good to seconds), not
approximately.

The same identity shows why a separate sun dot cannot exist on this dial. Any mark that touches
the dawn edge at sunrise and the dusk edge at sunset, and moves continuously between them, is
forced by the linearity of the map to coincide with the hand at every instant. It could only
restate the hand. The *true* sun does differ from the hand, by Mars's equation of time:

```
EOT = 2.861° sin 2Ls − 0.071° sin 4Ls + 0.002° sin 6Ls − (ν − M)      ≈ ±50 min over a Mars year
```

A true-sun dot would then miss the band's edges by exactly that amount at the horizons, because
the band lives in mean time. One of the two pictures had to be chosen, and this dial chose the one
whose geometry closes.

**How the arithmetic was checked.** The Mars24 chain is pinned by both of NASA's worked examples
(Mars24 algorithm page, NASA GISS) to the published digits. TT − UTC comes from the leap-second
table, as Mars24's own step does, rather than from a constant. Earth's place in the rover's sky
was compared against JPL Horizons and agrees within 0.17° of elevation and 0.1 s of light time.

</details>

**Both comm lines are a view from Mars, taken from the crater itself: where Earth and the
orbiters stand in *that* sky, above *that* horizon.** They are windows of visibility and nothing
more. They do not know whether a Deep Space Network antenna is booked for the pass, whether the
orbiter plans a relay session over the site, what the rover's power and thermal budget allow, or
what the skyline looks like from inside a crater. The horizon is taken as flat and the threshold as
a plain 10°. So the line says *the geometry allows it*. That is the half of the question a watch on
a wrist can answer honestly and offline. The other half lives in mission planning, changes daily,
and is not published in any form a dial could trust.

**Why these three orbiters.** MRO and TGO carry most of the surface relay traffic. Mars Express
relays too, less often, so it is offered but left off. Two are no longer in the list. Mars Odyssey
ran out of propellant and was shut down on 7 December 2026, after twenty-five years in orbit, and
JPL publishes no trajectory for it past that day. Contact with MAVEN was lost on 6 December 2025;
its published trajectory stops in March 2026.

What the face deliberately lacks: weather, the site lock, the sun and moon marks, and the unit
rows. A rover has no METAR, Earth's moon is not in its sky, and on a mean-time dial the only sun
that touches the band's edges at the real sunrise and sunset is the hour hand itself. The site
index and the time-zone grid are not in the APK at all, and the build checks that they are not.

## Settings

**Long-press the face, then tap the pencil.** The same collapsible sections as MFD-24, trimmed to
what Mars uses.

| Location |
|---|
| ![](docs/screenshots/settings-location.png) |

- **Duty control** and **Vigilance**: exactly as on MFD-24.
- **Location**: `JEZERO` (Perseverance) or `GALE` (Curiosity).
- **Readouts**: what each hub slot reads.
- **Sky**: `NADIR`, then one switch per orbiter: `MRO`, `TGO`, `MARS EXPRESS`.
- **Display**: palette, dial top, midnight mark, always-on, `ROLLING DIGITS`.
- **About**: version, the release check, the repository as a QR, `HINTS`.

**[Every row, with the reasoning →](docs/DESIGN.md#settings)** ·
**[How the Mars face works →](docs/DESIGN.md#the-mars-face-mfd-24-mars)**

## Install

Wear OS has no sideloading screen, so the APK goes in over ADB. With developer options and
wireless debugging switched on in the watch's settings:

1. Download `app-mars-release.apk` from the [latest release](https://github.com/amorroma1/mfd-24-mars/releases/latest). Its SHA-256 is in the release
   notes.
2. Pair once with the port and code the watch shows, then connect on its second port and install:

   ```
   adb pair 192.168.1.50:37000 123456
   adb connect 192.168.1.50:41234
   adb install -r app-mars-release.apk
   ```

3. Long-press the current face and pick MFD-24-Mars.

No computer? The [install guide](docs/INSTALL.md) has a phone-only route, and a table of what
goes wrong and why.

The face has its own package, `com.avdesign.mfd24.mars`, so it sits beside MFD-24 and neither
touches the other's settings or watch.

**Network.** The relay line needs the JPL Horizons service, `ssd.jpl.nasa.gov`, every six hours.
Everything else, the direct-to-Earth line included, is computed on the watch. JPL's certificate
chains to a root newer than the API 30 trust store, so the app carries that one public root,
trusted for that one host and nothing else.

**Permissions.** Nothing is asked for at install time. The pulse and step readouts ask for their
sensor permission when you pick them. The APK also declares location, because it is built from the
Earth face's tree, but the Mars face has no screen that asks for it, so it is never granted.

## Build

```
git clone https://github.com/amorroma1/mfd-24-mars.git
cd mfd-24-mars
./gradlew :app:assembleMarsDebug
```

JDK 17+ and the Android SDK. 329 JVM tests: `./gradlew :app:testMarsDebugUnitTest`. The same tree
builds the Earth face with `assembleEarthDebug`.

## How it was built

Designed, decided and worn by one person, written with Claude (Anthropic) as a pair-programmer.
Every constant that could be measured was measured on the watch rather than reasoned about, every
invariant is pinned by a test, and nothing ships that has not run on the wrist.

## Licence

GPL-3.0-or-later — see [LICENSE](LICENSE). Orbiter ephemerides from
[JPL Horizons](https://ssd.jpl.nasa.gov/horizons/) (NASA/JPL, public domain). Mars solar time after
Allison & McEwen (2000), the algorithm behind NASA GISS's
[Mars24](https://www.giss.nasa.gov/tools/mars24/) clock.
