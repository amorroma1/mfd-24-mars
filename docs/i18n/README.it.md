# MFD-24-Mars

*Lo strumento MFD-24, un pianeta più in là: il sol di un rover su un quadrante a 24 ore.*

[English](../../README.md) · [Français](README.fr.md) · [Deutsch](README.de.md) · **Italiano** · [日本語](README.ja.md) · [中文](README.zh.md)

Un quadrante che tiene l'ora di un luogo su Marte — il **cratere Jezero**, dove lavora
Perseverance, o il **cratere Gale**, dove lavora Curiosity — e le due cose su cui gira davvero la
giornata di un rover: quando la Terra è nel cielo, e quando un orbiter passa sopra la testa per
portare a casa i dati. Costruito per gli operatori e per gli inguaribili curiosi.

È un'app separata che si installa **accanto** a [MFD-24](https://github.com/amorroma1/mfd-24), il
quadrante terrestre, dallo stesso albero dei sorgenti. Il timer di guardia, il dispositivo uomo
morto e il giornale degli eventi arrivano con essa invariati, e girano all'ora del rover.

| Cratere Jezero, sol 2082, poco dopo mezzanotte, guardia in corso |
|---|
| ![](../screenshots/mars.png) |

*Sull'emulatore, con effemeridi JPL in diretta. La lancetta delle ore tiene il **tempo solare
medio locale** (Local Mean Solar Time) di Jezero. Un sol dura 24 h 39 m 35 s, e la scala si
allunga con esso. La banda ombreggiata è la luce del giorno del sol. La punta della lancetta è il
posto del sole nel suo arco diurno: entra nella banda all'alba fisica e ne esce al tramonto
fisico, quindi non c'è un segno solare a parte. Le linee verdi ai due lati della
scala dei minuti sono le finestre di collegamento: l'anello esterno è la Terra nel cielo del rover,
la linea all'interno della scala i passaggi degli orbiter. L'arco rosso è la guardia in corso.*

**Wear OS 3 e 4 (API 30–33)**, come il quadrante terrestre. Costruito e indossato su un TicWatch
Pro 3 Ultra (454 × 454). **Wear OS 5 e successivi rifiutano i quadranti di questo tipo**: vedi
[Compatibilità](https://github.com/amorroma1/mfd-24/blob/main/docs/i18n/README.it.md#compatibilità) nel README del quadrante terrestre.

*Non è uno strumento di missione, né un dispositivo medico, né un sostituto di apparecchiature
certificate. Fornito così com'è, sotto GPL.*

**[Scarica l'APK →](https://github.com/amorroma1/mfd-24-mars/releases/latest)** · **[Guida all'installazione →](INSTALL.it.md)**

---

## Cosa si ottiene

**Il quadrante si legge dall'esterno verso l'interno, dalla Terra a voi.** L'anello esterno è la
Terra nel cielo del rover; poi la scala dei minuti, i passaggi degli orbiter, la luce del giorno del
cratere sulle tacche delle ore, la vostra guardia come arco e, al centro, le cifre con le letture.

| | |
|---|---|
| **Luogo** | `JEZERO` o `GALE` nell'editor, ciascuno con il suo rover indicato sotto. Il quadrante, la luce del giorno, le finestre di collegamento e il sol seguono la scelta. |
| **L'orologio del rover** | La lancetta delle ore tiene il tempo solare medio locale del cratere, un giro per sol. La lancetta dei minuti conta minuti marziani, un po' più lunghi dei nostri. |
| **Sol di missione e tempo luce** | `SOL 2041`, il sol che il rover stesso conta dal suo atterraggio. Dietro un'antenna di stazione di terra, `10:50`: il tempo di volo della luce, sola andata, verso la Terra, in diretta, in minuti e secondi veri. |
| **Stagione** | `JEZERO LS22`: il cratere e Ls, la longitudine del sole vista da Marte. Ls 0 è l'equinozio di primavera dell'emisfero nord, 90 l'estate, 180 l'autunno, 270 l'inverno. La stagione delle tempeste di polvere va all'incirca da Ls 180 a 330. |
| **Luce del giorno** | Alba e tramonto dalla catena di calcolo di Allison & McEwen (2000), l'algoritmo dietro l'orologio Mars24 della NASA. L'orbita di Marte è abbastanza eccentrica da far oscillare la sua equazione del tempo di ±50 minuti, quindi nessuna aritmetica terrestre andrebbe bene. Spento per impostazione predefinita, sotto `CIELO → NADIR`. |
| **Canale diretto con la Terra** | L'anello più esterno del quadrante, oltre la scala dei minuti, si accende finché la Terra sta sopra i 10° al cratere. Pura meccanica celeste, calcolata offline. In congiunzione solare la linea si assottiglia a un filo e la lettura mostra `CONJ`. La geometria regge ancora, ma il sole è di mezzo. |
| **Linea dei relè** | La linea subito all'interno della scala dei minuti segna i passaggi degli orbiter sopra il cratere, dalle effemeridi JPL Horizons scaricate ogni sei ore. MRO e TGO sono accesi per impostazione predefinita; Mars Express si può accendere. Quando le tabelle si esauriscono, il quadrante mostra `NO EPHEMERIS` invece di un cielo vuoto. |
| **Movimento** | Cambiate cratere e il quadrante percorre il sol per la via più breve in 3,2 secondi, un pezzo dopo l'altro come ingranaggi che recuperano il gioco: le lancette e l'arco di guardia, poi il canale diretto con la Terra, poi la luce del giorno, poi i passaggi dei relè. L'always-on non lo coglie mai a metà. `CIFRE A RULLO`, spento di default, gira ogni carattere cambiato sul proprio rullo. |
| **Da MFD-24** | Il timer di guardia e il suo arco, l'uomo morto con il suo SOS e il giornale degli eventi, l'esportazione del giornale via QR o suono, Zulu, la batteria, l'always-on con `AUTO`, il direct boot. Tutto all'ora del rover. |

<details>
<summary><b>Perché la lancetta delle ore è il sole: l'aritmetica, per gli inguaribili curiosi</b></summary>

<br>

Il quadrante tiene il tempo solare medio locale del cratere, a partire dal Mars Sol Date:

```
MSD  = (JD_TT − 2451549.5) / 1.0274912517 + 44796 − 0.0009626
MTC  = 24 h × frac(MSD)                      tempo solare medio al meridiano 0° di Marte
LMST = MTC + λE / 15                         λE: longitudine est del cratere, in gradi
```

L'angolo della lancetta delle ore è la mappa lineare `θ(t) = LMST(t) / 24 × 360°`. I bordi della
banda di luce sono **la stessa mappa, applicata agli istanti di alba e tramonto**. Sostituendo
`t = t_rise` le due espressioni coincidono: la lancetta sta sul bordo dell'alba nel momento
dell'alba fisica. Questo vale per costruzione, entro la precisione del modello (Allison & McEwen
2000, al secondo), non in modo approssimato.

