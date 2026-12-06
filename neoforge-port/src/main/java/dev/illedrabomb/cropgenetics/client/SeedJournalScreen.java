package dev.illedrabomb.cropgenetics.client;

import com.mojang.blaze3d.platform.InputConstants;
import dev.illedrabomb.cropgenetics.content.CropSpeciesNames;
import dev.illedrabomb.cropgenetics.content.SeedJournalItem;
import dev.illedrabomb.cropgenetics.content.CropItems;
import dev.illedrabomb.cropgenetics.content.CropComponents;
import dev.illedrabomb.cropgenetics.data.PlantConditionsView;
import dev.illedrabomb.cropgenetics.genetics.Genome;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import java.util.List;
import org.lwjgl.glfw.GLFW;

/** Read-only book. Can also be rendered inside an existing analyzer screen. */
public final class SeedJournalScreen extends Screen {
    private static final int ENTRIES_PER_PAGE = 7;
    private static final int GUIDE_PAGES = 4;
    private static final int MUTATIONS_PER_PAGE = 2;
    private List<String> discovered;
    private List<SeedJournalItem.MutationHint> mutations = List.of();
    private List<JournalRecipeView.OffspringRecipe> selectedOffspring = List.of();
    private List<JournalRecipeView.OffspringRecipe> offspring = List.of();
    private String recipeParent;
    private PlantConditionsView lastRules;
    private final Runnable embeddedClose;
    private JournalLayout layout;
    private int page;
    private Button previous, next, back, overlayKeyButton, mutationLinksButton;
    private boolean awaitingOverlayKey;
    private String selectedSpecies;

    private SeedJournalScreen(ItemStack journal, Runnable embeddedClose) {
        super(Component.translatable("screen.cropgenetics.journal"));
        this.discovered = SeedJournalItem.discovered(journal);
        this.embeddedClose = embeddedClose;
    }

    public static void open(ItemStack journal) {
        Minecraft.getInstance().setScreen(new SeedJournalScreen(journal.copy(), null));
    }

    /** Does not select a new Minecraft screen or touch a container/item. */
    public static SeedJournalScreen embedded(ItemStack journal, Runnable close) {
        return new SeedJournalScreen(journal.copy(), java.util.Objects.requireNonNull(close));
    }

    public void updateJournal(ItemStack journal) {
        List<String> current = SeedJournalItem.discovered(journal);
        if (!discovered.equals(current)) {
            discovered = current;
            if (selectedSpecies != null && !discovered.contains(selectedSpecies)) selectedSpecies = null;
            lastRules = null;
            refreshRecipes();
        }
    }

    private int discoveryPages() { return Math.max(1, (discovered.size() + 6) / 7); }
    private int totalPages() {
        int recipes = recipeParent == null ? mutations.size() : offspring.size();
        return GUIDE_PAGES + discoveryPages() + Math.max(1, (recipes + 1) / 2);
    }

    private void refreshRecipes() {
        PlantConditionsView rules = ClientPlantConditions.current().orElse(null);
        if (rules != lastRules || lastRules == null) {
            lastRules = rules;
            mutations = JournalRecipeView.forBook(discovered, rules);
            if (recipeParent != null && !discovered.contains(recipeParent)) recipeParent = null;
            offspring = JournalRecipeView.forParent(recipeParent, discovered, rules);
            page = Math.min(page, totalPages() - 1);
            updateButtons();
        }
    }

    @Override public void tick() { refreshRecipes(); }

    @Override protected void init() {
        super.init();
        layout = JournalLayout.fit(width, height);
        int bottom = layout.navigationY();
        previous = addRenderableWidget(Button.builder(Component.literal("<"), b -> changePage(-1))
                .bounds(layout.left() + 14, bottom, 36, 20).build());
        next = addRenderableWidget(Button.builder(Component.literal(">"), b -> changePage(1))
                .bounds(layout.left() + layout.width() - 50, bottom, 36, 20).build());
        back = addRenderableWidget(Button.builder(Component.translatable("screen.cropgenetics.journal_back"),
                b -> returnToPlant())
                .bounds(layout.firstX(), layout.top() + layout.height() - 66, layout.pageWidth(), 18).build());
        overlayKeyButton = addRenderableWidget(Button.builder(Component.empty(),
                b -> { awaitingOverlayKey = true; updateButtons(); })
                .bounds(layout.firstX(), layout.top() + 39, layout.pageWidth(), 20).build());
        mutationLinksButton = addRenderableWidget(Button.builder(Component.empty(), b -> openSelectedMutationLinks())
                .bounds(layout.spread() ? layout.secondX() : layout.firstX(),
                        layout.top() + layout.height() - 66, layout.pageWidth(), 18).build());
        if (embeddedClose != null) {
            addRenderableWidget(Button.builder(Component.translatable("screen.cropgenetics.journal.return_analyzer"),
                    b -> onClose()).bounds(width / 2 - 54, bottom, 108, 20).build());
        }
        refreshRecipes();
        updateButtons();
    }

