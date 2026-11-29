# MyMusic Official - Version 1.2 (100 Discs)

Forge 1.20.1 - 47.4.2 | modid: `mymusic` | Version 1.2
Autor: Victoriamangles

## Was neu ist
- **60 neue Disc-Slots (disc41-disc100)** ergaenzt, Standardlaenge aktuell
  bewusst auf **10 Sekunden** gesetzt (zur einfachen Wiedererkennung beim
  Testen) - echte Laengen traegt der Nutzer selbst in `DiscLengths.txt` ein
- **DiscLengths.txt erweitert sich jetzt automatisch** um neue Discs, ohne
  bestehende, bereits editierte Werte zu ueberschreiben
- Disc1-40 unveraendert mit den bisherigen echten Referenzlaengen

## Config-Dateien
- `config/MyMusic/DiscLengths.txt` - Laenge jeder Disc in Sekunden
- `config/MyMusic/mymusic-common.toml` - Loot-Kisten, Mob-Drops, Ambient-Liste

## Was du noch tun musst
1. Audiodateien (Mono! -ac 1) in `config/MyMusic/Music/` legen (automatisch
   angelegt beim ersten Start) - disc1.ogg bis disc100.ogg
2. Java-17-Pfad in gradle.properties eintragen
3. gradlew.bat build

JAR-Ausgabe: MyMusic_Disc_official_V1.2.Jav1.20.1F.47.4.2.jar

## Offene Punkte (noch nicht umgesetzt, siehe Besprechung)
- Eigenes Jukebox-GUI (Steampunk-Optik, Playlist mit Shuffle/Repeat/Normal) -
  wartet auf das Referenzbild
- Achievement-System fuer gefundene/gehoerte Discs
- Seltenheitsstufen pro Disc
- Von Drittmods (z.B. JukeboxSpeaker) inspirierte Zusatzfunktionen

## Stand (Update)
- 100 Discs (disc1-40 mit Referenzlaengen, disc41-100 mit Standardlaenge 10 s)
- Titel mit Umlauten korrekt (Stoßgebet, Bück Dich Hoch, Letzte Träne)
- Texturen disc41-100 aus den eigenen Vorlagen abgeleitet (6 Stile x 10 Labelfarben)
- Neu in der Config (mymusic-common.toml): playback.auto_stop_enabled
  (false = Vanilla-Verhalten, Disc bleibt in der Jukebox)
- Java-17-Pfad steht in gradle.properties (bei anderem Pfad anpassen)
