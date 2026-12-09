package dev.illedrabomb.agrigenesis.client;

import dev.illedrabomb.agrigenesis.content.ExperimentalAnalyzerMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public final class ExperimentalAnalyzerScreen extends AbstractContainerScreen<ExperimentalAnalyzerMenu> {
    public ExperimentalAnalyzerScreen(ExperimentalAnalyzerMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        imageWidth = 176;
        imageHeight = 166;
        inventoryLabelY = 72;
    }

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
        super.render(graphics, mouseX, mouseY, partialTick);
        renderTooltip(graphics, mouseX, mouseY);
    }
}
