package dev.illedrabomb.agrigenesis.client;

import dev.illedrabomb.agrigenesis.content.CropSpeciesNames;
import dev.illedrabomb.agrigenesis.content.ResearchBookData;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import java.util.List;
import java.util.Set;

/** Illustrated two-page research atlas, using registered item artwork. */
public final class VanillaResearchBookScreen extends Screen {
    private final List<String> discoveries;
    private final Set<String> unlocked;
    private final List<ResearchBookData.MutationHint> mutations;
    private int page;
    private int recipePage;
    private Button previousRecipe, nextRecipe;
    private static final int PAPER = 0xffead9ad, INK = 0xff403020;

    private VanillaResearchBookScreen(ItemStack book) {
        super(book.getHoverName());
        discoveries = ResearchBookData.discovered(book);
        unlocked = Set.copyOf(discoveries);
        mutations = ResearchBookData.knownMutations(book);
    }

    public static void open(ItemStack book) {
        Minecraft.getInstance().setScreen(new VanillaResearchBookScreen(book.copy()));
    }

    private int pages() { return Math.max(1, discoveries.size()); }
    private List<ResearchBookData.MutationHint> recipes() {
        if (discoveries.isEmpty()) return List.of();
        String child = discoveries.get(page);
        return mutations.stream().filter(m -> child.equals(m.child())).toList();
    }

    private void changePage(int delta) {
        page = Math.max(0, Math.min(pages() - 1, page + delta));
        recipePage = 0;
    }

    @Override protected void init() {
        addRenderableWidget(Button.builder(Component.literal("<"), b -> changePage(-1))
                .bounds(width / 2 - 102, height / 2 + 68, 24, 20).build());
        addRenderableWidget(Button.builder(Component.literal(">"), b -> changePage(1))
                .bounds(width / 2 + 78, height / 2 + 68, 24, 20).build());
        previousRecipe = addRenderableWidget(Button.builder(Component.literal("<"), b -> recipePage = Math.max(0, recipePage - 1))
                .bounds(width / 2 + 10, height / 2 + 35, 20, 20).build());
        nextRecipe = addRenderableWidget(Button.builder(Component.literal(">"), b -> recipePage = Math.min(Math.max(0, recipes().size() - 1), recipePage + 1))
                .bounds(width / 2 + 82, height / 2 + 35, 20, 20).build());
    }

    private void picture(GuiGraphics g, String species, int center, int y, int scale) {
        if (!unlocked.contains(species)) {
            g.drawCenteredString(font, "?", center, y + 8, INK);
            return;
        }
        g.pose().pushPose();
        g.pose().translate(center - 8 * scale, y, 0);
        g.pose().scale(scale, scale, 1);
        g.renderItem(ResearchBookIcons.produce(species), 0, 0);
        g.pose().popPose();
    }

    private void label(GuiGraphics g, Component text, int center, int y, int maxWidth) {
        g.drawCenteredString(font, font.plainSubstrByWidth(text.getString(), maxWidth), center, y, INK);
    }

    @Override public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        renderBackground(g, mouseX, mouseY, partialTick);
        int cx = width / 2, y = height / 2 - 88;
        g.fill(cx - 114, y, cx + 114, y + 180, 0xff654b32);
        g.fill(cx - 109, y + 5, cx - 2, y + 175, PAPER);
        g.fill(cx + 2, y + 5, cx + 109, y + 175, PAPER);
        g.fill(cx - 2, y + 5, cx + 2, y + 175, 0xffa58b60);
        label(g, Component.translatable("screen.agrigenesis.research.plant"), cx - 55, y + 13, 98);
        label(g, Component.translatable("screen.agrigenesis.research.crossing"), cx + 55, y + 13, 98);
        List<ResearchBookData.MutationHint> recipes = recipes();
        previousRecipe.visible = nextRecipe.visible = recipes.size() > 1;
        previousRecipe.active = recipePage > 0;
        nextRecipe.active = recipePage + 1 < recipes.size();
        if (discoveries.isEmpty()) {
            label(g, Component.translatable("screen.agrigenesis.research.empty"), cx - 55, y + 65, 98);
        } else {
            String species = discoveries.get(page);
            picture(g, species, cx - 55, y + 34, 3);
            label(g, CropSpeciesNames.label(species), cx - 55, y + 92, 98);
            label(g, Component.translatable("screen.agrigenesis.research.discovered"), cx - 55, y + 110, 98);
            if (!recipes.isEmpty()) {
                var recipe = recipes.get(recipePage);
                picture(g, recipe.parentA(), cx + 30, y + 38, 2);
                picture(g, recipe.parentB(), cx + 80, y + 38, 2);
                g.drawCenteredString(font, "+", cx + 55, y + 48, INK);
                g.drawCenteredString(font, "v", cx + 55, y + 77, INK);
                picture(g, recipe.child(), cx + 55, y + 89, 2);
                g.drawCenteredString(font, (recipePage + 1) + "/" + recipes.size(), cx + 55, y + 129, INK);
            } else {
                label(g, Component.translatable("screen.agrigenesis.research.no_crossing"), cx + 55, y + 65, 98);
            }
        }
        g.drawCenteredString(font, (page + 1) + "/" + pages(), cx - 55, y + 158, INK);
        super.render(g, mouseX, mouseY, partialTick);
    }

    @Override public boolean isPauseScreen() { return false; }
}