    private void changePage(int direction) {
        awaitingOverlayKey = false;
        selectedSpecies = null;
        page = Math.max(0, Math.min(totalPages() - 1, page + direction));
        if (page < GUIDE_PAGES + discoveryPages()) {
            recipeParent = null;
            offspring = List.of();
        }
        updateButtons();
    }

    private void returnToPlant() {
        if (recipeParent != null) {
            selectedSpecies = recipeParent;
            recipeParent = null;
            offspring = List.of();
            page = GUIDE_PAGES + Math.max(0, discovered.indexOf(selectedSpecies)) / ENTRIES_PER_PAGE;
        } else selectedSpecies = null;
        updateButtons();
    }

    private void updateButtons() {
        if (previous != null) previous.active = page > 0;
        if (next != null) next.active = page + 1 < totalPages();
        selectedOffspring = JournalRecipeView.forParent(selectedSpecies, discovered, lastRules);
        if (back != null) {
            back.visible = selectedSpecies != null || recipeParent != null;
            back.setMessage(Component.translatable(recipeParent == null ? "screen.cropgenetics.journal_back"
                    : "screen.cropgenetics.journal.return_plant"));
        }
        if (mutationLinksButton != null) {
            mutationLinksButton.visible = selectedSpecies != null;
            mutationLinksButton.active = !selectedOffspring.isEmpty();
            mutationLinksButton.setMessage(lastRules == null
                    ? Component.translatable("screen.cropgenetics.journal.offspring_pending")
                    : Component.translatable("screen.cropgenetics.journal.offspring_count", selectedOffspring.size()));
            // In compact mode leave the return-to-list action above this one.
            if (layout != null && !layout.spread())
                mutationLinksButton.setY(layout.top() + layout.height() - 88);
        }
        if (overlayKeyButton != null) {
            overlayKeyButton.visible = page == 3 && selectedSpecies == null;
            overlayKeyButton.setMessage(awaitingOverlayKey
                    ? Component.translatable("screen.cropgenetics.overlay_key_waiting")
                    : Component.translatable("screen.cropgenetics.overlay_key_current",
                            CropGeneticsClient.TOGGLE_CROP_OVERLAY.getTranslatedKeyMessage()));
        }
    }

    private void openSelectedMutationLinks() {
        if (selectedSpecies == null || selectedOffspring.isEmpty()) return;
        recipeParent = selectedSpecies;
        offspring = selectedOffspring;
        page = GUIDE_PAGES + discoveryPages();
        selectedSpecies = null;
        updateButtons();
    }

    @Override public void onClose() {
        if (embeddedClose != null) embeddedClose.run();
        else super.onClose();
    }

    @Override public void renderBackground(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        // Draw only from Screen.render's background hook: never blur drawn text twice.
        super.renderBackground(graphics, mouseX, mouseY, partialTick);
        int l = layout.left(), t = layout.top(), w = layout.width(), h = layout.height();
        graphics.fill(l, t, l + w, t + h, 0xFF493322);
        graphics.fill(l + 4, t + 3, l + w - 4, t + h - 4, 0xFFCAB486);
        graphics.fill(l + 8, t + 7, l + w - 8, t + h - 8, 0xFFF0E3C4);
        if (layout.spread()) {
            graphics.fill(l + w / 2 - 3, t + 8, l + w / 2 + 3, t + h - 8, 0xFFBAA67D);
            graphics.fill(l + w / 2 - 1, t + 8, l + w / 2 + 1, t + h - 8, 0xFF8F7756);
        }
        if (page < GUIDE_PAGES) renderGuide(graphics, mouseX, mouseY);
        else if (page < GUIDE_PAGES + discoveryPages()) renderDiscovered(graphics, mouseX, mouseY);
        else renderMutations(graphics, mouseX, mouseY);
        graphics.drawCenteredString(font, Component.literal((page + 1) + " / " + totalPages()),
                width / 2, t + h - 42, 0x796342);
    }