La stessa identità mostra perché su questo quadrante non può esistere un punto solare a parte.
Qualunque segno che tocchi il bordo dell'alba all'alba e il bordo del crepuscolo al tramonto, e si
muova con continuità fra i due, è costretto dalla linearità della mappa a coincidere con la
lancetta in ogni istante. Potrebbe solo ripetere la lancetta. Il sole *vero* invece si scosta dalla
lancetta, dell'equazione del tempo di Marte:

```
EOT = 2.861° sin 2Ls − 0.071° sin 4Ls + 0.002° sin 6Ls − (ν − M)      ≈ ±50 min in un anno marziano
```

Un punto per il sole vero mancherebbe allora i bordi della banda esattamente di quella quantità
agli orizzonti, perché la banda vive in tempo medio. Bisognava scegliere una delle due immagini, e
questo quadrante ha scelto quella la cui geometria si chiude.

**Come è stata verificata l'aritmetica.** La catena Mars24 è fissata su entrambi gli esempi svolti
della NASA (pagina dell'algoritmo Mars24, NASA GISS) fino alle cifre pubblicate. TT − UTC viene
dalla tabella dei secondi intercalari, come nel passo corrispondente di Mars24 stesso, e non da una
costante. La posizione della Terra nel cielo del rover è stata confrontata con JPL Horizons e
concorda entro 0,17° di elevazione e 0,1 s di tempo luce.

</details>

**Entrambe le linee di collegamento sono una vista da Marte, presa dal cratere stesso: dove la
Terra e gli orbiter stanno in *quel* cielo, sopra *quell'*orizzonte.** Sono finestre di visibilità
e niente di più. Non sanno se un'antenna del Deep Space Network è prenotata per il passaggio, se
l'orbiter prevede una sessione di relè sopra il sito, che cosa consente il bilancio energetico e
termico del rover, né che aspetto ha la linea dell'orizzonte dall'interno di un cratere.
L'orizzonte è considerato piatto e la soglia un semplice 10°. La linea dice quindi *la geometria lo
consente*. È la metà della domanda a cui un orologio al polso può rispondere onestamente e offline.
L'altra metà vive nella pianificazione di missione, cambia ogni giorno e non è pubblicata in alcuna
forma di cui un quadrante potrebbe fidarsi.

**Perché questi tre orbiter.** MRO e TGO portano la maggior parte del traffico di relè dalla
superficie. Anche Mars Express fa da relè, meno spesso, quindi è offerto ma lasciato spento. Due
non sono più nell'elenco. Mars Odyssey ha esaurito il propellente ed è stato spento il 7 dicembre
2026, dopo venticinque anni; il JPL non pubblica alcuna traiettoria per esso dopo quel giorno. Il
contatto con MAVEN è stato perso il 6 dicembre 2025; la sua traiettoria pubblicata si ferma a
marzo 2026.

Ciò che al quadrante manca di proposito: il meteo, l'aggancio del sito, i segni di sole e luna e le
righe delle unità. Un rover non ha METAR, la Luna della Terra non è nel suo cielo, e su un
quadrante in tempo medio l'unico sole che tocca i bordi della banda all'alba e al tramonto veri è
la lancetta delle ore stessa. L'indice dei siti e la griglia dei fusi orari non sono affatto
nell'APK, e la build verifica che non ci siano.

## Impostazioni

**Pressione lunga sul quadrante, poi toccare la matita.** Le stesse sezioni comprimibili di
MFD-24, ridotte a ciò che serve a Marte.

| Luogo |
|---|
| ![](../screenshots/settings-location.png) |

- **Guardia** e **Uomo morto**: esattamente come su MFD-24.
- **Luogo**: `JEZERO` (Perseverance) o `GALE` (Curiosity).
- **Letture**: cosa legge ciascuno slot del mozzo.
- **Cielo**: `NADIR`, poi un interruttore per orbiter: `MRO`, `TGO`, `MARS EXPRESS`.
- **Display**: colore luminoso, alto del quadrante, segno di mezzanotte, always-on, `CIFRE A RULLO`.
- **Info**: versione, il controllo delle release, il repository come QR, `SUGGERIMENTI`.

**[Ogni riga, con le sue ragioni →](../DESIGN.md#settings)** ·
**[Come funziona il quadrante marziano →](../DESIGN.md#the-mars-face-mfd-24-mars)**

## Installazione

Wear OS non ha una schermata per il sideload, quindi l'APK entra via ADB. Con le opzioni
sviluppatore e il debug wireless attivati nelle impostazioni dell'orologio:

1. Scaricare `app-mars-release.apk` dall'[ultima release](https://github.com/amorroma1/mfd-24-mars/releases/latest). Il suo SHA-256 è nelle note di
   rilascio.
2. Associare una volta con la porta e il codice mostrati dall'orologio, poi connettersi sulla sua
   seconda porta e installare:

   ```
   adb pair 192.168.1.50:37000 123456
   adb connect 192.168.1.50:41234
   adb install -r app-mars-release.apk
   ```

3. Tenere premuto il quadrante attuale e scegliere MFD-24-Mars.

Niente computer? La [guida all'installazione](INSTALL.it.md) ha una via con il solo telefono e una
tabella di ciò che va storto e perché.

Il quadrante ha un proprio pacchetto, `com.avdesign.mfd24.mars`, quindi sta accanto a MFD-24 e
nessuno dei due tocca le impostazioni o la guardia dell'altro.

**Rete.** La linea dei relè ha bisogno del servizio JPL Horizons, `ssd.jpl.nasa.gov`, ogni sei
ore. Tutto il resto, canale diretto con la Terra compreso, è calcolato sull'orologio. Il
certificato del JPL risale a una radice più recente dell'archivio di fiducia dell'API 30, quindi
l'app porta con sé quell'unica radice pubblica, attendibile per quell'unico host e nient'altro.

**Permessi.** All'installazione non viene chiesto nulla. Le letture di battito e passi chiedono
il permesso del proprio sensore quando le si sceglie. L'APK dichiara anche la posizione, perché è
costruito dall'albero del quadrante terrestre; ma il quadrante marziano non ha alcuna schermata che
la chieda, quindi non viene mai concessa.

## Compilazione

```
git clone https://github.com/amorroma1/mfd-24-mars.git
cd mfd-24-mars
./gradlew :app:assembleMarsDebug
```

JDK 17+ e l'SDK Android. 329 test JVM: `./gradlew :app:testMarsDebugUnitTest`. Lo stesso albero
compila il quadrante terrestre con `assembleEarthDebug`.

## Come è stato costruito

Progettato, deciso e indossato da una sola persona, scritto con Claude (Anthropic) come
pair-programmer. Ogni costante che si poteva misurare è stata misurata sull'orologio anziché
dedotta, ogni invariante è fissata da un test, e nulla viene pubblicato che non abbia girato al
polso.

## Licenza

GPL-3.0-or-later — vedere [LICENSE](../../LICENSE). Effemeridi degli orbiter da
[JPL Horizons](https://ssd.jpl.nasa.gov/horizons/) (NASA/JPL, pubblico dominio). Tempo solare
marziano secondo Allison & McEwen (2000), l'algoritmo dietro l'orologio
[Mars24](https://www.giss.nasa.gov/tools/mars24/) della NASA GISS.
