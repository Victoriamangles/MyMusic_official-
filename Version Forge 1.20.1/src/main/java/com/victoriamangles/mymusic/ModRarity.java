package com.victoriamangles.mymusic;

import net.minecraft.ChatFormatting;

/**
 * Seltenheitsstufen der Discs: farbiger Name und Fundchance.
 * Die Zuordnung steht in der Config (Abschnitt "rarity").
 */
public class ModRarity {

    public enum Tier {
        COMMON("common", ChatFormatting.WHITE, 12),
        RARE("rare", ChatFormatting.AQUA, 6),
        EPIC("epic", ChatFormatting.LIGHT_PURPLE, 3),
        LEGENDARY("legendary", ChatFormatting.GOLD, 1);

        public final String key;
        public final ChatFormatting color;
        /** Gewicht in Truhen und bei Mob-Drops: je kleiner, desto seltener. */
        public final int weight;

        Tier(String key, ChatFormatting color, int weight) {
            this.key = key;
            this.color = color;
            this.weight = weight;
        }
    }

    public static Tier tier(int disc) {
        try {
            if (ModConfig.LEGENDARY_DISCS.get().contains(disc)) {
                return Tier.LEGENDARY;
            }
            if (ModConfig.EPIC_DISCS.get().contains(disc)) {
                return Tier.EPIC;
            }
            if (ModConfig.RARE_DISCS.get().contains(disc)) {
                return Tier.RARE;
            }
        } catch (IllegalStateException notLoadedYet) {
            return Tier.COMMON;
        }
        return Tier.COMMON;
    }
}