    private void heading(GuiGraphics g, Component text, int x) {
        g.drawString(font, font.plainSubstrByWidth(text.getString(), layout.pageWidth()),
                x, layout.top() + 17, 0x54351C, false);
    }

    private void paragraph(GuiGraphics g, Component text, int x, int y, int maxWidth, int bottom) {
        if (y + font.lineHeight > bottom) return;
        var lines = font.split(text, maxWidth);
        for (var line : lines) {
            if (y + font.lineHeight > bottom) break;
            g.drawString(font, line, x, y, 0x49301C, false);
            y += font.lineHeight + 2;
        }
    }

    private void icon(GuiGraphics g, ItemStack stack, int x, int y, float scale) {
        g.pose().pushPose();
        g.pose().translate(x, y, 0);
        g.pose().scale(scale, scale, 1);
        g.renderItem(stack, 0, 0);
        g.pose().popPose();
    }

    private void renderGuide(GuiGraphics g, int mouseX, int mouseY) {
        String key = switch (page) {
            case 0 -> "intro"; case 1 -> "genetics"; case 2 -> "crossing"; default -> "overlay";
        };
        heading(g, Component.translatable("screen.cropgenetics.journal_" + key), layout.firstX());
        int y = layout.top() + (page == 3 ? 66 : 43);
        for (int line = page == 3 ? 1 : 0; line < 6; line++) {
            Component text = Component.translatable("screen.cropgenetics.guide_" + page + "_" + line);
            paragraph(g, text, layout.firstX(), y, layout.pageWidth(), layout.top() + layout.height() - 50);
            y += Math.max(18, font.split(text, layout.pageWidth()).size() * (font.lineHeight + 2) + 4);
        }
        if (layout.spread()) {
            heading(g, Component.translatable("screen.cropgenetics.journal.pictures"), layout.secondX());
            var pictures = List.of(CropItems.CROP_STICKS.get().getDefaultInstance(),
                    CropItems.SEED_ANALYZER.get().getDefaultInstance(), CropItems.SEED_JOURNAL.get().getDefaultInstance());
            for (int i = 0; i < pictures.size(); i++) {
                int iy = layout.top() + 42 + i * 44;
                icon(g, pictures.get(i), layout.secondX() + 3, iy, 1.5F);
                paragraph(g, pictures.get(i).getHoverName(), layout.secondX() + 34, iy + 3,
                        layout.pageWidth() - 34, iy + 36);
            }
        }
    }

    private void renderDiscovered(GuiGraphics g, int mouseX, int mouseY) {
        if (selectedSpecies != null) { renderDetail(g, mouseX, mouseY); return; }
        heading(g, Component.translatable("screen.cropgenetics.journal_count", discovered.size()), layout.firstX());
        int first = (page - GUIDE_PAGES) * ENTRIES_PER_PAGE;
        if (discovered.isEmpty()) paragraph(g, Component.translatable("screen.cropgenetics.journal_empty"),
                layout.firstX(), layout.top() + 65, layout.pageWidth(), layout.top() + 150);
        for (int row = 0; row < ENTRIES_PER_PAGE && first + row < discovered.size(); row++) {
            String species = discovered.get(first + row);
            int y = layout.top() + 42 + row * 20;
            boolean hover = mouseX >= layout.firstX() && mouseX < layout.firstX() + layout.pageWidth()
                    && mouseY >= y - 2 && mouseY < y + 18;
            g.fill(layout.firstX(), y - 2, layout.firstX() + layout.pageWidth(), y + 18,
                    hover ? 0xFFE0CCA6 : 0xFFF7EED9);
            g.renderItem(iconFor(species), layout.firstX() + 2, y);
            g.drawString(font, font.plainSubstrByWidth(CropSpeciesNames.label(species).getString(), layout.pageWidth() - 25),
                    layout.firstX() + 23, y + 4, 0x49301C, false);
            if (hover) g.renderTooltip(font, CropSpeciesNames.label(species), mouseX, mouseY);
        }
        if (layout.spread()) {
            heading(g, Component.translatable("screen.cropgenetics.journal.select_plant"), layout.secondX());
            icon(g, CropItems.SEED_JOURNAL.get().getDefaultInstance(), layout.secondX() + 12, layout.top() + 45, 2);
            paragraph(g, Component.translatable("screen.cropgenetics.journal.select_help"), layout.secondX(),
                    layout.top() + 91, layout.pageWidth(), layout.top() + 167);
        }
    }

