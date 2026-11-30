# MyMusic Official - Version 1.2 (100 Discs)

Forge 1.20.1 - 47.4.2 | modid: `mymusic` | Version 1.2
Autor: Victoriamangles

## Prinzip
- Die Songliste ist **fest vorgegeben**: 100 Discs mit festen Namen (Lang-Dateien) und
  **fest hinterlegten Längen** (`ModDiscs.java`). Über die Config lassen sich die Längen nicht ändern.
- Die Mod enthält **kein Audio**. Die Spieler legen `disc1.ogg` … `disc100.ogg` selbst in
  `config/MyMusic/Music/` ab. Der Ordner wird beim ersten Start automatisch angelegt.
- Frei konfigurierbare Songs gibt es nur in der Schwester-Mod **Main Music**.

## Anforderungen an die Audiodateien
- OGG Vorbis, **Mono**, **nur Ton**. Dateien mit Vorschaubild bzw. Video-Datenstrom
  (Theora, typisch bei YouTube-Konvertern) bleiben in Minecraft stumm.
- Umwandeln: `ffmpeg -i song.mp3 -map 0:a:0 -ac 1 -c:a libvorbis -q:a 6 discX.ogg`
- Bild entfernen (ohne Qualitätsverlust): `ffmpeg -i alt.ogg -map 0:a:0 -c:a copy discX.ogg`

## Config
`config/MyMusic/mymusic-common.toml` (englisch kommentiert):
- `loot_chests` – Discs in Loot-Kisten (Standard 20 %)
- `mob_drops` – seltene Drops feindlicher Mobs (Standard 0,2 %)
- `ambient_music.background_music_discs` – welche Discs zusätzlich als Hintergrundmusik in
  allen 19 biomspezifischen Overworld-Pools laufen (nur, wenn die Datei vorhanden ist)
- `playback.auto_stop_enabled` – Disc nach Ablauf der hinterlegten Länge automatisch auswerfen

## Bauen
1. Java 17 ist in `gradle.properties` eingetragen (`org.gradle.java.home=…`), bei anderem Pfad anpassen.
2. `gradlew.bat build`
3. JAR: `build\libs\MyMusic_Disc_official_V1.2.Jav1.20.1F.47.4.2.jar`

## Stand 26.11.2026
- disc41–100 mit echten Längen (gemessen an den Referenz-OGGs, aufgerundet); `DiscLengths.txt` entfällt.
  Eine alte `config/MyMusic/DiscLengths.txt` wird ignoriert und kann gelöscht werden.
- Weitere Korrekturen: siehe `CHANGELOG_2026-11-26.md`.
- Build erfolgreich, Spieltest durch den Autor läuft.

## Offene Punkte
- Eigenes Jukebox-GUI (Steampunk-Optik, Playlist mit Shuffle/Repeat/Normal)
- Achievement-System, Seltenheitsstufen
- Version 2.0: 60+ neue Songs

# Soundtrack – Disc-Übersicht
________________________________________________________________________________________________
Vollständige Übersicht aller 100 Discs in der Reihenfolge der Repository-Konfiguration.

