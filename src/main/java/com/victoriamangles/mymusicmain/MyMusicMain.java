package com.victoriamangles.mymusicmain;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig.Type;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(MyMusicMain.MODID)
public class MyMusicMain {

    public static final String MODID = "mymusicmain";

    public MyMusicMain() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModSounds.SOUNDS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModCreativeTab.CREATIVE_MODE_TABS.register(modEventBus);

<<<<<<< HEAD:src/main/java/com/victoriamangles/mymusic/MyMusic.java
        ModLoadingContext.get().registerConfig(Type.COMMON, ModConfig.COMMON_SPEC, "MyMusic/mymusic-common.toml");
=======
        ModLoadingContext.get().registerConfig(Type.COMMON, ModConfig.COMMON_SPEC, "MyMusic/mymusicmain-common.toml");
>>>>>>> 912f588a1a5f369749fd5947f9bf7f03ce0512c9:src/main/java/com/victoriamangles/mymusicmain/MyMusicMain.java
    }
}
