# MyMusic Official

**Forge 1.20.1 (47.4.2+)** · Mod ID `mymusic` · by Victoriamangles

MyMusic adds **100 custom music discs** with their own textures, names and fixed song lengths.
The mod ships **without audio** – you place your own `.ogg` files in a folder and the discs play them.

## Features
- 100 music discs (`disc1` – `disc100`) in their own creative tab
- Fixed song list: names and lengths are built into the mod, no setup needed
- Discs can be found in loot chests (20 %) and as rare mob drops (0.2 %)
- Optional: discs as background music in all 19 biome music pools of the Overworld
- Auto-stop: the jukebox ejects the disc once the song has ended (can be turned off)
- Long tracks are streamed, so they don't load fully into memory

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
- Song lengths are now built in – discs no longer stop after a few seconds
- Background music in all 19 biome pools
- Streaming for all discs
- Fixed auto-stop ejecting a newly inserted disc too early
- disc10 is now BENNETT – Lullaby
- Config comments in English

## Building
1. Java 17 is required. Set `org.gradle.java.home` in `gradle.properties` to your JDK 17.
2. `gradlew.bat build`
3. JAR: `build/libs/MyMusic_Disc_official_V1.2.Jav1.20.1F.47.4.2.jar`

Changes: see `CHANGELOG_2026-11-26.md`.