| Disc | Song / Interpret | Länge |
|:---:|---|---:|
| **Disc 01** | Ramin Djawadi - Light of the Seven | `09:50` |
| **Disc 02** | Rick and Morty: Evil Morty Theme | `03:45` |
| **Disc 03** | Claude Debussy - Clair de Lune | `05:17` |
| **Disc 04** | Lost in Space (DjNeratops) | `04:26` |
| **Disc 05** | Hans Zimmer - Interstellar | `04:03` |
| **Disc 06** | Eminem & D12 - My Band ft. Cameo | `05:35` |
| **Disc 07** | TBS - Mein Stern | `04:09` |
| **Disc 08** | Avenged Sevenfold - Buried Alive | `06:46` |
| **Disc 09** | Dame - Pave Low | `04:06` |
| **Disc 10** | BENNETT - Lullaby (ersetzt Wardruna - Lyfjaberg, 26.11.2026) | `03:25` |
| **Disc 11** | K.I.Z - Neuruppin | `05:23` |
| **Disc 12** | Alligatoah - Stay In Touch | `03:39` |
| **Disc 13** | Twenty One Pilots - Heathens - Stranger Things | `03:36` |
| **Disc 14** | Hoist the Colours - The Bass Singers | `04:38` |
| **Disc 15** | Linkin Park - Castle of Glass | `03:26` |
| **Disc 16** | Metallica - Nothing Else Matters | `06:25` |
| **Disc 17** | Nirvana - Smells Like Teen Spirit | `04:38` |
| **Disc 18** | Metallica - Master of Puppets | `08:35` |
| **Disc 19** | Kids | `02:38` |
| **Disc 20** | Bloodhound Gang - The Bad Touch | `04:04` |
| **Disc 21** | Gorillaz - Feel Good Inc. | `04:14` |
| **Disc 22** | Disturbed - Down With The Sickness | `03:37` |
| **Disc 23** | Vitas - The 7th Element | `04:09` |
| **Disc 24** | Daft Punk - One More Time | `05:21` |
| **Disc 25** | Drowning Pool - Bodies | `03:39` |
| **Disc 26** | Bad Apple | `03:39` |
| **Disc 27** | Hiroki Kikuta (Koudelka) - Waterfall | `08:11` |
| **Disc 28** | Skyrim Theme Song | `03:55` |
| **Disc 29** | W&W - OIIA OIIA | `02:14` |
| **Disc 30** | Oliver Tree - Life Goes On | `03:26` |
| **Disc 31** | Prelude | `01:32` |
| **Disc 32** | Oliver Tree & Robin Schulz - Miss You | `02:49` |
| **Disc 33** | Terraria Soundtrack: Overworld Day | `02:17` |
| **Disc 34** | Noisestorm - Crab Rave | `03:14` |
| **Disc 35** | ConcernedApe - Spring (The Valley Comes Alive) | `04:22` |
| **Disc 36** | M83 - Wait | `05:55` |
| **Disc 37** | Band of Horses - The Funeral | `03:44` |
| **Disc 38** | Ludovico Einaudi - Experience | `05:15` |
| **Disc 39** | Pixies - Where Is My Mind (WhyAsk! Remix) | `05:04` |
| **Disc 40** | LUM!X, Gabry Ponte - Monster (Gabry Ponte 2023 Remix) | `03:25` |
| **Disc 41** | Boney M - Rasputin | `03:41` |
| **Disc 42** | Somewhere over the Rainbow - Israel "IZ" | `03:48` |
| **Disc 43** | Sub Urban - UH OH! | `02:39` |
| **Disc 44** | Portal - Still Alive | `03:05` |
| **Disc 45** | Rise Against - Savior | `04:02` |
| **Disc 46** | The Rasmus - In the Shadows | `03:53` |
| **Disc 47** | Song of Durin (Complete Edition) - Clamavi De Profundis | `05:12` |
| **Disc 48** | P.O.D. - Youth of the Nation | `04:06` |
| **Disc 49** | Ummet Ozcan - Techno Shaman | `04:14` |
| **Disc 50** | Dame - Mein Haus | `04:35` |
| **Disc 51** | Eisenfunk - Pong | `05:51` |
| **Disc 52** | Stoßgebet (Medieval Techno Version) | `03:33` |
| **Disc 53** | DOOM Eternal OST - The Only Thing They Fear Is You | `06:53` |
| **Disc 54** | AWOLNATION - Sail | `04:20` |
| **Disc 55** | AWOLNATION - Jump Sit Stand March | `03:46` |
| **Disc 56** | The White Stripes - Seven Nation Army | `03:59` |
| **Disc 57** | Tenacious D - Tribute | `04:09` |
| **Disc 58** | snowfall | `02:05` |
| **Disc 59** | stellar | `01:40` |
| **Disc 60** | Fallen Kingdom - A Minecraft Parody of Coldplay's Viva la Vida | `04:48` |
| **Disc 61** | Revenge - A Minecraft Parody of Usher's DJ Got Us Fallin' In Love | `04:25` |
| **Disc 62** | MINECRAFT CREEPER RAP | `02:38` |
| **Disc 63** | Bring Me The Horizon - Can You Feel My Heart | `03:49` |
| **Disc 64** | The Cranberries - Zombie | `04:20` |
| **Disc 65** | Rammstein - Deutschland | `09:23` |
| **Disc 66** | Rammstein - Mein Herz Brennt | `05:07` |
| **Disc 67** | Epic Sax Gandalf | `01:58` |
| **Disc 68** | HEYYEYAAEYAAAEYAEYAA | `02:07` |
| **Disc 69** | AHHHHH | `00:43` |
| **Disc 70** | Coffin Dance | `02:36` |
| **Disc 71** | PIKOTARO - PPAP | `02:34` |
| **Disc 72** | THE MUFFIN SONG | `03:22` |
| **Disc 73** | Diggy Diggy Hole | `04:09` |
| **Disc 74** | Nathan Evans - Wellerman | `02:37` |
| **Disc 75** | Rahmschnitzel feat. Gronkh - Kohle Metal | `02:16` |
| **Disc 76** | Peter Fox - Alles neu | `04:32` |
| **Disc 77** | Deichkind - Bück Dich Hoch | `04:07` |
| **Disc 78** | SDP feat. Sido - Ne Leiche | `05:28` |
| **Disc 79** | 257ers - Holland | `03:33` |
| **Disc 80** | DEICHKIND - Leider Geil | `03:10` |
| **Disc 81** | Laserkraft 3D - Nein Mann | `03:52` |
| **Disc 82** | SKRILLEX - Bangarang feat. Sirah | `03:39` |
| **Disc 83** | Skrillex & Damian Jr. Gong Marley - Make It Bun Dem | `03:39` |
| **Disc 84** | David Guetta & Showtek - Bad ft. Vassy | `02:51` |
| **Disc 85** | LMFAO - Party Rock Anthem ft. Lauren Bennett, GoonRock | `04:21` |
| **Disc 86** | MACKLEMORE & RYAN LEWIS - THRIFT SHOP FEAT. WANZ | `03:53` |
| **Disc 87** | David Guetta - Play Hard ft. Ne-Yo, Akon | `04:02` |
| **Disc 88** | Justin Bieber - Sorry | `03:26` |
| **Disc 89** | Alan Walker - Faded | `03:33` |
| **Disc 90** | Sia - Chandelier | `03:52` |
| **Disc 91** | Levels - Avicii | `04:36` |
| **Disc 92** | Foster The People - Pumped Up Kicks | `04:16` |
| **Disc 93** | Benny Benassi - Satisfaction | `02:27` |
| **Disc 94** | Alex Gaudino feat. Crystal Waters - Destination Calabria | `03:04` |
| **Disc 95** | Lost in Space Vol.2 | `04:31` |
| **Disc 96** | Lost in Space Vol.3 | `04:49` |
| **Disc 97** | Lost in Space Vol.4 | `05:10` |
| **Disc 98** | In a Heartbeat John Murphy Mix By DjNeratops | `06:39` |
| **Disc 99** | Kontra K - Letzte Träne | `02:57` |
| **Disc 100** | Lasgo - Something | `03:40` |

## Hinweise

- Die Songbezeichnungen wurden aus den Kommentaren der jeweiligen `discIds`-/`rawDefaults`-Einträge übernommen.
- Die Laufzeiten stammen aus `rawDefaults` und wurden von Sekunden in `MM:SS` umgerechnet.
- **Disc 10** ist laut Quellcode am `26.11.2026` von „Wardruna – Lyfjaberg“ auf „BENNETT – Lullaby“ geändert worden.
