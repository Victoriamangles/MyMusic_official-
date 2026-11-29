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
