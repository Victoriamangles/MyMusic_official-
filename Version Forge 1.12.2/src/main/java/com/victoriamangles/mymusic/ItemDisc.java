package com.victoriamangles.mymusic;

import net.minecraft.item.ItemRecord;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.text.translation.I18n;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class ItemDisc extends ItemRecord {

    public final int lengthSeconds;
    private final String id;

    public ItemDisc(String id, SoundEvent sound, int lengthSeconds) {
        super("mymusic." + id, sound);
        this.id = id;
        this.lengthSeconds = lengthSeconds;
        setRegistryName("mymusic", id);
        setUnlocalizedName("mymusic." + id);
        setCreativeTab(MyMusic.TAB);
    }

    @Override
    @SideOnly(Side.CLIENT)
    @SuppressWarnings("deprecation")
    public String getRecordNameLocal() {
        return I18n.translateToLocal("record.mymusic." + id);
    }
}