    private void renderDetail(GuiGraphics g, int mouseX, int mouseY) {
        heading(g, Component.translatable("screen.cropgenetics.journal_plant_detail"), layout.firstX());
        icon(g, iconFor(selectedSpecies), layout.firstX() + 3, layout.top() + 42, 2);
        paragraph(g, CropSpeciesNames.label(selectedSpecies), layout.firstX() + 43, layout.top() + 43,
                layout.pageWidth() - 43, layout.top() + 78);
        paragraph(g, Component.translatable("screen.cropgenetics.journal_unlocked"), layout.firstX(),
                layout.top() + 86, layout.pageWidth(), layout.top() + 112);
        paragraph(g, Component.translatable("screen.cropgenetics.journal_seed_values"), layout.firstX(),
                layout.top() + 113, layout.pageWidth(), layout.top() + 138);
        if (layout.spread()) {
            heading(g, lastRules == null ? Component.translatable("screen.cropgenetics.journal.offspring_pending")
                    : Component.translatable("screen.cropgenetics.journal.offspring_count", selectedOffspring.size()), layout.secondX());
            var related = selectedOffspring.stream().limit(2).toList();
            if (related.isEmpty()) paragraph(g, Component.translatable(lastRules == null
                    ? "jei.cropgenetics.conditions.pending" : "screen.cropgenetics.journal_no_mutations"),
                    layout.secondX(), layout.top() + 45, layout.pageWidth(), layout.top() + 150);
            for (int i = 0; i < related.size(); i++) recipeCard(g, related.get(i), layout.secondX(),
                    layout.top() + 37 + i * 59, layout.pageWidth(), mouseX, mouseY);
        }
    }

    private void renderMutations(GuiGraphics g, int mouseX, int mouseY) {
        int x = layout.secondX();
        boolean parentView = recipeParent != null;
        int recipeCount = parentView ? offspring.size() : mutations.size();
        heading(g, parentView && lastRules == null ? Component.translatable("screen.cropgenetics.journal.offspring_pending")
                : parentView ? Component.translatable("screen.cropgenetics.journal.offspring_count", recipeCount)
                : Component.translatable("screen.cropgenetics.journal_mutations"), x);
        if (recipeCount == 0) {
            paragraph(g, Component.translatable(lastRules == null ? "jei.cropgenetics.conditions.pending"
                    : "screen.cropgenetics.journal_no_mutations"), x, layout.top() + 45,
                    layout.pageWidth(), layout.top() + 160);
        }
        int first = (page - GUIDE_PAGES - discoveryPages()) * MUTATIONS_PER_PAGE;
        for (int row = 0; row < MUTATIONS_PER_PAGE && first + row < recipeCount; row++) {
            int y = layout.top() + 37 + row * 62;
            if (parentView) recipeCard(g, offspring.get(first + row), x, y, layout.pageWidth(), mouseX, mouseY);
            else recipeCard(g, mutations.get(first + row), x, y, layout.pageWidth(), mouseX, mouseY);
        }
        if (layout.spread()) {
            heading(g, Component.translatable("screen.cropgenetics.journal_crossing"), layout.firstX());
            icon(g, parentView ? iconFor(recipeParent) : CropItems.CROP_STICKS.get().getDefaultInstance(),
                    layout.firstX() + 4, layout.top() + 42, 2);
            paragraph(g, Component.translatable(parentView ? "screen.cropgenetics.journal.hidden_help"
                            : "screen.cropgenetics.journal.recipe_setup"),
                    layout.firstX(), layout.top() + 84, layout.pageWidth(),
                    layout.top() + layout.height() - (parentView ? 70 : 59));
        }
        if (!parentView || layout.spread()) g.drawString(font, font.plainSubstrByWidth(Component.translatable(
                "screen.cropgenetics.journal.site_note").getString(), layout.pageWidth()),
                x, layout.top() + layout.height() - 58, 0x796342, false);
    }

