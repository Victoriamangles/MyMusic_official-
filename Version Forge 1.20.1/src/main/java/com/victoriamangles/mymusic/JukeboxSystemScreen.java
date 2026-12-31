package com.victoriamangles.mymusic;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.RecordItem;

/** Das Fenster "Jukebox System" genau nach der Vorlage (176 x 186). */
public class JukeboxSystemScreen extends AbstractContainerScreen<JukeboxSystemMenu> {

    private static final ResourceLocation TEXTURE = texture("jukebox_steampunk_gui");
    private static final ResourceLocation THUMB = texture("jukebox_thumb");
    private static final ResourceLocation MARK = texture("jukebox_mark");

    private static final int ROWS = 7;
    private static final float ROW_HEIGHT = 7.8F;
    private static final int LIST_X = 25;
    private static final int LIST_Y = 29;
    private static final int LIST_W = 53;

    // x, y, Breite, Hoehe, Knopf-Nummer
    private static final int[][] BUTTONS = {
            {94, 24, 26, 25, JukeboxSystemMenu.PLAY},
            {94, 58, 26, 25, JukeboxSystemMenu.STOP},
            {138, 16, 32, 11, JukeboxSystemMenu.REPLAY},
            {138, 31, 32, 11, JukeboxSystemMenu.SHUFFLE},
            {138, 46, 32, 11, JukeboxSystemMenu.NORMAL},
            {5, 86, 27, 11, JukeboxSystemMenu.EJECT},
    };

    private int scroll = 0;
    private boolean dragging = false;

    public JukeboxSystemScreen(JukeboxSystemMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        this.imageWidth = 176;
        this.imageHeight = 186;
    }

    private static ResourceLocation texture(String name) {
        return new ResourceLocation("mymusic", "textures/gui/" + name + ".png");
    }

    private int count() {
        int n = 0;
        while (n < JukeboxSystemBlockEntity.PLAYLIST && !menu.box.getItem(n).isEmpty()) {
            n++;
        }
        return n;
    }

    private int maxScroll() {
        return Math.max(0, count() - ROWS);
    }

    private Component songName(ItemStack stack) {
        if (stack.getItem() instanceof RecordItem record) {
            return record.getDisplayName();
        }
        return stack.getHoverName();
    }

    private String shorten(String text, int width) {
        int max = width * 2;
        if (font.width(text) <= max) {
            return text;
        }
        return font.plainSubstrByWidth(text, max - font.width("...")) + "...";
    }

    // ------------------------------------------------------------ Zeichnen (je Version)

    private void image(GuiGraphics g, ResourceLocation tex, int x, int y, int w, int h, int tw, int th) {
        g.blit(tex, x, y, w, h, 0, 0, tw, th, tw, th);
    }

    private void rect(GuiGraphics g, int x1, int y1, int x2, int y2, int color) {
        g.fill(x1, y1, x2, y2, color);
    }

    /** Text halb so gross wie normal, bei Bedarf mit "..." gekuerzt. */
    private void small(GuiGraphics g, String text, float x, float y, int width, int color) {
        g.pose().pushPose();
        g.pose().translate(x, y, 0);
        g.pose().scale(0.5F, 0.5F, 1.0F);
        g.drawString(font, shorten(text, width), 0, 0, color, false);
        g.pose().popPose();
    }

    private void icon(GuiGraphics g, ItemStack stack, float x, float y) {
        g.pose().pushPose();
        g.pose().translate(x, y, 0);
        g.pose().scale(0.45F, 0.45F, 0.45F);
        g.renderItem(stack, 0, 0);
        g.pose().popPose();
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        renderBackground(g);
        super.render(g, mouseX, mouseY, partialTick);
        renderTooltip(g, mouseX, mouseY);
        int row = rowAt(mouseX, mouseY);
        if (row >= 0) {
            g.renderTooltip(font, songName(menu.box.getItem(row)), mouseX, mouseY);
        }
    }

    @Override
    protected void renderLabels(GuiGraphics g, int mouseX, int mouseY) {
        // alle Beschriftungen stecken in der Textur
    }

    @Override
    protected void renderBg(GuiGraphics g, float partialTick, int mouseX, int mouseY) {
        draw(g, mouseX, mouseY);
    }

