package com.victoriamangles.mymusic;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PathPackResources;
import net.minecraft.server.packs.metadata.MetadataSectionType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.server.packs.resources.IoSupplier;
import net.minecraftforge.event.AddPackFindersEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackSelectionConfig;
import java.util.Optional;
import net.minecraftforge.fml.loading.FMLPaths;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Mod.EventBusSubscriber(modid = MyMusic.MODID, bus = Mod.EventBusSubscriber.Bus.BOTH)
public class ModExternalResourcePack {

    private static final String FOLDER_NAME = "MyMusic/Official/Music";
    private static final String NAMESPACE = "mymusic";
    private static final String SOUND_PREFIX = "sounds/records/";

    private static final List<String> AMBIENT_SOUND_EVENTS = List.of(
            // Alle 19 biomspezifischen Overworld-Musikpools aus MC 1.20.1 (geprueft
            // gegen net.minecraft.sounds.SoundEvents, 26.11.2026). Bewusst OHNE den
            // generischen Pool "music.game" (Ebenen, Ozean, Savanne ...), damit
            // Tracks nicht in Mod-Dimensionen wie "The Great Below" laufen.
            "music.overworld.badlands",
            "music.overworld.bamboo_jungle",
            "music.overworld.cherry_grove",
            "music.overworld.deep_dark",
            "music.overworld.desert",
            "music.overworld.dripstone_caves",
            "music.overworld.flower_forest",
            "music.overworld.forest",
            "music.overworld.frozen_peaks",
            "music.overworld.grove",
            "music.overworld.jagged_peaks",
            "music.overworld.jungle",
            "music.overworld.lush_caves",
            "music.overworld.meadow",
            "music.overworld.old_growth_taiga",
            "music.overworld.snowy_slopes",
            "music.overworld.sparse_jungle",
            "music.overworld.stony_peaks",
            "music.overworld.swamp"
    );

    public static Path getExternalMusicFolder() {
        return FMLPaths.CONFIGDIR.get().resolve(FOLDER_NAME);
    }

    public static void ensureFolderExists() {
        try {
            Path folder = getExternalMusicFolder();
            if (!Files.exists(folder)) {
                Files.createDirectories(folder);
            }
            Path packMeta = folder.resolve("pack.mcmeta");
            if (!Files.exists(packMeta)) {
                Files.writeString(packMeta,
                        "{\"pack\":{\"min_format\":97,\"max_format\":97,\"description\":\"MyMusic external tracks\"}}");
            }
        } catch (IOException e) {
            System.err.println("[MyMusic] Konnte externen Musik-Ordner nicht anlegen: " + e.getMessage());
        }
    }

    @SubscribeEvent
    public static void addPackFinders(AddPackFindersEvent event) {
        if (event.getPackType() != PackType.CLIENT_RESOURCES) {
            return;
        }

        ensureFolderExists();
        Path folder = getExternalMusicFolder();
        if (!Files.isDirectory(folder)) {
            return;
        }

        event.addRepositorySource((consumer) -> {
            PackLocationInfo info = new PackLocationInfo(
                    "mymusic_external",
                    Component.literal("MyMusic External Tracks"),
                    PackSource.DEFAULT,
                    Optional.empty());
            Pack.ResourcesSupplier resourcesSupplier = new Pack.ResourcesSupplier() {
                @Override
                public net.minecraft.server.packs.PackMetadataResources openMetadata(PackLocationInfo location) {
                    return new FlatFolderPackResources(location, folder);
                }

                @Override
                public java.util.stream.Stream<PackResources> openResources(PackLocationInfo location, Pack.Metadata metadata) {
                    return java.util.stream.Stream.of(new FlatFolderPackResources(location, folder));
                }
            };
            Pack pack = Pack.readMetaAndCreate(info, resourcesSupplier, PackType.CLIENT_RESOURCES,
                    new PackSelectionConfig(true, Pack.Position.TOP, false));
            if (pack != null) {
                consumer.accept(pack);
            }
        });
    }

