# MyMusic – Korrekturen vom 26.11.2026

Gilt für alle drei Projekte (Privat 1.5, Official 1.2, Main Music 1.0). Die Versionsnummern bleiben gleich, weil keine der Versionen bisher veröffentlicht oder bestätigt war.
Alle drei Projekte wurden nach den Änderungen erfolgreich gebaut. **Im Spiel sind die Änderungen noch nicht getestet.**

## Alle drei Mods
- **Hintergrundmusik in viel mehr Biomen:** statt 9 jetzt alle 19 biomspezifischen Overworld-Musikpools von 1.20.1. Neu dazu: Badlands, Bambusdschungel, Kirschhain, Wüste, Blumenwald, Wald, Dschungel, Wiese, Alte Taiga, Lichter Dschungel. `music.game` bleibt weiterhin bewusst weg (Schutz für „The Great Below“).
- **Streaming für alle Discs** (`"stream": true` in sounds.json): Lange Tracks werden beim Abspielen nicht mehr komplett in den Arbeitsspeicher geladen, so wie es auch die Vanilla-Discs machen. Das verhindert Ruckler und Speicherspitzen.
- **Ambient-Liste sicher auslesen:** Ist die Forge-Config beim frühen Laden noch nicht bereit, liest die Mod den Wert direkt aus der .toml-Datei, statt abzustürzen.
- **Java-Pfad** in `gradle.properties` auf das vorhandene JDK 17 gesetzt (`C:\Users\666\.gradle\jdks\eclipse_adoptium-17-amd64-windows\jdk-17.0.18+8`). Der alte Adoptium-Pfad existiert auf dem PC nicht mehr.
- `gradlew.bat` hat jetzt Windows-Zeilenenden (CRLF).
- Code-Kommentar zur Disc-Länge berichtigt: Sekunden sind schlicht Vanilla-Verhalten. Der benutzte `RecordItem`-Konstruktor rechnet intern selbst ×20, das ist keine Eigenheit von MC Eternal 2. Am Verhalten ändert sich nichts.

## Official 1.2 + Main Music 1.0
- **Auto-Stop-Fehler behoben:** Wurde eine Disc vor Ablauf manuell getauscht, warf der alte Timer die neue Disc zu früh aus. Jetzt wird der alte Timer verworfen, und vor dem Auswerfen wird geprüft, ob noch dieselbe Disc drin liegt.
- Auto-Stop wirft jetzt über `popOutRecord()` aus, also genau wie beim Rechtsklick. Ein FakePlayer ist nicht mehr nötig. Die Timer werden beim Beenden der Welt geleert.
- Ambient nutzt nur Discs, deren Audiodatei wirklich vorhanden ist (keine „missing sound“-Warnungen, keine stummen Ambient-Slots).

## Nur Official 1.2
- `DiscLengths.txt` wird tolerant gelesen (BOM, ANSI/Notepad mit Umlauten). Vorher konnte ein einziges Sonderzeichen alle eingestellten Längen verwerfen.
- Config-Kommentare auf **Englisch** umgestellt.
- `mods.toml`: Die Lizenz lautet jetzt „All Rights Reserved“ statt „Private Use Only“, und die Beschreibung nennt Ordner, Loot und Auto-Stop.
- Hinweis: Bestehende `mymusic-common.toml` behalten ihre Werte. Die neuen englischen Kommentare erscheinen erst, wenn die Datei gelöscht und neu erzeugt wird.

## Nur Privat 1.5
- **Die 40 Songs liegen jetzt wirklich im Projekt** (`assets/mymusic/sounds/records/disc1–40.ogg`, alle Mono). Vorher war der Ordner leer, und die JAR wäre stumm gewesen.

---

## Official 1.2 – changelog (EN, for CurseForge/GitHub)
- Background music now plays in all 19 biome-specific Overworld music pools (forests, deserts, jungles, badlands, cherry grove, meadow, old growth taiga, mountains, caves, swamp).
- Only background discs whose .ogg exists in `config/MyMusic/Music/` are used.
- All discs are streamed (`"stream": true`), so long tracks no longer load fully into memory.
- Fixed: auto-stop could eject a newly inserted disc too early if the previous one was swapped manually.
- `DiscLengths.txt` is read more tolerantly (BOM / ANSI encoding no longer discards all lengths).
- Config comments are now in English.

## Nachtrag 26.11.2026 (2) – Official fertig für Release
- **Songlängen fest eingebaut:** disc41–100 haben jetzt ihre echten Längen (gemessen an den Referenz-OGGs, aufgerundet, z. B. Holland 213 s). Vorher standen sie auf 10 s Testlänge, deshalb warf der Auto-Stop die Discs nach wenigen Sekunden aus.
- **`DiscLengths.txt` entfällt** komplett. Die Official hat eine feste Songliste, die Längen stecken direkt in der Mod. Eine alte `config/MyMusic/DiscLengths.txt` wird ignoriert und kann gelöscht werden.
- Config-Kommentar und `mods.toml` angepasst, README neu.
- **Audio-Fund:** 36 OGGs (aus disc41–99, u. a. disc92 Pumped Up Kicks) enthielten zusätzlich einen Video-Datenstrom (Vorschaubild). Minecraft spielt solche Dateien stumm ab. Das Bild wurde verlustfrei entfernt, die Originale liegen in `ogg\_Backup_vor_Reparatur_2026-11-26\`.

### EN (CurseForge)
- Disc lengths are now built into the mod (real song lengths for disc41–disc100); `DiscLengths.txt` has been removed.
- Note for players: use audio-only mono OGG files. OGGs that still contain a cover image/video stream (common with YouTube converters) stay silent in Minecraft. Fix: `ffmpeg -i old.ogg -map 0:a:0 -c:a copy discX.ogg`

## Nachtrag 26.11.2026 (3)
- **disc10 in Official:** „Wardruna – Lyfjaberg“ (507 s) ersetzt durch **BENNETT – Lullaby (205 s)**, wie schon in der Privat-Version. Name in de/en, Untertitel und Länge angepasst.
- EN: disc10 is now "BENNETT - Lullaby" (205 s) instead of "Wardruna - Lyfjaberg".
