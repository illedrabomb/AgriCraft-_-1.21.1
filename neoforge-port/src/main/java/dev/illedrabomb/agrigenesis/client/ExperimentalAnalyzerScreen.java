package dev.illedrabomb.agrigenesis.client;

import dev.illedrabomb.agrigenesis.content.ExperimentalAnalyzerMenu;
import dev.illedrabomb.agrigenesis.content.SeedJournalItem;
import dev.illedrabomb.agrigenesis.content.ResearchBookItem;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public final class ExperimentalAnalyzerScreen extends AbstractContainerScreen<ExperimentalAnalyzerMenu> {
    private final Button[] books = new Button[4];
    private Screen journal;
    private int openSlot = -1;
    private boolean pointerEvent, swallowRelease;

    public ExperimentalAnalyzerScreen(ExperimentalAnalyzerMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        imageWidth = 176;
        imageHeight = 166;
        inventoryLabelY = 72;
    }

    @Override protected void init() {
        super.init();
        for (int i = 0; i < books.length; i++) {
            final int slot = i + 1;
            books[i] = addRenderableWidget(Button.builder(Component.literal("B"), b -> openBook(slot))
                    .bounds(leftPos + 44 + i * 24, topPos + 37, 18, 14)
                    .tooltip(Tooltip.create(Component.translatable("screen.agrigenesis.analyzer.read_book_help"))).build());
            books[i].active = canRead(slot);
        }
        if (journal != null) journal.init(minecraft, width, height);
    }
    private boolean canRead(int slot) {
        var item = menu.slots.get(slot).getItem().getItem();
        return menu.getCarried().isEmpty() && (item instanceof SeedJournalItem || item instanceof ResearchBookItem);
    }
    private void openBook(int slot) {
        if (!canRead(slot)) return;
        hoveredSlot = null;
        var stack = menu.slots.get(slot).getItem();
        journal = stack.getItem() instanceof SeedJournalItem ? SeedJournalScreen.embedded(stack, this::closeBook)
                : VanillaResearchBookScreen.embedded(stack, this::closeBook);
        openSlot = slot;
        journal.init(minecraft, width, height);
    }
    private void closeBook() {
        swallowRelease |= pointerEvent;
        journal = null; openSlot = -1; hoveredSlot = null; setDragging(false); setFocused(null);
    }
    @Override protected void containerTick() {
        super.containerTick();
        for (int i = 0; i < books.length; i++) books[i].active = canRead(i + 1);
        if (journal != null) {
            if (!canRead(openSlot)) closeBook();
            else { if (journal instanceof SeedJournalScreen seedBook) seedBook.updateJournal(menu.slots.get(openSlot).getItem()); journal.tick(); }
        }
    }
    @Override public void onClose() { if (journal != null) closeBook(); else super.onClose(); }
    @Override public void removed() { journal = null; super.removed(); }
    @Override public boolean mouseClicked(double x, double y, int button) {
        if (journal == null) return super.mouseClicked(x, y, button);
        pointerEvent = true; try { return journal.mouseClicked(x, y, button); } finally { pointerEvent = false; }
    }
    @Override public boolean mouseReleased(double x, double y, int button) {
        if (swallowRelease) { swallowRelease = false; return true; }
        return journal != null ? journal.mouseReleased(x, y, button) : super.mouseReleased(x, y, button);
    }
    @Override public boolean mouseDragged(double x, double y, int button, double dx, double dy) { return journal != null ? journal.mouseDragged(x,y,button,dx,dy) : super.mouseDragged(x,y,button,dx,dy); }
    @Override public boolean mouseScrolled(double x, double y, double dx, double dy) { return journal != null ? journal.mouseScrolled(x,y,dx,dy) : super.mouseScrolled(x,y,dx,dy); }
    @Override public void mouseMoved(double x, double y) { if (journal != null) journal.mouseMoved(x,y); else super.mouseMoved(x,y); }
    @Override public boolean keyPressed(int key, int scan, int mods) { return journal != null ? journal.keyPressed(key,scan,mods) : super.keyPressed(key,scan,mods); }
    @Override public boolean keyReleased(int key, int scan, int mods) { return journal != null ? journal.keyReleased(key,scan,mods) : super.keyReleased(key,scan,mods); }
    @Override public boolean charTyped(char character, int mods) { return journal != null ? journal.charTyped(character,mods) : super.charTyped(character,mods); }
    @Override public net.minecraft.world.inventory.Slot getSlotUnderMouse() { return journal != null ? null : super.getSlotUnderMouse(); }

    @Override protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        graphics.fill(leftPos, topPos, leftPos + imageWidth, topPos + imageHeight, 0xff514031);
        graphics.fill(leftPos + 2, topPos + 2, leftPos + imageWidth - 2, topPos + imageHeight - 2, 0xffd5c3a0);
        graphics.fill(leftPos + 6, topPos + 18, leftPos + imageWidth - 6, topPos + 70, 0xffb5a080);
        graphics.fill(leftPos + 87, topPos + 41, leftPos + 89, topPos + 48, 0xff66503a);
        graphics.fill(leftPos + 52, topPos + 46, leftPos + 126, topPos + 48, 0xff66503a);
        for (var slot : menu.slots) {
            int x = leftPos + slot.x, y = topPos + slot.y;
            graphics.fill(x - 1, y - 1, x + 17, y + 17, 0xff555555);
            graphics.fill(x, y, x + 16, y + 16, 0xff8b8b8b);
        }
    }

    @Override protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        graphics.drawString(font, font.plainSubstrByWidth(title.getString(), 160), 8, 6, 0x403020, false);
        graphics.drawString(font, playerInventoryTitle, 8, inventoryLabelY, 0x403020, false);
        var seed = menu.slots.get(0).getItem();
        var genome = seed.get(dev.illedrabomb.agrigenesis.content.CropComponents.GENOME.get());
        if (genome != null && dev.illedrabomb.agrigenesis.content.CropItems.isAnalyzed(seed)) {
            graphics.drawString(font, "G " + genome.growth(), 12, 24, 0x304b29, false);
            graphics.drawString(font, "Y " + genome.gain(), 12, 35, 0x63421f, false);
            graphics.drawString(font, "S " + genome.strength(), 110, 24, 0x49466c, false);
        }
        for (int i = 0; i < 4; i++)
            graphics.drawString(font, Integer.toString(i + 1), 35 + i * 24, 56, 0x403020, false);
    }

    @Override public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        if (journal != null) { journal.render(graphics, mouseX, mouseY, partialTick); return; }
        super.render(graphics, mouseX, mouseY, partialTick);
        renderTooltip(graphics, mouseX, mouseY);
    }
}