    private void recipeCard(GuiGraphics g, SeedJournalItem.MutationHint hint, int x, int y, int w,
                            int mouseX, int mouseY) {
        recipeCard(g, new String[]{hint.parentA(), hint.parentB(), hint.child()}, x, y, w, mouseX, mouseY);
    }

    private void recipeCard(GuiGraphics g, JournalRecipeView.OffspringRecipe hint, int x, int y, int w,
                            int mouseX, int mouseY) {
        recipeCard(g, new String[]{hint.parent(), hint.otherParent(), hint.child()}, x, y, w, mouseX, mouseY);
    }

    private void recipeCard(GuiGraphics g, String[] species, int x, int y, int w,
                            int mouseX, int mouseY) {
        g.fill(x, y, x + w, y + 56, 0xFFE1D0AD);
        g.fill(x + 1, y + 1, x + w - 1, y + 55, 0xFFF8EFD9);
        for (int i = 0; i < 3; i++) {
            int center = x + w * (2 * i + 1) / 6;
            g.fill(center - 11, y + 5, center + 11, y + 27, i == 2 ? 0xFFD8E1B7 : 0xFFE8D9BC);
            if (species[i] != null) g.renderItem(iconFor(species[i]), center - 8, y + 8);
            else g.drawCenteredString(font, "?", center, y + 10, 0x796342);
            Component name = species[i] == null ? Component.translatable("screen.cropgenetics.journal.hidden_species")
                    : CropSpeciesNames.label(species[i]);
            String clipped = font.plainSubstrByWidth(name.getString(), w / 3 - 6);
            g.drawString(font, clipped, center - font.width(clipped) / 2, y + 34,
                    i == 2 ? 0x34502A : 0x49301C, false);
            if (mouseX >= center - w / 6 && mouseX < center + w / 6 && mouseY >= y && mouseY < y + 56)
                g.renderTooltip(font, name, mouseX, mouseY);
        }
        g.drawString(font, "+", x + w / 3 - 3, y + 12, 0x796342, false);
        g.drawString(font, "→", x + w * 2 / 3 - 3, y + 12, 0x796342, false);
    }

    @Override public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0 && selectedSpecies == null && page >= GUIDE_PAGES && page < GUIDE_PAGES + discoveryPages()) {
            int first = (page - GUIDE_PAGES) * ENTRIES_PER_PAGE;
            if (mouseX >= layout.firstX() && mouseX < layout.firstX() + layout.pageWidth()) {
                for (int row = 0; row < ENTRIES_PER_PAGE && first + row < discovered.size(); row++) {
                    int y = layout.top() + 42 + row * 20;
                    if (mouseY >= y - 2 && mouseY < y + 18) {
                        selectedSpecies = discovered.get(first + row);
                        updateButtons();
                        return true;
                    }
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (awaitingOverlayKey) {
            if (keyCode == GLFW.GLFW_KEY_ESCAPE) awaitingOverlayKey = false;
            else if (keyCode == GLFW.GLFW_KEY_BACKSPACE || keyCode == GLFW.GLFW_KEY_DELETE)
                applyOverlayKey(InputConstants.UNKNOWN);
            else if (keyCode != GLFW.GLFW_KEY_UNKNOWN || scanCode > 0)
                applyOverlayKey(JournalKeyInput.resolve(keyCode, scanCode));
            updateButtons();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    private void applyOverlayKey(InputConstants.Key key) {
        Minecraft client = Minecraft.getInstance();
        KeyMapping binding = CropGeneticsClient.TOGGLE_CROP_OVERLAY;
        client.options.setKey(binding, key);
        KeyMapping.resetMapping();
        client.options.save();
        awaitingOverlayKey = false;
    }

    private static ItemStack iconFor(String species) {
        String itemId = dev.illedrabomb.cropgenetics.content.SeedSpeciesCatalog.vanillaProduceForSpecies(species);
        if (itemId == null) itemId = CropSpeciesNames.preferredProduceItem(species);
        if (itemId != null) {
            var item = BuiltInRegistries.ITEM.getOptional(ResourceLocation.parse(itemId));
            if (item.isPresent() && item.get() != net.minecraft.world.item.Items.AIR) return new ItemStack(item.get());
        }
        var fallback = CropItems.GENETIC_SEED.get().getDefaultInstance();
        fallback.set(CropComponents.GENOME.get(), Genome.basic(species));
        return fallback;
    }

    @Override public boolean isPauseScreen() { return false; }
}
