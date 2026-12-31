package com.victoriamangles.mymusic;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Achievements. Alle Kriterien sind "impossible" und werden hier vergeben.
 * Gefundene Discs merkt sich die versteckte Liste "progress" (ein Kriterium je Disc).
 */
@Mod.EventBusSubscriber(modid = MyMusic.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ModAchievements {

    private static int ticks = 0;

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        if (++ticks % 40 != 0) {
            return;
        }
        MinecraftServer server = event.getServer();
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            scan(server, player);
        }
    }

    private static void scan(MinecraftServer server, ServerPlayer player) {
        var progress = find(server, "progress");
        if (progress == null) {
            return;
        }
        boolean any = false;
        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            ItemStack stack = player.getInventory().getItem(i);
            if (stack.getItem() instanceof TieredDiscItem disc) {
                any = true;
                player.getAdvancements().award(progress, "disc" + disc.number);
                if (ModRarity.tier(disc.number) == ModRarity.Tier.LEGENDARY) {
                    award(player, "legendary");
                }
            }
        }
        if (!any) {
            return;
        }
        int found = 0;
        for (String ignored : player.getAdvancements().getOrStartProgress(progress).getCompletedCriteria()) {
            found++;
        }
        award(player, "root");
        for (int goal : DiscGoals.STEPS) {
            if (found >= goal) {
                award(player, "collect_" + goal);
            }
        }
        if (found >= DiscGoals.all()) {
            award(player, "collect_all");
        }
    }

    public static void award(Player player, String name) {
        if (player instanceof ServerPlayer serverPlayer) {
            MinecraftServer server = ((ServerLevel) serverPlayer.level()).getServer();
            var advancement = find(server, name);
            if (advancement != null) {
                serverPlayer.getAdvancements().award(advancement, "done");
            }
        }
    }

    public static void awardNearby(Level level, BlockPos pos, String name) {
        for (Player player : level.players()) {
            if (player.distanceToSqr(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5) <= 64) {
                award(player, name);
            }
        }
    }

    private static net.minecraft.advancements.Advancement find(MinecraftServer server, String name) {
        return server.getAdvancements().getAdvancement(new ResourceLocation(MyMusic.MODID, name));
    }
}
