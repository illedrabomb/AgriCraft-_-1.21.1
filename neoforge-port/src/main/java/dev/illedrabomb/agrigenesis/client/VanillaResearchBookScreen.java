package dev.illedrabomb.agrigenesis.client;

import dev.illedrabomb.agrigenesis.content.ResearchBookData;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import java.util.List;

/** Initial paged research view; final art and mutation pages follow. */
public final class VanillaResearchBookScreen extends Screen {
    private final List<String> discoveries;
    private int page;
    private static final int PAGE_SIZE = 8;

    private VanillaResearchBookScreen(ItemStack book) {
        super(book.getHoverName());
        discoveries = ResearchBookData.discovered(book);
    }

    public static void open(ItemStack book) {
        Minecraft.getInstance().setScreen(new VanillaResearchBookScreen(book.copy()));
    }

    private int pages() { return Math.max(1, (discoveries.size() + PAGE_SIZE - 1) / PAGE_SIZE); }

    @Override protected void init() {
        addRenderableWidget(Button.builder(Component.literal("<"), b -> page = Math.max(0, page - 1))
                .bounds(width / 2 - 95, height / 2 + 65, 24, 20).build());
        addRenderableWidget(Button.builder(Component.literal(">"), b -> page = Math.min(pages() - 1, page + 1))
                .bounds(width / 2 + 71, height / 2 + 65, 24, 20).build());
    }

    @Override public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(graphics, mouseX, mouseY, partialTick);
        int x = width / 2 - 105, y = height / 2 - 88;
        graphics.fill(x, y, x + 210, y + 180, 0xff654b32);
        graphics.fill(x + 5, y + 5, x + 205, y + 175, 0xffead9ad);
        graphics.drawCenteredString(font, title, width / 2, y + 12, 0xff403020);
        for (int i = page * PAGE_SIZE; i < Math.min(discoveries.size(), (page + 1) * PAGE_SIZE); i++) {
            graphics.drawString(font, font.plainSubstrByWidth(discoveries.get(i), 186),
                    x + 12, y + 30 + (i % PAGE_SIZE) * 14, 0xff403020, false);
        }
        graphics.drawCenteredString(font, (page + 1) + "/" + pages(), width / 2, y + 158, 0xff403020);
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override public boolean isPauseScreen() { return false; }
}
