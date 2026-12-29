# MFD-24-Mars

*Das Instrument MFD-24, einen Planeten weiter: der Sol eines Rovers auf einem 24-Stunden-Zifferblatt.*

[English](../../README.md) · [Français](README.fr.md) · **Deutsch** · [Italiano](README.it.md) · [日本語](README.ja.md) · [中文](README.zh.md)

Ein Zifferblatt, das die Zeit eines Ortes auf dem Mars hält — des **Jezero-Kraters**, in dem
Perseverance arbeitet, oder des **Gale-Kraters**, in dem Curiosity arbeitet — und die beiden Dinge,
nach denen sich der Tag eines Rovers tatsächlich richtet: wann die Erde am Himmel steht und wann ein
Orbiter darüber hinwegzieht, um die Daten nach Hause zu tragen. Gebaut für die Operatoren und die
unheilbar Neugierigen.

Es ist eine eigene App, die sich **neben** [MFD-24](https://github.com/amorroma1/mfd-24), dem
Erd-Zifferblatt, installiert, aus demselben Quellbaum. Wach-Timer, Totmannschalter und Logbuch
kommen unverändert mit und laufen in der Zeit des Rovers.

| Jezero-Krater, Sol 2082, kurz nach Mitternacht, Wache läuft |
|---|
| ![](../screenshots/mars.png) |

*Im Emulator, mit Live-Ephemeriden von JPL. Der Stundenzeiger hält Jezeros **mittlere
Ortssonnenzeit** (Local Mean Solar Time). Ein Sol dauert 24 h 39 m 35 s, und die Skala dehnt sich
mit. Das schattierte Band ist das Tageslicht des Sols. Die Zeigerspitze ist der Ort der Sonne auf
ihrem Tagbogen: Sie tritt beim physischen Sonnenaufgang in das Band ein und verlässt es beim
physischen Sonnenuntergang, eine eigene Sonnenmarke gibt es also nicht. Die grünen Linien
beiderseits der Minutenskala sind die Funkfenster: Der äußerste Ring ist die Erde am Himmel des
Rovers, die Linie innerhalb der Skala sind die Überflüge der Orbiter. Der rote Bogen ist die laufende Wache.*

**Wear OS 3 und 4 (API 30–33)**, wie das Erd-Zifferblatt. Gebaut und getragen auf einer TicWatch
Pro 3 Ultra (454 × 454). **Wear OS 5 und neuer nehmen Zifferblätter dieser Art nicht an**:
siehe [Kompatibilität](https://github.com/amorroma1/mfd-24/blob/main/docs/i18n/README.de.md#kompatibilität) im README des Erd-Zifferblatts.

*Kein Missionswerkzeug, kein Medizinprodukt, kein Ersatz für zertifizierte Ausrüstung. Geliefert
wie besehen, unter der GPL.*

**[APK herunterladen →](https://github.com/amorroma1/mfd-24-mars/releases/latest)** · **[Installationsanleitung →](INSTALL.de.md)**

---

## Das bekommen Sie

**Das Zifferblatt liest sich von außen nach innen, von der Erde zu Ihnen.** Der äußere Ring ist
die Erde am Himmel des Rovers; dann die Minutenskala, die Überflüge der Orbiter, das Tageslicht des
Kraters über den Stundenstrichen, Ihre eigene Wache als Bogen und in der Mitte die Ziffern mit den
Anzeigen.

| | |
|---|---|
| **Standort** | `JEZERO` oder `GALE` im Editor, jeweils mit seinem Rover darunter. Zifferblatt, Tageslicht, Funkfenster und Sol folgen der Wahl. |
| **Die Uhr des Rovers** | Der Stundenzeiger hält die mittlere Ortssonnenzeit des Kraters, eine Umdrehung pro Sol. Der Minutenzeiger zählt Marsminuten, etwas länger als unsere. |
| **Missions-Sol und Lichtlaufzeit** | `SOL 2041`, der Sol, den der Rover selbst seit seiner Landung zählt. Hinter einer Bodenstationsantenne `10:50`: die einfache Lichtlaufzeit zur Erde, live, in echten Minuten und Sekunden. |
| **Jahreszeit** | `JEZERO LS22`: der Krater und Ls, die vom Mars aus gesehene Länge der Sonne. Ls 0 ist die Frühlings-Tagundnachtgleiche des Nordens, 90 Sommer, 180 Herbst, 270 Winter. Die Staubsturmsaison reicht ungefähr von Ls 180 bis 330. |
| **Tageslicht** | Sonnenaufgang und -untergang aus der Rechenkette von Allison & McEwen (2000), dem Algorithmus hinter NASAs Mars24-Uhr. Die Marsbahn ist exzentrisch genug, um die Zeitgleichung um ±50 Minuten schwingen zu lassen, irdische Arithmetik würde also nicht reichen. Standardmäßig aus, unter `HIMMEL → NADIR`. |
| **Direktverbindung zur Erde** | Der äußerste Ring des Zifferblatts, außerhalb der Minutenskala, leuchtet, solange die Erde am Krater höher als 10° steht. Reine Himmelsmechanik, offline berechnet. In der Sonnenkonjunktion wird die Linie haarfein, und die Anzeige zeigt `CONJ`. Die Geometrie gilt weiterhin, aber die Sonne steht im Weg. |
| **Relaislinie** | Die Linie direkt innerhalb der Minutenskala markiert die Überflüge der Orbiter über den Krater, aus JPL-Horizons-Ephemeriden, die alle sechs Stunden abgerufen werden. MRO und TGO sind standardmäßig an; Mars Express lässt sich zuschalten. Gehen die Tabellen zu Ende, zeigt das Zifferblatt `NO EPHEMERIS` statt eines leeren Himmels. |
| **Bewegung** | Ein Kraterwechsel, und das Zifferblatt läuft in 3,2 Sekunden auf dem kurzen Weg um den Sol, ein Teil nach dem anderen wie Zahnräder mit Spiel: Zeiger und Wachbogen, dann die Direktverbindung zur Erde, dann das Tageslicht, dann die Relaisüberflüge. Always-on erwischt es nie auf halbem Weg. `ROLLZIFFERN`, standardmäßig aus, dreht jedes geänderte Zeichen auf einer eigenen Walze um. |
| **Aus MFD-24** | Der Wach-Timer und sein Bogen, der Totmannschalter mit SOS und Logbuch, das Senden des Logbuchs per QR-Code oder Ton, Zulu, der Akku, Always-on mit `AUTO`, Direct Boot. Alles in der Zeit des Rovers. |

<details>
<summary><b>Warum der Stundenzeiger die Sonne ist: die Arithmetik, für die unheilbar Neugierigen</b></summary>

<br>

Das Zifferblatt hält die mittlere Ortssonnenzeit des Kraters, aus dem Mars Sol Date:

```
MSD  = (JD_TT − 2451549.5) / 1.0274912517 + 44796 − 0.0009626
MTC  = 24 h × frac(MSD)                      mittlere Sonnenzeit am 0°-Meridian des Mars
LMST = MTC + λE / 15                         λE: östliche Länge des Kraters, in Grad
```

Der Winkel des Stundenzeigers ist die lineare Abbildung `θ(t) = LMST(t) / 24 × 360°`. Die Kanten
des Tageslichtbands sind **dieselbe Abbildung, angewandt auf die Zeitpunkte von Sonnenaufgang und
-untergang**. Setzt man `t = t_rise` ein, fallen beide Ausdrücke zusammen: Der Zeiger steht im
Moment des physischen Sonnenaufgangs auf der Morgenkante. Das gilt konstruktionsbedingt, mit der
Genauigkeit des Modells (Allison & McEwen 2000, auf Sekunden genau), nicht näherungsweise.

Dieselbe Identität zeigt, warum es auf diesem Zifferblatt keinen eigenen Sonnenpunkt geben kann.
Jede Marke, die beim Sonnenaufgang die Morgenkante und beim Sonnenuntergang die Abendkante berührt
und sich dazwischen stetig bewegt, muss wegen der Linearität der Abbildung in jedem Moment mit dem
Zeiger zusammenfallen. Sie könnte den Zeiger nur wiederholen. Die *wahre* Sonne weicht vom Zeiger
tatsächlich ab, um die Zeitgleichung des Mars:

```
EOT = 2.861° sin 2Ls − 0.071° sin 4Ls + 0.002° sin 6Ls − (ν − M)      ≈ ±50 min über ein Marsjahr
```

Ein Punkt für die wahre Sonne würde die Kanten des Bands an den Horizonten dann um genau diesen
Betrag verfehlen, denn das Band lebt in mittlerer Zeit. Eines der beiden Bilder musste gewählt
werden, und dieses Zifferblatt hat das gewählt, dessen Geometrie sich schließt.

**Wie die Arithmetik geprüft wurde.** Die Mars24-Kette ist durch beide durchgerechneten Beispiele
der NASA (Mars24-Algorithmusseite, NASA GISS) auf die veröffentlichten Stellen festgenagelt.
TT − UTC kommt aus der Schaltsekundentabelle, wie im entsprechenden Schritt von Mars24 selbst, und
nicht aus einer Konstanten. Der Ort der Erde am Himmel des Rovers wurde mit JPL Horizons verglichen
und stimmt auf 0,17° Höhe und 0,1 s Lichtlaufzeit überein.

</details>

**Beide Funklinien sind ein Blick vom Mars, vom Krater selbst aus: wo die Erde und die Orbiter an
*diesem* Himmel stehen, über *diesem* Horizont.** Sie sind Sichtbarkeitsfenster und nichts weiter.
Sie wissen nicht, ob eine Antenne des Deep Space Network für den Überflug gebucht ist, ob der Orbiter
über dem Standort eine Relaissitzung plant, was das Energie- und Wärmebudget des Rovers zulässt oder
wie die Horizontlinie aus dem Inneren eines Kraters aussieht. Der Horizont gilt als flach und die
Schwelle als glatte 10°. Die Linie sagt also *die Geometrie lässt es zu*. Das ist die Hälfte der
Frage, die eine Uhr am Handgelenk ehrlich und offline beantworten kann. Die andere Hälfte lebt in
der Missionsplanung, ändert sich täglich und wird in keiner Form veröffentlicht, der ein
Zifferblatt trauen könnte.

**Warum diese drei Orbiter.** MRO und TGO tragen den Großteil des Relaisverkehrs von der
Oberfläche. Auch Mars Express leitet weiter, seltener, wird also angeboten, bleibt aber aus. Zwei
stehen nicht mehr auf der Liste. Mars Odyssey ging der Treibstoff aus; die Sonde wurde am
7. Dezember 2026 nach fünfundzwanzig Jahren abgeschaltet, und JPL veröffentlicht nach diesem Tag
keine Bahn mehr dafür. Der Kontakt zu MAVEN ging am 6. Dezember 2025 verloren; die veröffentlichte
Bahn endet im März 2026.

Was dem Zifferblatt mit Absicht fehlt: Wetter, die Standortkennung, Sonnen- und Mondmarke und die
Einheitenzeilen. Ein Rover hat keinen METAR, der Erdmond steht nicht an seinem Himmel, und auf einem
Zifferblatt in mittlerer Zeit ist die einzige Sonne, die die Kanten des Bands beim echten Auf- und
Untergang berührt, der Stundenzeiger selbst. Standortindex und Zeitzonenraster sind gar nicht in
der APK, und der Build prüft, dass sie es nicht sind.

## Einstellungen

**Lange aufs Zifferblatt drücken, dann auf den Stift tippen.** Dieselben einklappbaren Abschnitte
wie bei MFD-24, beschnitten auf das, was der Mars braucht.

| Standort |
|---|
| ![](../screenshots/settings-location.png) |

- **Wache** und **Totmann**: genau wie bei MFD-24.
- **Standort**: `JEZERO` (Perseverance) oder `GALE` (Curiosity).
- **Messwerte**: was jeder Slot an der Nabe liest.
- **Himmel**: `NADIR`, dann ein Schalter pro Orbiter: `MRO`, `TGO`, `MARS EXPRESS`.
- **Anzeige**: Leuchtfarbe, Zifferblatt oben, Mitternachtsmarke, Always-on, `ROLLZIFFERN`.
- **Info**: Version, der Release-Check, das Repository als QR-Code, `HINWEISE`.

**[Jede Zeile, mit Begründung →](../DESIGN.md#settings)** ·
**[Wie das Mars-Zifferblatt funktioniert →](../DESIGN.md#the-mars-face-mfd-24-mars)**

## Installation

Wear OS hat keinen Bildschirm für Sideloading, also kommt die APK über ADB auf die Uhr. Mit
eingeschalteten Entwickleroptionen und WLAN-Debugging in den Einstellungen der Uhr:

1. `app-mars-release.apk` aus dem [aktuellen Release](https://github.com/amorroma1/mfd-24-mars/releases/latest) laden. Der SHA-256 steht in den
   Release-Notizen.
2. Einmal mit dem Port und dem Code koppeln, die die Uhr anzeigt, dann über ihren zweiten Port
   verbinden und installieren:

   ```
   adb pair 192.168.1.50:37000 123456
   adb connect 192.168.1.50:41234
   adb install -r app-mars-release.apk
   ```

3. Lange auf das aktuelle Zifferblatt drücken und MFD-24-Mars auswählen.

Kein Computer? Die [Installationsanleitung](INSTALL.de.md) kennt einen Weg nur mit dem Telefon und
eine Tabelle dessen, was schiefgeht und warum.

Das Zifferblatt hat ein eigenes Paket, `com.avdesign.mfd24.mars`, sitzt also neben MFD-24, und
keines rührt an die Einstellungen oder die Wache des anderen.

**Netzwerk.** Die Relaislinie braucht alle sechs Stunden den Dienst JPL Horizons,
`ssd.jpl.nasa.gov`. Alles andere, die Direktverbindung zur Erde eingeschlossen, wird auf der Uhr
berechnet. Das Zertifikat von JPL führt auf eine Wurzel, die jünger ist als der Trust Store von
API 30, also bringt die App genau diese eine öffentliche Wurzel mit, vertrauenswürdig für genau
diesen einen Host und sonst nichts.

**Berechtigungen.** Bei der Installation wird nichts angefragt. Die Anzeigen für Puls und
Schritte fragen nach ihrer Sensorberechtigung, wenn man sie auswählt. Die APK deklariert außerdem
den Standort, weil sie aus dem Quellbaum des Erd-Zifferblatts gebaut wird; das Mars-Zifferblatt hat
aber keinen Bildschirm, der danach fragt, also wird er nie erteilt.

## Bauen

```
git clone https://github.com/amorroma1/mfd-24-mars.git
cd mfd-24-mars
./gradlew :app:assembleMarsDebug
```

JDK 17+ und das Android-SDK. 329 JVM-Tests: `./gradlew :app:testMarsDebugUnitTest`. Derselbe Baum
baut mit `assembleEarthDebug` das Erd-Zifferblatt.

## Wie es entstanden ist

Entworfen, entschieden und getragen von einer Person, geschrieben mit Claude (Anthropic) als
Pair-Programmer. Jede Konstante, die sich messen ließ, wurde auf der Uhr gemessen statt hergeleitet,
jede Invariante ist durch einen Test festgehalten, und nichts wird veröffentlicht, was nicht am
Handgelenk gelaufen ist.

## Lizenz

GPL-3.0-or-later — siehe [LICENSE](../../LICENSE). Orbiter-Ephemeriden von
[JPL Horizons](https://ssd.jpl.nasa.gov/horizons/) (NASA/JPL, gemeinfrei). Marssonnenzeit nach
Allison & McEwen (2000), dem Algorithmus hinter der
[Mars24](https://www.giss.nasa.gov/tools/mars24/)-Uhr von NASA GISS.
