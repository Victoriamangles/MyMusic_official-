# MyMusic Official

**Forge and NeoForge · Minecraft 1.12.2 – 26.3** · Mod ID `mymusic` · Version 1.2 · by Victoriamangles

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
1. Start the game once – the folder `.minecraft/config/MyMusic/Music/` is created.
2. Put your files there as `disc1.ogg`, `disc2.ogg`, … `disc100.ogg`.
3. Restart the game.

**Audio requirements:** OGG Vorbis, **mono**, audio only.
Files with an embedded cover image / video stream (typical for YouTube converters) stay silent.

```
ffmpeg -i song.mp3 -map 0:a:0 -ac 1 -c:a libvorbis -q:a 6 disc1.ogg
```

## Config
`config/MyMusic/mymusic-common.toml` – loot chance, mob drops, background music discs, auto-stop.

## Compatibility
- Works with **MyMusic – Main Music** at the same time (separate mod ID).
- Do not install together with MyMusic Privat (same mod ID).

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
