# MyMusic - Main Music (V1.0 Finish)

Forge 1.20.1 - 47.4.2 | modid: `mymusicmain` | Version 1.0
Autor: Victoriamangles

<<<<<<< HEAD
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

<<<<<<< HEAD
## Offene Punkte
- Eigenes Jukebox-GUI (Steampunk-Optik, Playlist mit Shuffle/Repeat/Normal)
- Achievement-System, Seltenheitsstufen
- Version 2.0: 60+ neue Songs
=======
100 Music Disc Slots: 5 fest vorgegeben, 95 vom Spieler frei konfigurierbar
(Name, Laenge, Audiodatei). Laeuft parallel zu MyMusic Official/Privat
(eigener Modid und Namespace).

## Enthalten
- Disc1-5 (fest): eigene Tracks des Autors (DjNeratops), Audio ist im JAR enthalten:
  1 Lost In Space (feat. KidOfVibration), 2 Lost in Space Vol.2, 3 Vol.3,
  4 Vol.4 (Prototyp), 5 Raid Death
- Disc6-100 (95 Slots): Name + Laenge aus `MainMusicSongs.txt`, Audio vom Spieler
- Loot-Kisten (20 %), Mob-Drops (0.2 %), konfigurierbare Ambient-Musik-Liste
- Erzwungener Stopp nach Ablauf der eingestellten Laenge (abschaltbar)
- Laenge wird als SEKUNDEN gerechnet (kein x20) - bestaetigter Fix aus Official 1.2

## Fuer Spieler

### 1. Songs benennen
Datei: `.minecraft/config/MyMusic/MainMusicSongs.txt`
(wird beim ersten Start mit Beispielen angelegt)

```
// Kommentarzeilen beginnen mit //
Aktive Discs: 20
Disc6: Mein Song | 245
Disc7: Noch einer | 180
```
- `Aktive Discs: N` = wie viele Slots ab Disc6 im Creative-Tab sichtbar sind
  und in Kisten/Drops vorkommen (N=20 -> Disc6 bis Disc25)
- `DiscX: Name | Sekunden` mit X zwischen 6 und 100
- Die Laenge MUSS zur echten Laenge deiner Audiodatei passen
- Nicht eingetragene Slots heissen "Empty Slot X"
- Aenderungen greifen nach einem Neustart des Spiels

### 2. Audiodateien
Ordner: `.minecraft/config/MyMusic/Music/` (wird automatisch angelegt)
Mono-OGG, passend zur Nummer: `disc6.ogg`, `disc7.ogg`, ...
Konvertieren: `ffmpeg -i song.mp3 -ac 1 -c:a libvorbis -q:a 6 disc6.ogg`
(Stereo-Dateien ignorieren den Lautstaerke-Regler!)
>>>>>>> 912f588a1a5f369749fd5947f9bf7f03ce0512c9

### 3. Weitere Einstellungen
Datei: `.minecraft/config/MyMusic/mymusicmain-common.toml`
- Loot-Kisten / Mob-Drops: an/aus, Chance, betroffene Loot-Tables
- `ambient_music.background_music_discs`: welche Disc-Nummern zusaetzlich als
  normale Hintergrundmusik laufen
- `playback.auto_stop_enabled`: erzwungener Stopp nach Ablauf der Laenge
  (false = Vanilla-Verhalten, Disc bleibt in der Jukebox)

## Fuer den Modautor (Build)
1. Die Audiodateien fuer Disc1-5 liegen bereits unter
   `src/main/resources/assets/mymusicmain/sounds/records/disc1.ogg` bis
   `disc5.ogg` (Mono-OGG, aus den hochgeladenen MP3s konvertiert)
2. `gradlew.bat build` (Java-17-Pfad steht schon in gradle.properties -
   bei anderem Pfad dort anpassen)
3. JAR: `build/libs/MyMusic_MainMusic_V1.0_Finish.Jav1.20.1F.47.4.2.jar`

## Technische Hinweise
- Es werden IMMER alle 100 Items registriert (Registry-Sicherheit fuer
  bestehende Welten). "Aktive Discs" steuert nur Sichtbarkeit/Loot.
- Songnamen werden zur Laufzeit als Lang-Datei in ein automatisch angemeldetes
  Resource Pack geschrieben (kein manuelles Aktivieren noetig).
- Texturen: disc1-40 sind die fertigen Texturen. disc41-100 sind aus diesen
  Vorlagen abgeleitet (6 Stile x 10 Labelfarben): Stil = (Nr-41) % 6 ->
  grau, dunkelrot, weiss, blau, schwarz/Weissrand, tuerkis (Basis disc1, 7, 13,
  18, 21, 27); Labelfarbe = (Nr-41) // 6. Nur das 5x3-Pixel-Label ist anders.
- Nicht kompiliert/getestet: bei einer Fehlermeldung beim ersten Build bitte
  den kompletten Text schicken.

<<<<<<< HEAD
## Hinweise

- Die Songbezeichnungen wurden aus den Kommentaren der jeweiligen `discIds`-/`rawDefaults`-Einträge übernommen.
- Die Laufzeiten stammen aus `rawDefaults` und wurden von Sekunden in `MM:SS` umgerechnet.
- **Disc 10** ist laut Quellcode am `26.11.2026` von „Wardruna – Lyfjaberg“ auf „BENNETT – Lullaby“ geändert worden.
=======
## Stand (Update)
- 100 Discs (disc1-40 mit Referenzlaengen, disc41-100 mit Standardlaenge 10 s)
- Titel mit Umlauten korrekt (Stoßgebet, Bück Dich Hoch, Letzte Träne)
- Texturen disc41-100 aus den eigenen Vorlagen abgeleitet (6 Stile x 10 Labelfarben)
- Neu in der Config (mymusic-common.toml): playback.auto_stop_enabled
  (false = Vanilla-Verhalten, Disc bleibt in der Jukebox)
- Java-17-Pfad steht in gradle.properties (bei anderem Pfad anpassen)
>>>>>>> parent of 08f66f6 (Version 2.0)
=======
## Update 26.11.2026
Korrekturen siehe CHANGELOG_2026-11-26.md (Biom-Pools, Streaming, sichere Ambient-Liste, Java-Pfad, Auto-Stop-Fix, Privat mit OGGs). Build erfolgreich, Spieltest offen.
>>>>>>> 912f588a1a5f369749fd5947f9bf7f03ce0512c9
