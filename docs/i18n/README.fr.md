# MFD-24-Mars

*L'instrument MFD-24, une planète plus loin : le sol d'un rover sur un cadran de 24 heures.*

[English](../../README.md) · **Français** · [Deutsch](README.de.md) · [Italiano](README.it.md) · [日本語](README.ja.md) · [中文](README.zh.md)

Un cadran qui tient l'heure d'un lieu de Mars — le **cratère Jezero**, où travaille Perseverance,
ou le **cratère Gale**, où travaille Curiosity — et les deux choses sur lesquelles tourne
réellement la journée d'un rover : quand la Terre est dans le ciel, et quand un orbiteur passe
au-dessus pour rapporter les données. Conçu pour les opérateurs et les incurables curieux.

C'est une application séparée qui s'installe **à côté** de [MFD-24](https://github.com/amorroma1/mfd-24),
le cadran terrestre, à partir du même arbre source. Le minuteur de quart, le dispositif d'homme
mort et le journal des incidents viennent avec, inchangés, à l'heure du rover.

| Cratère Jezero, sol 2082, peu après minuit, quart en cours |
|---|
| ![](../screenshots/mars.png) |

*Sur l'émulateur, avec des éphémérides JPL en direct. L'aiguille des heures tient le **temps solaire
moyen local** (Local Mean Solar Time) de Jezero. Un sol dure 24 h 39 min 35 s, et l'échelle
s'étire avec lui. La bande ombrée est la lumière du jour du sol. La pointe de l'aiguille est la
place du soleil dans son arc diurne : elle entre dans la bande au lever physique du soleil et en
sort au coucher physique, il n'y a donc pas de marque solaire séparée. Les lignes vertes de part
et d'autre de l'échelle des minutes sont les fenêtres de liaison : l'anneau extérieur, c'est la
Terre dans le ciel du rover ; la ligne à l'intérieur de l'échelle, les passages des orbiteurs. L'arc rouge est le quart en cours.*

**Wear OS 3 et 4 (API 30–33)**, comme le cadran terrestre. Conçu et porté sur une TicWatch Pro 3
Ultra (454 × 454). **Wear OS 5 et les versions suivantes refusent les cadrans de ce type** : voir
[Compatibilité](https://github.com/amorroma1/mfd-24/blob/main/docs/i18n/README.fr.md#compatibilité) dans le README du cadran terrestre.

*Ni outil de mission, ni dispositif médical, ni substitut d'un équipement certifié. Fourni tel
quel, sous GPL.*

**[Télécharger l'APK →](https://github.com/amorroma1/mfd-24-mars/releases/latest)** · **[Guide d'installation →](INSTALL.fr.md)**

---

## L'essentiel

**Le cadran se lit de l'extérieur vers l'intérieur, de la Terre jusqu'à vous.** L'anneau extérieur
est la Terre dans le ciel du rover ; viennent ensuite l'échelle des minutes, les passages des
orbiteurs, la lumière du jour du cratère sur les graduations des heures, votre propre quart en arc
et, au centre, les chiffres avec les lectures.

| | |
|---|---|
| **Site** | `JEZERO` ou `GALE` dans l'éditeur, chacun avec son rover nommé en dessous. Le cadran, la lumière du jour, les fenêtres de liaison et le sol suivent le choix. |
| **L'horloge du rover** | L'aiguille des heures tient le temps solaire moyen local du cratère, un tour par sol. L'aiguille des minutes compte des minutes martiennes, un peu plus longues que les nôtres. |
| **Sol de mission et temps-lumière** | `SOL 2041`, le sol que le rover compte lui-même depuis son atterrissage. Derrière une antenne de station sol, `10:50` : le temps de trajet aller de la lumière vers la Terre, en direct, en vraies minutes et secondes. |
| **Saison** | `JEZERO LS22` : le cratère et Ls, la longitude du soleil vue de Mars. Ls 0 est l'équinoxe de printemps de l'hémisphère nord, 90 l'été, 180 l'automne, 270 l'hiver. La saison des tempêtes de poussière couvre à peu près Ls 180–330. |
| **Lumière du jour** | Lever et coucher du soleil selon la chaîne de calcul d'Allison & McEwen (2000), l'algorithme derrière l'horloge Mars24 de la NASA. L'orbite de Mars est assez excentrique pour faire osciller son équation du temps de ±50 minutes : aucune arithmétique terrestre ne ferait l'affaire. Désactivé par défaut, sous `CIEL → NADIR`. |
| **Liaison directe avec la Terre** | L'anneau le plus extérieur du cadran, au-delà de l'échelle des minutes, s'allume tant que la Terre est à plus de 10° au-dessus du cratère. Pure mécanique céleste, calculée hors ligne. En conjonction solaire, la ligne s'amincit en un trait fin et l'affichage indique `CONJ`. La géométrie tient toujours, mais le soleil est dans le chemin. |
| **Ligne de relais** | La ligne juste à l'intérieur de l'échelle des minutes marque les passages des orbiteurs au-dessus du cratère, d'après des éphémérides JPL Horizons récupérées toutes les six heures. MRO et TGO sont activés par défaut ; Mars Express peut être ajouté. Quand les tables sont épuisées, le cadran affiche `NO EPHEMERIS` plutôt qu'un ciel vide. |
| **Mouvement** | Changez de cratère et le cadran fait le tour du sol par le chemin le plus court en 3,2 secondes, une pièce après l'autre comme des engrenages qui rattrapent leur jeu : les aiguilles et l'arc de quart, puis la liaison directe avec la Terre, puis la lumière du jour, puis les passages des relais. L'always-on ne le surprend jamais à mi-course. `CHIFFRES ROULANTS`, désactivé par défaut, fait tourner chaque caractère modifié sur son propre tambour. |
| **Hérité de MFD-24** | Le minuteur de quart et son arc, l'homme mort avec son SOS et son journal des incidents, l'export du journal par QR ou par son, Zulu, la batterie, l'always-on avec `AUTO`, le démarrage direct. Le tout à l'heure du rover. |

<details>
<summary><b>Pourquoi l'aiguille des heures est le soleil : l'arithmétique, pour les incurables curieux</b></summary>

<br>

Le cadran tient le temps solaire moyen local du cratère, à partir du Mars Sol Date :

```
MSD  = (JD_TT − 2451549.5) / 1.0274912517 + 44796 − 0.0009626
MTC  = 24 h × frac(MSD)                      temps solaire moyen au méridien 0° de Mars
LMST = MTC + λE / 15                         λE : longitude est du cratère, en degrés
```

L'angle de l'aiguille des heures est l'application linéaire `θ(t) = LMST(t) / 24 × 360°`. Les bords
de la bande de jour sont **la même application, appliquée aux instants du lever et du coucher du
soleil**. Substituez `t = t_rise` et les deux expressions coïncident : l'aiguille est sur le bord de
l'aube à l'instant du lever physique du soleil. Cela tient par construction, à la précision du
modèle près (Allison & McEwen 2000, à la seconde), et non approximativement.

La même identité montre pourquoi un point solaire séparé ne peut pas exister sur ce cadran. Toute
marque qui touche le bord de l'aube au lever et le bord du crépuscule au coucher, et se déplace
continûment entre les deux, est contrainte par la linéarité de l'application à coïncider avec
l'aiguille à chaque instant. Elle ne pourrait que répéter l'aiguille. Le soleil *vrai*, lui,
s'écarte bien de l'aiguille, de l'équation du temps de Mars :

```
EOT = 2.861° sin 2Ls − 0.071° sin 4Ls + 0.002° sin 6Ls − (ν − M)      ≈ ±50 min sur une année martienne
```

Un point pour le soleil vrai manquerait alors les bords de la bande d'exactement cette quantité aux
horizons, car la bande vit en temps moyen. Il fallait choisir l'une des deux images, et ce cadran a
choisi celle dont la géométrie se referme.

**Comment l'arithmétique a été vérifiée.** La chaîne Mars24 est calée sur les deux exemples
détaillés de la NASA (page de l'algorithme Mars24, NASA GISS), jusqu'aux chiffres publiés.
TT − UTC vient de la table des secondes intercalaires, comme dans l'étape correspondante de Mars24
elle-même, et non d'une constante. La place de la Terre dans le ciel du rover a été comparée à JPL
Horizons et concorde à 0,17° d'élévation et 0,1 s de temps-lumière près.

</details>

**Les deux lignes de liaison sont une vue depuis Mars, prise du cratère lui-même : là où la Terre et
les orbiteurs se tiennent dans *ce* ciel, au-dessus de *cet* horizon.** Ce sont des fenêtres de
visibilité et rien de plus. Elles ne savent pas si une antenne du Deep Space Network est réservée
pour le passage, si l'orbiteur prévoit une session de relais au-dessus du site, ce que permet le
budget énergétique et thermique du rover, ni à quoi ressemble la ligne d'horizon vue de l'intérieur
d'un cratère. L'horizon est supposé plat et le seuil fixé à 10° tout rond. La ligne dit donc *la
géométrie le permet*. C'est la moitié de la question à laquelle une montre au poignet peut répondre
honnêtement et hors ligne. L'autre moitié vit dans la planification de mission, change chaque jour
et n'est publiée sous aucune forme à laquelle un cadran pourrait se fier.

**Pourquoi ces trois orbiteurs.** MRO et TGO assurent l'essentiel du trafic de relais depuis la
surface. Mars Express relaie aussi, moins souvent ; il est donc proposé mais laissé désactivé. Deux
ne sont plus dans la liste. Mars Odyssey, à court d'ergols, a été éteint le 7 décembre 2026 après
vingt-cinq ans, et le JPL ne publie plus de trajectoire pour lui après ce jour. Le contact avec
MAVEN a été perdu le 6 décembre 2025 ; sa trajectoire publiée s'arrête en mars 2026.

Ce qui manque délibérément au cadran : la météo, l'accrochage de site, les marques solaire et
lunaire, et les lignes d'unités. Un rover n'a pas de METAR, la Lune de la Terre n'est pas dans son
ciel, et sur un cadran en temps moyen le seul soleil qui touche les bords de la bande au vrai lever
et au vrai coucher est l'aiguille des heures elle-même. L'index des sites et la grille des fuseaux
horaires ne sont pas du tout dans l'APK, et la compilation vérifie qu'ils n'y sont pas.

## Réglages

**Appui long sur le cadran, puis touchez le crayon.** Les mêmes sections repliables que MFD-24,
réduites à ce dont Mars se sert.

| Site |
|---|
| ![](../screenshots/settings-location.png) |

- **Quart** et **Homme mort** : exactement comme sur MFD-24.
- **Site** : `JEZERO` (Perseverance) ou `GALE` (Curiosity).
- **Relevés** : ce que montre chaque lecture de part et d'autre du moyeu.
- **Ciel** : `NADIR`, puis un interrupteur par orbiteur : `MRO`, `TGO`, `MARS EXPRESS`.
- **Affichage** : couleur lumineuse, haut du cadran, marque de minuit, always-on, `CHIFFRES ROULANTS`.
- **À propos** : version, le contrôle des versions, le dépôt en QR code, `AIDE`.

**[Chaque ligne, avec ses raisons →](../DESIGN.md#settings)** ·
**[Comment fonctionne le cadran martien →](../DESIGN.md#the-mars-face-mfd-24-mars)**

## Installation

Wear OS n'a pas d'écran de sideload : l'APK passe donc par ADB. Avec les options pour les
développeurs et le débogage sans fil activés dans les réglages de la montre :

1. Téléchargez `app-mars-release.apk` depuis la [dernière version](https://github.com/amorroma1/mfd-24-mars/releases/latest). Son SHA-256 figure dans
   les notes de version.
2. Appairez une fois avec le port et le code que la montre affiche, puis connectez-vous sur son
   second port et installez :

   ```
   adb pair 192.168.1.50:37000 123456
   adb connect 192.168.1.50:41234
   adb install -r app-mars-release.apk
   ```

3. Appuyez longuement sur le cadran actuel et choisissez MFD-24-Mars.

Pas d'ordinateur ? Le [guide d'installation](INSTALL.fr.md) décrit une voie avec le téléphone seul,
et un tableau de ce qui tourne mal et pourquoi.

Le cadran a son propre paquet, `com.avdesign.mfd24.mars`, et se place donc à côté de MFD-24 sans
que l'un touche aux réglages ou au quart de l'autre.

**Réseau.** La ligne de relais a besoin du service JPL Horizons, `ssd.jpl.nasa.gov`, toutes les six
heures. Tout le reste, liaison directe avec la Terre comprise, est calculé sur la montre. Le
certificat du JPL remonte à une racine plus récente que le magasin de confiance de l'API 30 :
l'application embarque donc cette seule racine publique, reconnue pour ce seul hôte et rien
d'autre.

**Permissions.** Rien n'est demandé à l'installation. Les lectures du pouls et des pas demandent
leur permission de capteur quand on les choisit. L'APK déclare aussi la localisation, parce qu'il
est construit depuis l'arbre du cadran terrestre ; mais le cadran martien n'a aucun écran qui la
demande, elle n'est donc jamais accordée.

## Compilation

```
git clone https://github.com/amorroma1/mfd-24-mars.git
cd mfd-24-mars
./gradlew :app:assembleMarsDebug
```

JDK 17+ et le SDK Android. 329 tests JVM : `./gradlew :app:testMarsDebugUnitTest`. Le même arbre
compile le cadran terrestre avec `assembleEarthDebug`.

## Comment il a été construit

Conçu, décidé et porté par une seule personne, écrit avec Claude (Anthropic) en binôme de
programmation. Chaque constante qui pouvait être mesurée l'a été sur la montre plutôt que déduite,
chaque invariant est fixé par un test, et rien n'est publié qui n'ait tourné au poignet.

## Licence

GPL-3.0-or-later — voir [LICENSE](../../LICENSE). Éphémérides des orbiteurs de
[JPL Horizons](https://ssd.jpl.nasa.gov/horizons/) (NASA/JPL, domaine public). Temps solaire
martien d'après Allison & McEwen (2000), l'algorithme derrière l'horloge
[Mars24](https://www.giss.nasa.gov/tools/mars24/) de la NASA GISS.
