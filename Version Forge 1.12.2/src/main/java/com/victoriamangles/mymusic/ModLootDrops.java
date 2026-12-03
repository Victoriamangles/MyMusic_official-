package com.victoriamangles.mymusic;

import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.IMob;
import net.minecraft.item.ItemStack;
import net.minecraft.world.storage.loot.LootEntry;
import net.minecraft.world.storage.loot.LootEntryItem;
import net.minecraft.world.storage.loot.LootPool;
import net.minecraft.world.storage.loot.RandomValueRange;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraft.world.storage.loot.conditions.RandomChance;
import net.minecraft.world.storage.loot.functions.LootFunction;
import net.minecraftforge.event.LootTableLoadEvent;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import java.util.Arrays;
import java.util.Random;

public class ModLootDrops {

    private static final Random RANDOM = new Random();

    @SubscribeEvent
    public void onLootTableLoad(LootTableLoadEvent event) {
        if (!ModConfig.lootEnabled || MyMusic.DISCS.isEmpty()
                || !Arrays.asList(ModConfig.lootTables).contains(event.getName().toString())) {
            return;
        }
        LootEntry[] entries = new LootEntry[MyMusic.DISCS.size()];
        for (int i = 0; i < entries.length; i++) {
            entries[i] = new LootEntryItem(MyMusic.DISCS.get(i), 1, 0, new LootFunction[0],
                    new LootCondition[0], "mymusic_disc" + (i + 1));
        }
        event.getTable().addPool(new LootPool(entries,
                new LootCondition[]{new RandomChance((float) ModConfig.lootChance)},
                new RandomValueRange(1), new RandomValueRange(0), "mymusic_discs"));
    }

    @SubscribeEvent
    public void onLivingDrops(LivingDropsEvent event) {
        if (!ModConfig.mobEnabled || MyMusic.DISCS.isEmpty() || !(event.getEntity() instanceof IMob)
                || event.getEntity().world.isRemote || RANDOM.nextDouble() >= ModConfig.mobChance) {
            return;
        }
        ItemStack stack = new ItemStack(MyMusic.DISCS.get(RANDOM.nextInt(MyMusic.DISCS.size())));
        event.getDrops().add(new EntityItem(event.getEntity().world, event.getEntity().posX,
                event.getEntity().posY, event.getEntity().posZ, stack));
    }
}
