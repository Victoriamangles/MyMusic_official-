package com.victoriamangles.mymusic;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.RecordItem;
import net.minecraft.world.level.Level;
import javax.annotation.Nullable;
import java.util.List;

/** Disc mit Seltenheitsstufe (Namensfarbe + Zeile im Tooltip). */
public class TieredDiscItem extends RecordItem {

    public final int number;

    public TieredDiscItem(int number, int comparator, SoundEvent sound, Item.Properties props, int seconds) {
        super(comparator, sound, props, seconds);
        this.number = number;
    }

    @Override
    public Component getName(ItemStack stack) {
        ModRarity.Tier tier = ModRarity.tier(number);
        return super.getName(stack).copy().withStyle(tier.color);
    }

    private Component tierLine() {
        ModRarity.Tier tier = ModRarity.tier(number);
        return Component.translatable("tier.mymusic." + tier.key).withStyle(tier.color);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, level, tooltip, flag);
        tooltip.add(tierLine());
    }
}