    private void draw(GuiGraphics g, int mouseX, int mouseY) {
        int x = leftPos;
        int y = topPos;
        image(g, TEXTURE, x, y, 176, 186, 1056, 1116);

        // Kreuz beim aktiven Modus
        int mode = menu.data.get(0);
        int markY = mode == JukeboxSystemBlockEntity.MODE_REPLAY ? 18
                : mode == JukeboxSystemBlockEntity.MODE_SHUFFLE ? 33 : 48;
        image(g, MARK, x + 140, y + markY, 7, 7, 45, 44);

        for (int[] b : BUTTONS) {
            if (inside(mouseX, mouseY, b[0], b[1], b[2], b[3])) {
                rect(g, x + b[0], y + b[1], x + b[0] + b[2], y + b[1] + b[3], 0x30FFFFFF);
            }
        }

        scroll = Math.min(scroll, maxScroll());
        int count = count();
        int selected = menu.data.get(1);
        int playing = menu.data.get(2) - 1;
        for (int i = 0; i < ROWS && scroll + i < count; i++) {
            int index = scroll + i;
            ItemStack stack = menu.box.getItem(index);
            float rowY = LIST_Y + i * ROW_HEIGHT;
            if (index == selected) {
                rect(g, x + LIST_X, y + (int) rowY - 1, x + LIST_X + LIST_W, y + (int) rowY + 6, 0x40FFFFFF);
            }
            icon(g, stack, x + LIST_X + 0.5F, y + rowY - 1.0F);
            small(g, songName(stack).getString(), x + LIST_X + 9, y + rowY + 0.5F, LIST_W - 10,
                    index == playing ? 0xFF7CFF6B : 0xFFFFFFFF);
        }

        int thumbY = maxScroll() == 0 ? 0 : Math.round(43.0F * scroll / maxScroll());
        image(g, THUMB, x + 80, y + 28 + thumbY, 5, 13, 29, 79);

        if (playing >= 0 && playing < count) {
            small(g, songName(menu.box.getItem(playing)).getString(), x + 90, y + 90, 65, 0xFF2A1A0A);
        }
    }

    private boolean inside(double mouseX, double mouseY, int x, int y, int w, int h) {
        double mx = mouseX - leftPos;
        double my = mouseY - topPos;
        return mx >= x && mx < x + w && my >= y && my < y + h;
    }

    private int rowAt(double mouseX, double mouseY) {
        if (!inside(mouseX, mouseY, LIST_X, LIST_Y - 1, LIST_W, (int) (ROWS * ROW_HEIGHT))) {
            return -1;
        }
        int index = scroll + (int) ((mouseY - topPos - LIST_Y + 1) / ROW_HEIGHT);
        return index < count() ? index : -1;
    }

    private void press(int button) {
        minecraft.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0F));
        minecraft.gameMode.handleInventoryButtonClick(menu.containerId, button);
    }

    private void dragTo(double mouseY) {
        double part = (mouseY - topPos - 28 - 6.5) / 43.0;
        scroll = (int) Math.round(Math.max(0, Math.min(1, part)) * maxScroll());
    }

    private boolean click(double mouseX, double mouseY, int button) {
        if (button != 0) {
            return false;
        }
        for (int[] b : BUTTONS) {
            if (inside(mouseX, mouseY, b[0], b[1], b[2], b[3])) {
                press(b[4]);
                return true;
            }
        }
        if (inside(mouseX, mouseY, 164, 4, 7, 7)) {
            onClose();
            return true;
        }
        if (inside(mouseX, mouseY, 80, 28, 5, 56)) {
            dragging = true;
            dragTo(mouseY);
            return true;
        }
        int row = rowAt(mouseX, mouseY);
        if (row >= 0) {
            press(JukeboxSystemMenu.SELECT + row);
            return true;
        }
        return false;
    }

    private boolean wheel(double mouseX, double mouseY, double delta) {
        if (!inside(mouseX, mouseY, 23, 26, 63, 60)) {
            return false;
        }
        scroll = (int) Math.max(0, Math.min(maxScroll(), scroll - Math.signum(delta)));
        return true;
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        return click(mouseX, mouseY, button) || super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double dx, double dy) {
        if (dragging) {
            dragTo(mouseY);
            return true;
        }
        return super.mouseDragged(mouseX, mouseY, button, dx, dy);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        dragging = false;
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double delta) {
        return wheel(mouseX, mouseY, delta) || super.mouseScrolled(mouseX, mouseY, delta);
    }
}
