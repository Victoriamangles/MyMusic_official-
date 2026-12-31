package com.victoriamangles.mymusic;

import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.Set;
import java.util.function.Supplier;

/** Registrierung der Steampunk-Jukebox. */
public class ModJukebox {

    private static final String NAME = "steampunk_jukebox";

    private static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Registries.BLOCK, MyMusic.MODID);
    private static final DeferredRegister<Item> BLOCK_ITEMS = DeferredRegister.create(Registries.ITEM, MyMusic.MODID);
    private static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, MyMusic.MODID);
    private static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(Registries.MENU, MyMusic.MODID);

    public static final Supplier<Block> BLOCK = BLOCKS.register(NAME, () -> new JukeboxSystemBlock(properties()));

    public static final Supplier<Item> ITEM = BLOCK_ITEMS.register(NAME,
            () -> new BlockItem(BLOCK.get(), itemProperties()));

    public static final Supplier<BlockEntityType<JukeboxSystemBlockEntity>> BLOCK_ENTITY =
            BLOCK_ENTITIES.register(NAME, () ->
                    BlockEntityType.Builder.of(JukeboxSystemBlockEntity::new, BLOCK.get()).build(null));

    public static final Supplier<MenuType<JukeboxSystemMenu>> MENU = MENUS.register(NAME, () ->
            new MenuType<>(JukeboxSystemMenu::new, FeatureFlags.DEFAULT_FLAGS));

    private static BlockBehaviour.Properties properties() {
        BlockBehaviour.Properties p = BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE);
        p = p.strength(2.0F, 6.0F).sound(SoundType.COPPER);
        return p;
    }

    private static Item.Properties itemProperties() {
        Item.Properties p = new Item.Properties();
        return p;
    }

    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
        BLOCK_ITEMS.register(bus);
        BLOCK_ENTITIES.register(bus);
        MENUS.register(bus);
    }
}