    private static byte[] buildDynamicVanillaSoundsJson() {
        // Nur Discs, deren Audiodatei im externen Ordner wirklich liegt (sonst
        // "missing sound"-Warnungen und stumme Ambient-Slots).
        List<Integer> discNumbers = ModConfig.getBackgroundDiscs().stream()
                .filter(n -> n >= 1 && n <= 100)
                .filter(n -> Files.exists(getExternalMusicFolder().resolve("disc" + n + ".ogg")))
                .distinct()
                .toList();

        String soundsArray = discNumbers.stream()
                .map(n -> "{\"name\":\"mymusic:records/disc" + n + "\",\"stream\":true}")
                .collect(Collectors.joining(","));

        String eventsJson = AMBIENT_SOUND_EVENTS.stream()
                .map(event -> "\"" + event + "\":{\"replace\":false,\"sounds\":[" + soundsArray + "]}")
                .collect(Collectors.joining(","));

        return ("{" + eventsJson + "}").getBytes(StandardCharsets.UTF_8);
    }

    private static class FlatFolderPackResources implements PackResources {

        private final PathPackResources delegate;
        private final Path root;

        FlatFolderPackResources(PackLocationInfo info, Path root) {
            this.delegate = new PathPackResources(info, root);
            this.root = root;
        }

        @Override
        public IoSupplier<InputStream> getRootResource(String... elements) {
            return delegate.getRootResource(elements);
        }

        @Override
        public IoSupplier<InputStream> getResource(PackType type, Identifier location) {
            if (type != PackType.CLIENT_RESOURCES) {
                return delegate.getResource(type, location);
            }

            if (NAMESPACE.equals(location.getNamespace())
                    && location.getPath().startsWith(SOUND_PREFIX)) {
                String fileName = location.getPath().substring(SOUND_PREFIX.length());
                Path filePath = root.resolve(fileName);
                if (Files.exists(filePath)) {
                    return () -> Files.newInputStream(filePath);
                }
                return null;
            }

            if ("minecraft".equals(location.getNamespace())
                    && location.getPath().equals("sounds.json")) {
                byte[] data = buildDynamicVanillaSoundsJson();
                return () -> new ByteArrayInputStream(data);
            }

            return delegate.getResource(type, location);
        }

        @Override
        public void listResources(PackType type, String namespace, String path, ResourceOutput resourceOutput) {
            if (type != PackType.CLIENT_RESOURCES) {
                delegate.listResources(type, namespace, path, resourceOutput);
                return;
            }

            if (NAMESPACE.equals(namespace)) {
                try (var stream = Files.list(root)) {
                    stream.filter(p -> p.getFileName().toString().toLowerCase().endsWith(".ogg"))
                            .forEach(oggFile -> {
                                String fileName = oggFile.getFileName().toString();
                                Identifier location =
                                        Identifier.fromNamespaceAndPath(NAMESPACE, SOUND_PREFIX + fileName);
                                if (location.getPath().startsWith(path)) {
                                    resourceOutput.accept(location, () -> Files.newInputStream(oggFile));
                                }
                            });
                } catch (IOException e) {
                    System.err.println("[MyMusic] Fehler beim Auflisten externer Musikdateien: " + e.getMessage());
                }
                return;
            }

            if ("minecraft".equals(namespace) && "sounds.json".startsWith(path)) {
                Identifier location = Identifier.fromNamespaceAndPath("minecraft", "sounds.json");
                byte[] data = buildDynamicVanillaSoundsJson();
                resourceOutput.accept(location, () -> new ByteArrayInputStream(data));
                return;
            }

            delegate.listResources(type, namespace, path, resourceOutput);
        }

        @Override
        public Set<String> getNamespaces(PackType type) {
            return type == PackType.CLIENT_RESOURCES ? Set.of(NAMESPACE, "minecraft") : Set.of();
        }

        @Override
        public <T> T getMetadataSection(MetadataSectionType<T> serializer) throws IOException {
            return delegate.getMetadataSection(serializer);
        }

        @Override
        public PackLocationInfo location() {
            return delegate.location();
        }

        @Override
        public void close() {
            delegate.close();
        }
    }
}
