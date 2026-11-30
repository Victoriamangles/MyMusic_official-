package com.victoriamangles.mymusicmain;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.RecordItem;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.HashMap;
import java.util.Map;

public class ModItems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MyMusicMain.MODID);

    public static final Map<String, RegistryObject<Item>> ITEM_MAP = new HashMap<>();

    static {
        for (ModDiscs.DiscDefinition disc : ModDiscs.ALL) {
<<<<<<< HEAD:src/main/java/com/victoriamangles/mymusic/ModItems.java
            // Laenge kommt bereits fertig aus ModDiscs.ALL (via ModDiscLengths).
            // WICHTIG: In diesem Environment wird der Laengen-Wert direkt als
            // Sekunden interpretiert, nicht als Ticks - empirisch bestaetigt.
=======
            // Laenge in SEKUNDEN: Der hier benutzte Vanilla-Konstruktor
            // RecordItem(int, SoundEvent, Properties, int lengthInSeconds) rechnet intern
            // selbst x20 in Ticks um (im Forge-47.4.2-Bytecode geprueft, 26.11.2026).
            // Nur der Supplier-Konstruktor erwartet Ticks. Daher hier KEIN x20.
            int lengthValue = disc.lengthInSeconds();
>>>>>>> 912f588a1a5f369749fd5947f9bf7f03ce0512c9:src/main/java/com/victoriamangles/mymusicmain/ModItems.java
            RegistryObject<Item> item = ITEMS.register(disc.id(), () -> new RecordItem(
                    disc.comparatorOutput(),
                    ModSounds.SOUND_MAP.get(disc.id()).get(),
                    new Item.Properties()
                            .stacksTo(1)
                            .rarity(Rarity.RARE),
                    lengthValue
            ));
            ITEM_MAP.put(disc.id(), item);
        }
    }
}
