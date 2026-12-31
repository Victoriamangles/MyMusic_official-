package com.victoriamangles.mymusic;

import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.RecordItem;
import net.minecraft.network.chat.Component;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Inhalt: Plaetze 0..PLAYLIST-1 = Playlist, IN = "Disc In", OUT = "Disc Out".
 * Eine in "Disc In" gelegte Disc wandert sofort ans Ende der Liste.
 */
public class JukeboxSystemBlockEntity extends BlockEntity implements Container, MenuProvider {

    public static final int PLAYLIST = 64;
    public static final int IN = PLAYLIST;
    public static final int OUT = PLAYLIST + 1;
    public static final int SIZE = PLAYLIST + 2;

    public static final int MODE_NORMAL = 0;
    public static final int MODE_REPLAY = 1;
    public static final int MODE_SHUFFLE = 2;

    private final NonNullList<ItemStack> items = NonNullList.withSize(SIZE, ItemStack.EMPTY);
    private int mode = MODE_NORMAL;
    private int selected = 0;
    private int playing = -1;
    private int ticksLeft = 0;

    public final ContainerData data = new ContainerData() {
        @Override
        public int get(int index) {
            return switch (index) {
                case 0 -> mode;
                case 1 -> selected;
                default -> playing + 1;
            };
        }

        @Override
        public void set(int index, int value) {
        }

        @Override
        public int getCount() {
            return 3;
        }
    };

    public JukeboxSystemBlockEntity(BlockPos pos, BlockState state) {
        super(ModJukebox.BLOCK_ENTITY.get(), pos, state);
    }

    public static boolean isDisc(ItemStack stack) {
        return stack.getItem() instanceof RecordItem;
    }

    public int count() {
        int n = 0;
        while (n < PLAYLIST && !items.get(n).isEmpty()) {
            n++;
        }
        return n;
    }

    // ------------------------------------------------------------ Bedienung

    public void press(int button, Player player) {
        if (button == JukeboxSystemMenu.PLAY) {
            play(selected);
        } else if (button == JukeboxSystemMenu.STOP) {
            stop();
        } else if (button == JukeboxSystemMenu.REPLAY) {
            mode = MODE_REPLAY;
        } else if (button == JukeboxSystemMenu.SHUFFLE) {
            mode = MODE_SHUFFLE;
        } else if (button == JukeboxSystemMenu.NORMAL) {
            mode = MODE_NORMAL;
        } else if (button == JukeboxSystemMenu.EJECT) {
            eject();
        } else if (button >= JukeboxSystemMenu.SELECT && button - JukeboxSystemMenu.SELECT < count()) {
            selected = button - JukeboxSystemMenu.SELECT;
        }
        setChanged();
    }

    private void play(int index) {
        if (level == null || index < 0 || index >= count()) {
            return;
        }
        ItemStack stack = items.get(index);
        if (!(stack.getItem() instanceof RecordItem record)) {
            return;
        }
        playing = index;
        selected = index;
        ticksLeft = Math.max(20, record.getLengthInTicks());
        level.levelEvent(null, 1010, worldPosition, Item.getId(record));
    }

    public void stop() {
        if (level != null && playing >= 0) {
            level.levelEvent(1011, worldPosition, 0);
        }
        playing = -1;
        ticksLeft = 0;
    }

    private void eject() {
        int n = count();
        if (selected < 0 || selected >= n || !items.get(OUT).isEmpty()) {
            return;
        }
        if (playing == selected) {
            stop();
        } else if (playing > selected) {
            playing--;
        }
        items.set(OUT, items.get(selected));
        for (int i = selected; i < PLAYLIST - 1; i++) {
            items.set(i, items.get(i + 1));
        }
        items.set(PLAYLIST - 1, ItemStack.EMPTY);
        selected = Math.max(0, Math.min(selected, count() - 1));
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, JukeboxSystemBlockEntity box) {
        ItemStack in = box.items.get(IN);
        if (!in.isEmpty()) {
            int n = box.count();
            if (n < PLAYLIST) {
                box.items.set(n, in.split(1));
                box.setChanged();
                if (n + 1 >= 10) {
                    ModAchievements.awardNearby(level, pos, "playlist");
                }
            }
        }
        if (box.playing < 0 || --box.ticksLeft > 0) {
            return;
        }
        int n = box.count();
        int next;
        if (box.mode == MODE_REPLAY) {
            next = box.playing;
        } else if (box.mode == MODE_SHUFFLE && n > 1) {
            next = level.getRandom().nextInt(n - 1);
            if (next >= box.playing) {
                next++;
            }
        } else {
            next = box.playing + 1;
        }
        box.stop();
        if (next < n) {
            box.play(next);
        }
    }

    // ------------------------------------------------------------ Speichern

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        items.clear();
        ContainerHelper.loadAllItems(tag, items);
        mode = tag.getInt("Mode");
        selected = tag.getInt("Selected");
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        ContainerHelper.saveAllItems(tag, items);
        tag.putInt("Mode", mode);
        tag.putInt("Selected", selected);
    }

    // ------------------------------------------------------------ Container

    @Override
    public int getContainerSize() {
        return SIZE;
    }

    @Override
    public boolean isEmpty() {
        return items.stream().allMatch(ItemStack::isEmpty);
    }

    @Override
    public ItemStack getItem(int slot) {
        return items.get(slot);
    }

    @Override
    public ItemStack removeItem(int slot, int amount) {
        ItemStack stack = ContainerHelper.removeItem(items, slot, amount);
        setChanged();
        return stack;
    }

    @Override
    public ItemStack removeItemNoUpdate(int slot) {
        return ContainerHelper.takeItem(items, slot);
    }

    @Override
    public void setItem(int slot, ItemStack stack) {
        items.set(slot, stack);
        setChanged();
    }

    @Override
    public boolean stillValid(Player player) {
        return level != null && level.getBlockEntity(worldPosition) == this
                && player.distanceToSqr(worldPosition.getX() + 0.5, worldPosition.getY() + 0.5,
                worldPosition.getZ() + 0.5) <= 64;
    }

    @Override
    public void clearContent() {
        items.clear();
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.mymusic.steampunk_jukebox");
    }

    @Override
    public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
        return new JukeboxSystemMenu(id, inventory, this, data);
    }
}
