# MyMusic Official

**Forge and NeoForge · Minecraft 1.12.2 – 26.3** · Mod ID `mymusic` · Version 1.3 · by Victoriamangles

MyMusic adds **100 custom music discs** with their own textures, names and fixed song lengths.
The mod ships **without audio** – you place your own `.ogg` files in a folder and the discs play them.

## Features
- 100 music discs (`disc1` – `disc100`) in their own creative tab
- Fixed song list: names and lengths are built into the mod, no setup needed
- Discs can be found in loot chests (20 %) and as rare mob drops (0.2 %)
- Optional: discs as background music in all 19 biome music pools of the Overworld
- Auto-stop: the jukebox ejects the disc once the song has ended (can be turned off)
- Long tracks are streamed, so they don't load fully into memory

## Versions
Each folder `Version <Loader> <Minecraft>` is a complete project; the ready JAR is in its `build/libs/`.
Every JAR works only with exactly that Minecraft version and loader. NeoForge 1.20.1 can use the Forge 1.20.1 JAR.

| Minecraft | Forge | NeoForge |
|---|:-:|:-:|
| 26.3 | ✔ | ✔ |
| 26.2 | ✔ | ✔ |
| 26.1.2 | ✔ | ✔ |
| 1.21.11 | ✔ | ✔ |
| 1.21.10 | ✔ | ✔ |
| 1.21.9 | ✔ | ✔ |
| 1.21.8 | ✔ | ✔ |
| 1.21.7 | ✔ | ✔ |
| 1.21.6 | ✔ | ✔ |
| 1.21.5 | ✔ | ✔ |
| 1.21.4 | ✔ | ✔ |
| 1.21.3 | ✔ | ✔ |
| 1.21.1 | ✔ | ✔ |
| 1.21 | ✔ | ✔ |
| 1.20.6 | ✔ | ✔ |
| 1.20.4 | ✔ | ✔ |
| 1.20.3 | ✔ | – |
| 1.20.2 | ✔ | – |
| 1.20.1 | ✔ | – |
| 1.20 | ✔ | – |
| 1.19.4 | ✔ | – |
| 1.19.3 | ✔ | – |
| 1.19.2 | ✔ | – |
| 1.19.1 | ✔ | – |
| 1.19 | ✔ | – |
| 1.12.2 | ✔ | – |

**Test status:** world tests (jukebox, chest loot, mob drops) passed on Forge 1.19.2, 1.20.4, 1.21.1, 1.21.11, 26.3 and
NeoForge 1.20.6, 1.21.1, 1.21.11, 26.3. All other versions are built but not tested yet. Sound, background music and
auto-stop have not been checked in game on the new versions.

**Version notes**
- 1.12.2: config file is `mymusic-common.cfg`; background music uses the general game music; comparator output is vanilla.

## How to add the music
1. Start the game once – the folder `.minecraft/config/MyMusic/Official/Music/` is created.
2. Put your files there as `disc1.ogg`, `disc2.ogg`, … `disc100.ogg`.
3. Restart the game.

**Audio requirements:** OGG Vorbis, **mono**, audio only.
Files with an embedded cover image / video stream (typical for YouTube converters) stay silent.

```
ffmpeg -i song.mp3 -map 0:a:0 -ac 1 -c:a libvorbis -q:a 6 disc1.ogg
```

## Config
`config/MyMusic/Official/mymusic-common.toml` – loot chance, mob drops, background music discs, auto-stop.

## Compatibility
- Works with **MyMusic – Main Music** at the same time (separate mod ID). Both mods use their own folders (`config/MyMusic/Official/` and `config/MyMusic/MainMusic/`), so each mod only plays its own discs.
- Do not install together with MyMusic Privat (same mod ID).

## Changelog 1.3
- Own config folder `config/MyMusic/Official/` (music files and config file), no longer shared with Main Music.
- **Upgrading:** move your `discX.ogg` files from `config/MyMusic/Music/` to `config/MyMusic/Official/Music/`. The old folder is no longer read. The config file `mymusic-common.toml` is created again with default values (copy your old settings over if you changed any).

## Changelog 1.2
- Ported to Forge and NeoForge versions from 1.12.2 to 26.3
- Song lengths are now built in – discs no longer stop after a few seconds
- Background music in all 19 biome pools
- Streaming for all discs
- Fixed auto-stop ejecting a newly inserted disc too early
- disc10 is now BENNETT – Lullaby
- Config comments in English

## Building
Open the folder of the version you need and run `gradlew.bat build` with the matching Java version in `JAVA_HOME`
(NeoForge projects for 1.20.x/1.21.x also need that JDK to be installed for the Gradle toolchain).

| Minecraft | Java to build and play |
|---|---|
| 1.12.2 | 8 |
| 1.19 – 1.20.4 | 17 |
| 1.20.6 – 1.21.11 | 21 |
| 26.x | 25 |

JAR: `build/libs/`

Changes: see `CHANGELOG_2026-11-26.md`.

## Tracklist (all 100 discs)

File `discX.ogg` belongs to Disc X. Length = maximum playback time of the disc.

| Disc | Song / Artist | Length |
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
