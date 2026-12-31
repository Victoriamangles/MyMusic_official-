package com.victoriamangles.mymusic;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.loading.FMLPaths;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Player-adjustable settings.
 * File: config/MyMusic/Official/mymusic-common.toml
 *
 * NOTE: disc names and lengths are fixed in the mod (ModDiscs.java) and
 * cannot be changed by config.
 */
public class ModConfig {

    public static final String FILE_NAME = "MyMusic/Official/mymusic-common.toml";

    private static final List<Integer> DEFAULT_BACKGROUND_DISCS = List.of(5, 19, 27, 31, 33, 35, 36, 38);

    public static final ForgeConfigSpec COMMON_SPEC;

    public static final ForgeConfigSpec.BooleanValue LOOT_CHEST_ENABLED;
    public static final ForgeConfigSpec.DoubleValue LOOT_CHEST_CHANCE;
    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> LOOT_CHEST_TABLES;

    public static final ForgeConfigSpec.BooleanValue MOB_DROP_ENABLED;
    public static final ForgeConfigSpec.DoubleValue MOB_DROP_CHANCE;

    public static final ForgeConfigSpec.ConfigValue<List<? extends Integer>> BACKGROUND_MUSIC_DISCS;

    public static final ForgeConfigSpec.BooleanValue AUTO_STOP_ENABLED;

    public static final ForgeConfigSpec.ConfigValue<List<? extends Integer>> LEGENDARY_DISCS;
    public static final ForgeConfigSpec.ConfigValue<List<? extends Integer>> EPIC_DISCS;
    public static final ForgeConfigSpec.ConfigValue<List<? extends Integer>> RARE_DISCS;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();

        builder.push("loot_chests");

        LOOT_CHEST_ENABLED = builder
                .comment("Should MyMusic discs be able to appear in loot chests (dungeons, mineshafts, etc.)?")
                .define("enabled", true);

        LOOT_CHEST_CHANCE = builder
                .comment("Chance (0.0 to 1.0) that an affected chest contains ONE random disc.",
                        "0.2 = 20% chance per chest. Only relevant if 'enabled' is true.")
                .defineInRange("chance", 0.2, 0.0, 1.0);

        LOOT_CHEST_TABLES = builder
                .comment("List of loot table IDs in which discs can appear.")
                .defineList("tables", Arrays.asList(
                        "minecraft:chests/simple_dungeon",
                        "minecraft:chests/abandoned_mineshaft",
                        "minecraft:chests/stronghold_corridor",
                        "minecraft:chests/stronghold_crossing",
                        "minecraft:chests/stronghold_library",
                        "minecraft:chests/jungle_temple",
                        "minecraft:chests/desert_pyramid",
                        "minecraft:chests/woodland_mansion",
                        "minecraft:chests/ancient_city",
                        "minecraft:chests/bastion_treasure",
                        "minecraft:chests/nether_bridge",
                        "minecraft:chests/shipwreck_treasure",
                        "minecraft:chests/buried_treasure",
                        "minecraft:chests/village/village_desert_house",
                        "minecraft:chests/village/village_plains_house"
                ), obj -> obj instanceof String);

        builder.pop();

        builder.push("mob_drops");

        MOB_DROP_ENABLED = builder
                .comment("Should hostile mobs occasionally drop a disc on death?")
                .define("enabled", true);

        MOB_DROP_CHANCE = builder
                .comment("Chance (0.0 to 1.0) that a killed hostile mob drops ONE random disc.",
                        "0.002 = 0.2% chance per kill.")
                .defineInRange("chance", 0.002, 0.0, 1.0);

        builder.pop();

        builder.push("ambient_music");

        BACKGROUND_MUSIC_DISCS = builder
                .comment("Which disc numbers should ADDITIONALLY play as normal background music?",
                        "Enter only the number, e.g.: background_music_discs = [1, 4, 6, 12, 41]",
                        "Only discs whose .ogg file exists in config/MyMusic/Official/Music/ are used.",
                        "They play in all Overworld biomes that have their own music pool (forests,",
                        "deserts, jungles, mountains, caves, swamps ...). The generic 'music.game'",
                        "pool is NOT used, to avoid frequent playback in modded dimensions.")
                .defineList("background_music_discs", new ArrayList<>(DEFAULT_BACKGROUND_DISCS),
                        obj -> obj instanceof Integer);

        builder.pop();

        builder.push("playback");

        AUTO_STOP_ENABLED = builder
                .comment("Force-stop: once the built-in length of a disc has elapsed,",
                        "the jukebox ejects the disc so the sound really stops.",
                        "Set to false to keep vanilla behaviour (disc stays inside until taken out).")
                .define("auto_stop_enabled", true);

        builder.pop();

        builder.push("rarity");

        LEGENDARY_DISCS = builder
                .comment("Legendary discs (gold name, found least often).")
                .defineList("legendary_discs", Arrays.asList(20, 40, 60, 80, 100),
                        obj -> obj instanceof Integer);

        EPIC_DISCS = builder
                .comment("Epic discs (purple name).")
                .defineList("epic_discs", Arrays.asList(5, 15, 25, 35, 45, 55, 65, 75, 85, 95),
                        obj -> obj instanceof Integer);

        RARE_DISCS = builder
                .comment("Rare discs (aqua name). All others are common.")
                .defineList("rare_discs", Arrays.asList(1, 9, 13, 17, 21, 29, 33, 37, 41, 49, 53, 57, 61, 69, 73, 77, 81, 89, 93, 97),
                        obj -> obj instanceof Integer);

        builder.pop();

        COMMON_SPEC = builder.build();
    }

    /**
     * Background disc list that is safe to call at any time. If Forge has not
     * loaded the config yet (early resource loading), the value is read
     * directly from the .toml file; if that fails too, the default is used.
     */
    public static List<Integer> getBackgroundDiscs() {
        try {
            List<Integer> result = new ArrayList<>();
            for (Object o : BACKGROUND_MUSIC_DISCS.get()) {
                if (o instanceof Number n) {
                    result.add(n.intValue());
                }
            }
            return result;
        } catch (IllegalStateException notLoadedYet) {
            return readBackgroundDiscsFromFile();
        }
    }

    private static List<Integer> readBackgroundDiscsFromFile() {
        Path path = FMLPaths.CONFIGDIR.get().resolve(FILE_NAME);
        try {
            if (Files.exists(path)) {
                String content = new String(Files.readAllBytes(path), StandardCharsets.UTF_8);
                Matcher m = Pattern.compile("background_music_discs\\s*=\\s*\\[([^\\]]*)\\]").matcher(content);
                if (m.find()) {
                    List<Integer> result = new ArrayList<>();
                    Matcher num = Pattern.compile("\\d+").matcher(m.group(1));
                    while (num.find()) {
                        result.add(Integer.parseInt(num.group()));
                    }
                    return result;
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("[MyMusic] Could not read background_music_discs from config file: " + e.getMessage());
        }
        return new ArrayList<>(DEFAULT_BACKGROUND_DISCS);
    }
}
