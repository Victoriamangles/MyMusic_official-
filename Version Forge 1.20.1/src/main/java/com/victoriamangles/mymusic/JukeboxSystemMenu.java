package com.victoriamangles.mymusic;

import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

import static com.victoriamangles.mymusic.JukeboxSystemBlockEntity.IN;
import static com.victoriamangles.mymusic.JukeboxSystemBlockEntity.OUT;
import static com.victoriamangles.mymusic.JukeboxSystemBlockEntity.PLAYLIST;
import static com.victoriamangles.mymusic.JukeboxSystemBlockEntity.SIZE;

public class JukeboxSystemMenu extends AbstractContainerMenu {

    // Knopf-Nummern (laufen ueber das Vanilla-Paket "Menue-Knopf", max. 127)
    public static final int PLAY = 0;
    public static final int STOP = 1;
    public static final int REPLAY = 2;
    public static final int SHUFFLE = 3;
    public static final int NORMAL = 4;
    public static final int EJECT = 5;
    public static final int SELECT = 10;

    /** Item-Positionen aus der Vorlage (GUI-Pixel). */
    private static final int[] COL = {7, 25, 44, 62, 80, 98, 116, 135, 153};
    private static final int[] ROW = {100, 119, 138};
    private static final int HOTBAR = 162;

    public final Container box;
    public final ContainerData data;

    public JukeboxSystemMenu(int id, Inventory inventory) {
        this(id, inventory, new SimpleContainer(SIZE), new SimpleContainerData(3));
    }

    public JukeboxSystemMenu(int id, Inventory inventory, Container box, ContainerData data) {
        super(ModJukebox.MENU.get(), id);
        this.box = box;
        this.data = data;

        // Playlist: unsichtbare Plaetze, nur damit Vanilla den Inhalt an den Client schickt
        for (int i = 0; i < PLAYLIST; i++) {
            addSlot(new Slot(box, i, -10000, -10000) {
                @Override
                public boolean mayPlace(ItemStack stack) {
                    return false;
                }

                @Override
                public boolean mayPickup(Player player) {
                    return false;
                }

                @Override
                public boolean isActive() {
                    return false;
                }
            });
        }
        addSlot(new Slot(box, IN, 6, 29) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return JukeboxSystemBlockEntity.isDisc(stack);
            }
        });
        addSlot(new Slot(box, OUT, 6, 67) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return false;
            }
        });
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                addSlot(new Slot(inventory, col + row * 9 + 9, COL[col], ROW[row]));
            }
        }
        for (int col = 0; col < 9; col++) {
            addSlot(new Slot(inventory, col, COL[col], HOTBAR));
        }
        addDataSlots(data);
    }

    @Override
    public boolean clickMenuButton(Player player, int button) {
        if (box instanceof JukeboxSystemBlockEntity jukebox) {
            jukebox.press(button, player);
        }
        return true;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = slots.get(index);
        if (!slot.hasItem() || !slot.mayPickup(player)) {
            return ItemStack.EMPTY;
        }
        ItemStack stack = slot.getItem();
        ItemStack copy = stack.copy();
        int playerStart = SIZE;
        if (index < playerStart) {
            if (!moveItemStackTo(stack, playerStart, slots.size(), true)) {
                return ItemStack.EMPTY;
            }
        } else if (!JukeboxSystemBlockEntity.isDisc(stack) || !moveItemStackTo(stack, IN, IN + 1, false)) {
            return ItemStack.EMPTY;
        }
        if (stack.isEmpty()) {
            slot.set(ItemStack.EMPTY);
        } else {
            slot.setChanged();
        }
        return copy;
    }

    @Override
    public boolean stillValid(Player player) {
        return box.stillValid(player);
    }
}
