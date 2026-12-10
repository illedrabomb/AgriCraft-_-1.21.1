package dev.illedrabomb.agrigenesis.client;

import dev.illedrabomb.agrigenesis.CropGeneticsMod;
import dev.illedrabomb.agrigenesis.content.CropComponents;
import dev.illedrabomb.agrigenesis.content.CropItems;
import dev.illedrabomb.agrigenesis.content.SeedJournalItem;
import dev.illedrabomb.agrigenesis.content.ResearchBookItem;
import net.minecraft.client.gui.screens.Screen;
import dev.illedrabomb.agrigenesis.content.CropSpeciesNames;
import dev.illedrabomb.agrigenesis.genetics.Genome;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;

/**
 * Reuses the original AgriCraft 186x186 analyzer art and slot locations.
 * When a chest is attached, it is displayed in an independent right pane.
 */
public final class ClassicSeedAnalyzerScreen<T extends AbstractContainerMenu>
        extends AbstractContainerScreen<T> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(
            CropGeneticsMod.MOD_ID, "textures/gui/seed_analyzer_gui.png");
    private static final int PANEL_WIDTH = 186;
    private final boolean withChest;
    private Button readBook;
    private AnalyzerLayout analyzerLayout;
    private Screen journal;
    private boolean journalPointerEvent;
    private boolean swallowJournalRelease;

    public ClassicSeedAnalyzerScreen(T menu, Inventory inventory, Component title, boolean withChest) {
        super(menu, inventory, title);
        this.withChest = withChest;
        imageWidth = withChest ? 374 : PANEL_WIDTH;
        imageHeight = 186;
        inventoryLabelX = 13;
        inventoryLabelY = 92;
    }

    @Override
    protected void init() {
        analyzerLayout=AnalyzerLayout.fit(width,height,withChest);
        int realWidth=width,realHeight=height;
        width=analyzerLayout.virtualWidth();height=analyzerLayout.virtualHeight();
        try { super.init(); } finally { width=realWidth;height=realHeight; }
        readBook = addRenderableWidget(Button.builder(
                Component.translatable("screen.agrigenesis.analyzer.read_book"), b -> openJournal())
                .bounds(leftPos + 49, topPos + 70, 35, 18)
                .tooltip(Tooltip.create(Component.translatable("screen.agrigenesis.analyzer.read_book_help")))
                .build());
        readBook.active = canReadJournal();
        if (journal != null) journal.init(minecraft, width, height);
    }

    private boolean canReadJournal() {
        var item = menu.slots.get(1).getItem().getItem();
        return menu.getCarried().isEmpty() && (item instanceof SeedJournalItem || item instanceof ResearchBookItem);
    }

    private void openJournal() {
        if (!canReadJournal()) return;
        // Keep this exact container screen selected. Replacing it would call
        // AbstractContainerScreen.removed() and disturb the owning menu.
        hoveredSlot = null;
        var stack = menu.slots.get(1).getItem();
        journal = stack.getItem() instanceof SeedJournalItem
                ? SeedJournalScreen.embedded(stack, this::closeJournal)
                : VanillaResearchBookScreen.embedded(stack, this::closeJournal);
        journal.init(minecraft, width, height);
    }

    private void closeJournal() {
        // A return-button press must not release into a hidden inventory slot.
        swallowJournalRelease |= journalPointerEvent;
        journal = null;
        hoveredSlot = null;
        setDragging(false);
        setFocused(null);
    }

    @Override protected void containerTick() {
        super.containerTick();
        readBook.active = canReadJournal();
        if (journal != null) {
            if (!canReadJournal()) closeJournal();
            else {
                if (journal instanceof SeedJournalScreen seedBook) seedBook.updateJournal(menu.slots.get(1).getItem());
                journal.tick();
            }
        }
    }

    @Override public void onClose() {
        if (journal != null) closeJournal();
        else super.onClose();
    }

    @Override public void removed() {
        journal = null;
        super.removed();
    }

    @Override public boolean mouseClicked(double x, double y, int button) {
        if (journal == null) return super.mouseClicked(analyzerLayout.pointer(x), analyzerLayout.pointer(y), button);
        journalPointerEvent = true;
        try { return journal.mouseClicked(x, y, button); }
        finally { journalPointerEvent = false; }
    }
    @Override public boolean mouseReleased(double x, double y, int button) {
        if (swallowJournalRelease) { swallowJournalRelease = false; return true; }
        return journal != null ? journal.mouseReleased(x, y, button) : super.mouseReleased(analyzerLayout.pointer(x), analyzerLayout.pointer(y), button);
    }
    @Override public boolean mouseDragged(double x, double y, int button, double dx, double dy) {
        return journal != null ? journal.mouseDragged(x, y, button, dx, dy) : super.mouseDragged(analyzerLayout.pointer(x), analyzerLayout.pointer(y), button, analyzerLayout.pointer(dx), analyzerLayout.pointer(dy));
    }
    @Override public boolean mouseScrolled(double x, double y, double dx, double dy) {
        return journal != null ? journal.mouseScrolled(x, y, dx, dy) : super.mouseScrolled(analyzerLayout.pointer(x), analyzerLayout.pointer(y), dx, dy);
    }
    @Override public void mouseMoved(double x, double y) {
        if (journal != null) journal.mouseMoved(x, y); else super.mouseMoved(analyzerLayout.pointer(x), analyzerLayout.pointer(y));
    }
    @Override public boolean keyPressed(int key, int scan, int mods) {
        return journal != null ? journal.keyPressed(key, scan, mods) : super.keyPressed(key, scan, mods);
    }
    @Override public boolean keyReleased(int key, int scan, int mods) {
        return journal != null ? journal.keyReleased(key, scan, mods) : super.keyReleased(key, scan, mods);
    }
    @Override public boolean charTyped(char character, int mods) {
        return journal != null ? journal.charTyped(character, mods) : super.charTyped(character, mods);
    }
    @Override public int getGuiLeft() {
        return journal != null ? JournalLayout.fit(width, height).left() : analyzerLayout == null ? super.getGuiLeft() : analyzerLayout.screen(leftPos);
    }
    @Override public int getGuiTop() {
        return journal != null ? JournalLayout.fit(width, height).top() : analyzerLayout == null ? super.getGuiTop() : analyzerLayout.screen(topPos);
    }
    @Override public int getXSize() {
        return journal != null ? JournalLayout.fit(width, height).width() : analyzerLayout == null ? super.getXSize() : analyzerLayout.screen(imageWidth);
    }
    @Override public int getYSize() {
        return journal != null ? JournalLayout.fit(width, height).height() : analyzerLayout == null ? super.getYSize() : analyzerLayout.screen(imageHeight);
    }
    @Override public net.minecraft.world.inventory.Slot getSlotUnderMouse() {
        return journal != null ? null : super.getSlotUnderMouse();
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        if (journal != null) {
            journal.render(graphics, mouseX, mouseY, partialTick);
            return;
        }
        // AbstractContainerScreen renders its own background exactly once.
        int realWidth=width,realHeight=height;
        width=analyzerLayout.virtualWidth();height=analyzerLayout.virtualHeight();
        graphics.pose().pushPose();graphics.pose().scale(analyzerLayout.scale(),analyzerLayout.scale(),1);
        try {
            int x=(int)analyzerLayout.pointer(mouseX),y=(int)analyzerLayout.pointer(mouseY);
            super.render(graphics,x,y,partialTick);
        } finally { graphics.pose().popPose();width=realWidth;height=realHeight; }
        // Tooltip positioners use window GUI coordinates, not analyzer coordinates.
        renderTooltip(graphics,mouseX,mouseY);
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        graphics.blit(TEXTURE, leftPos, topPos, 0, 0, PANEL_WIDTH, 186, 256, 256);
        graphics.blit(TEXTURE, leftPos + 13, topPos + 25, 0, 186, 56, 56, 256, 256);
        graphics.blit(TEXTURE, leftPos + 25, topPos + 70, 186, 73, 18, 18, 256, 256);

        if (withChest) {
            // No inherited generic chest screen: the 27 slots are explicit.
            int x = leftPos + 188, y = topPos + 3;
            graphics.fill(x, y, x + 182, y + 87, 0xff35261d);
            graphics.fill(x + 3, y + 3, x + 179, y + 84, 0xffc5b592);
            for (int row = 0; row < 3; row++) {
                for (int col = 0; col < 9; col++) {
                    graphics.blit(TEXTURE, leftPos + 198 + col * 18,
                            topPos + 26 + row * 18, 186, 73, 18, 18, 256, 256);
                }
            }
        }
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        graphics.drawString(font, font.plainSubstrByWidth(title.getString(), 166),
                8, 6, 0x404040, false);
        graphics.drawString(font, playerInventoryTitle,
                inventoryLabelX, inventoryLabelY, 0x404040, false);
        if (withChest) {
            graphics.drawString(font, Component.translatable("container.agrigenesis.seed_chest"),
                    199, 9, 0x404040, false);
        }

        ItemStack seed = menu.slots.get(0).getItem();
        Genome genome = seed.get(CropComponents.GENOME.get());
        if (genome == null || !CropItems.isAnalyzed(seed)) {
            graphics.drawString(font, "?", 132, 42, 0x49413a, false);
            return;
        }

        // Genome is synchronized only to the menu viewer, not block watchers.
        String species = CropSpeciesNames.label(genome.plantId()).getString();
        float nameScale=Math.min(1F,88F/Math.max(1,font.width(species)));
        graphics.pose().pushPose();graphics.pose().translate(87,16,0);graphics.pose().scale(nameScale,nameScale,1);
        graphics.drawString(font,species,0,0,0x4b3829,false);graphics.pose().popPose();
        graphics.blit(TEXTURE, 88, 26, 186, 0, 19, 73, 256, 256);
        graphics.drawString(font, Component.translatable("screen.agrigenesis.analyzer.growth_short", genome.growth()),
                110, 31, 0x3e5636, false);
        graphics.drawString(font, Component.translatable("screen.agrigenesis.analyzer.gain_short", genome.gain()),
                110, 51, 0x76512b, false);
        graphics.drawString(font, Component.translatable("screen.agrigenesis.analyzer.strength_short", genome.strength()),
                110, 71, 0x49466c, false);
    }
}
