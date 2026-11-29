package com.victoriamangles.mymusic;

import net.minecraftforge.fml.loading.FMLPaths;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Liest config/MyMusic/DiscLengths.txt direkt und synchron ein - umgeht damit
 * das Forge-ModConfig-Timing-Problem komplett.
 *
 * WICHTIG (seit 03.10.2026): Diese Klasse ERWEITERT jetzt eine bestehende Datei
 * um fehlende Discs (z.B. wenn neue Discs 41-100 hinzukommen), statt die Datei
 * nur beim allerersten Fehlen komplett neu zu schreiben. Bereits vom Spieler
 * editierte Werte bleiben dabei unangetastet.
 *
 * Format: discX=Sekunden
 */
public class ModDiscLengths {

    private static final Pattern LINE_PATTERN = Pattern.compile("^(disc\\d+)\\s*=\\s*(\\d+)\\s*$");

    public static final Map<String, Integer> OVERRIDES = new HashMap<>();

    private static Path getConfigFile() {
        return FMLPaths.CONFIGDIR.get().resolve("MyMusic/DiscLengths.txt");
    }

    /**
     * Liest die Datei ein (falls vorhanden), ergaenzt fehlende Disc-Eintraege
     * mit ihren Standardwerten, und schreibt die Datei danach vollstaendig neu -
     * bestehende, bereits editierte Werte bleiben dabei erhalten.
     */
    public static void load(List<String> discIds, Map<String, Integer> defaults) {
        Path path = getConfigFile();
        Map<String, Integer> existing = new LinkedHashMap<>();

        try {
            if (Files.exists(path)) {
                List<String> lines = Files.readAllLines(path);
                for (String line : lines) {
                    line = line.trim();
                    if (line.isEmpty() || line.startsWith("//")) {
                        continue;
                    }
                    Matcher matcher = LINE_PATTERN.matcher(line);
                    if (matcher.matches()) {
                        existing.put(matcher.group(1), Integer.parseInt(matcher.group(2)));
                    }
                }
            } else {
                Files.createDirectories(path.getParent());
            }

            boolean changed = false;
            for (String id : discIds) {
                if (!existing.containsKey(id)) {
                    existing.put(id, defaults.getOrDefault(id, 180));
                    changed = true;
                }
            }

            if (changed || !Files.exists(path)) {
                StringBuilder sb = new StringBuilder();
                sb.append("// MyMusic - Disc-Laengen in Sekunden\n");
                sb.append("// Der NAME jeder Disc bleibt fest (lang-Dateien) - hier nur die Laenge\n");
                sb.append("// an deine eigene eingebundene Audiodatei anpassen.\n");
                sb.append("// Format: discX=Sekunden\n");
                sb.append("//\n");
                for (String id : discIds) {
                    sb.append(id).append("=").append(existing.getOrDefault(id, 180)).append("\n");
                }
                Files.writeString(path, sb.toString());
            }
        } catch (IOException e) {
            System.err.println("[MyMusic] Konnte DiscLengths.txt nicht lesen/schreiben: " + e.getMessage());
        }

        OVERRIDES.clear();
        OVERRIDES.putAll(existing);
    }

    public static int getLength(String discId, int defaultValue) {
        return OVERRIDES.getOrDefault(discId, defaultValue);
    }
}
