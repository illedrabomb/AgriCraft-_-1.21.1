package dev.illedrabomb.agrigenesis.client;

import dev.illedrabomb.agrigenesis.content.CropSpeciesNames;
import dev.illedrabomb.agrigenesis.content.ResearchBookData;
import dev.illedrabomb.agrigenesis.data.PlantConditionsView;
import dev.illedrabomb.agrigenesis.compat.jei.PlantConditionsText;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.item.ItemStack;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public final class VanillaResearchBookScreen extends Screen {
    private final List<String> discoveries;
    private final Set<String> unlocked;
    private final List<ResearchBookData.MutationHint> mutations;
    private Runnable embeddedClose;
    private int page, leftScroll, rightScroll, leftMax, rightMax;
    private int left, top, half, bottom;
    private int draggingBar;
    private Component hoverText;
    private List<Component> hoverDetails;
    private final Set<String> expanded = new java.util.HashSet<>();
    private final List<DetailHit> detailHits = new ArrayList<>();
    private record DetailHit(String key, int x, int y, int w, int h) {}
    private static final int PAPER = 0xffead9ad, INK = 0xff403020;

    private VanillaResearchBookScreen(ItemStack book) {
        super(book.getHoverName());
        var snapshot = dev.illedrabomb.agrigenesis.content.ResearchBookSnapshot.from(book);
        discoveries = snapshot.discoveries();
        unlocked = Set.copyOf(discoveries);
        mutations = snapshot.mutations();
    }
    public static void open(ItemStack book) {
        Minecraft.getInstance().setScreen(new VanillaResearchBookScreen(book.copy()));
    }
    public static VanillaResearchBookScreen embedded(ItemStack book, Runnable close) {
        var screen = new VanillaResearchBookScreen(book.copy());
        screen.embeddedClose = java.util.Objects.requireNonNull(close);
        return screen;
    }
    @Override public void onClose() { if (embeddedClose != null) embeddedClose.run(); else super.onClose(); }
    private int pages() { return Math.max(1, discoveries.size()); }
    private void changePage(int delta) {
        page = Math.max(0, Math.min(pages() - 1, page + delta));
        leftScroll = rightScroll = draggingBar = 0;
        expanded.clear();
        detailHits.clear();
    }
    @Override protected void init() {
        if (embeddedClose != null) addRenderableWidget(Button.builder(Component.translatable("screen.agrigenesis.journal.return_analyzer"), b -> onClose()).bounds(width / 2 - 54, height - 23, 108, 20).build());
        half = Math.min(190, (width - 16) / 2);
        left = width / 2 - half;
        top = Math.max(4, (height - 330) / 2);
        bottom = Math.min(height - 30, top + 300);
        addRenderableWidget(Button.builder(Component.literal("<"), b -> changePage(-1))
                .bounds(left + 8, bottom + 3, 24, 20).build());
        addRenderableWidget(Button.builder(Component.literal(">"), b -> changePage(1))
                .bounds(left + half * 2 - 32, bottom + 3, 24, 20).build());
    }
    private void drawBook(GuiGraphics g, int mid, int end) {
        g.fill(left-2, top+3, end+2, bottom+4, 0x66000000);
        g.fill(left, top, end, bottom, 0xff654b32);
        g.fill(left+2,top+3,end-2,bottom-2,0xff99754d);
        for (int i=0;i<3;i++) {
            g.fill(left+4+i,top+5+i,mid-2,bottom-3-i,0xffc7aa76);
            g.fill(mid+2,top+5+i,end-4-i,bottom-3-i,0xffc7aa76);
        }
        g.fill(left+7,top+4,mid-2,bottom-6,PAPER);
        g.fill(mid+2,top+4,end-7,bottom-6,PAPER);
        g.fillGradient(mid-8,top+4,mid-2,bottom-6,0xffd5bd90,0xffbda174);
        g.fillGradient(mid+2,top+4,mid+8,bottom-6,0xffcbb184,0xffdac49b);
        g.fill(mid-2,top+3,mid+2,bottom-3,0xff8e704d);
        g.fill(left+12,top+19,mid-12,top+20,0xffb89b6d);
        g.fill(mid+12,top+19,end-12,top+20,0xffb89b6d);
    }
    private void centeredFit(GuiGraphics g, Component text, int center, int y, int available) {
        g.drawCenteredString(font, font.plainSubstrByWidth(text.getString(), Math.max(1,available)), center,y,INK);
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
    private List<Component> conditions(PlantConditionsView view, String species) {
        if (view != null && unlocked.contains(species)) {
            for (var entry : view.plants())
                if (entry.plantId().equals(species)) {
                    var lines = PlantConditionsText.lines(entry);
                    return lines.subList(1, lines.size());
                }
        }
        return List.of(Component.translatable("screen.agrigenesis.research.conditions_unavailable"));
    }
    private List<FormattedCharSequence> wrap(List<Component> lines, int w) {
        List<FormattedCharSequence> result = new ArrayList<>();
        for (var line : lines) result.addAll(font.split(line, Math.max(1, w)));
        return result;
    }
    private void textLines(GuiGraphics g, List<FormattedCharSequence> lines, int x, int y) {
        for (var line : lines) {
            g.drawString(font, line, x, y, INK, false);
            y += 11;
        }
    }
    private void scrollbar(GuiGraphics g, int x, int y, int end, int offset, int max) {
        if (max <= 0) return;
        int h = Math.max(1, end - y);
        int thumb = Math.min(h, Math.max(8, h * h / (h + max)));
        int pos = y + (h - thumb) * offset / max;
        g.fill(x, y, x + 3, end, 0xffc7af81);
        g.fill(x, pos, x + 3, pos + thumb, 0xff8d7046);
    }
    private void dragBar(double y) {
        int max = draggingBar == 1 ? leftMax : rightMax;
        int h = Math.max(1, bottom - 6 - (top + 22));
        int thumb = Math.min(h, Math.max(8, h * h / (h + max)));
        int travel = Math.max(1, h - thumb);
        int value = (int)Math.round((y - top - 22 - thumb / 2.0) * max / travel);
        value = Math.max(0, Math.min(max, value));
        if (draggingBar == 1) leftScroll = value;
        else rightScroll = value;
    }
    @Override public boolean mouseClicked(double x, double y, int button) {
        if (button == 0 && y >= top + 22 && y < bottom - 6) {
            int mid = left + half, end = mid + half;
            if (leftMax > 0 && x >= mid - 10 && x < mid - 2) draggingBar = 1;
            else if (rightMax > 0 && x >= end - 10 && x < end - 2) draggingBar = 2;
            if (draggingBar != 0) { dragBar(y); return true; }
        }
        if (button == 0 && y >= top + 22 && y < bottom - 6) {
            for (var hit : detailHits) {
                if (x >= hit.x() && x < hit.x() + hit.w() && y >= hit.y() && y < hit.y() + hit.h()) {
                    if (!expanded.add(hit.key())) expanded.remove(hit.key());
                    return true;
                }
            }
        }
        return super.mouseClicked(x, y, button);
    }
    @Override public boolean mouseDragged(double x, double y, int button, double dx, double dy) {
        if (button == 0 && draggingBar != 0) { dragBar(y); return true; }
        return super.mouseDragged(x, y, button, dx, dy);
    }
    @Override public boolean mouseReleased(double x, double y, int button) {
        if (button == 0 && draggingBar != 0) { draggingBar = 0; return true; }
        return super.mouseReleased(x, y, button);
    }
    private void hover(int mx, int my, int x, int y, int w, int h, Component text) {
        if (my >= top + 22 && my < bottom - 6 && mx >= x && mx < x + w && my >= y && my < y + h)
            { hoverText = text; hoverDetails = null; }
    }
    private void hoverInfo(int mx, int my, int x, int y, int w, int h, List<Component> lines) {
        if (my >= top + 22 && my < bottom - 6 && mx >= x && mx < x + w && my >= y && my < y + h) {
            hoverDetails = List.copyOf(lines);
            hoverText = null;
        }
    }
    private Component speciesTooltip(String species) {
        return unlocked.contains(species) ? CropSpeciesNames.label(species) : Component.literal("?");
    }
    @Override public boolean mouseScrolled(double x, double y, double dx, double dy) {
        if (x >= left && x < left + 2 * half && y >= top && y < bottom) {
            int delta = (int)Math.round(-dy * 24);
            if (x < left + half) leftScroll = Math.max(0, Math.min(leftMax, leftScroll + delta));
            else rightScroll = Math.max(0, Math.min(rightMax, rightScroll + delta));
            return true;
        }
        return super.mouseScrolled(x, y, dx, dy);
    }
    private List<Component> compactConditions(PlantConditionsView view, String child) {
        if (view == null) return conditions(null, child);
        var entry = view.plants().stream().filter(p -> p.plantId().equals(child)).findFirst().orElse(null);
        if (entry == null) return conditions(null, child);
        var rules = entry.requirements();
        var full = PlantConditionsText.lines(entry);
        List<Component> lines = new ArrayList<>();
        lines.add(full.get(1));
        lines.add(full.get(2));
        rules.soilChemistry().humidity().ifPresentOrElse(h -> lines.add(Component.translatable(
                "jei.agrigenesis.conditions.humidity", h.category(), h.comparison().name(), h.toleranceFactor())),
                () -> lines.add(Component.translatable("screen.agrigenesis.research.humidity_unspecified")));
        if (entry.siteRule() == PlantConditionsView.SiteRule.SUGAR_CANE_ADJACENT_WATER)
            lines.add(Component.translatable("jei.agrigenesis.conditions.sugar_cane"));
        return lines;
    }
    private String detailKey(ResearchCrossingGroups.Group group, String child) {
        return group.parents().a() + "|" + group.parents().b() + "|" + child;
    }
    @Override public void renderBackground(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        hoverText = null;
        hoverDetails = null;
        detailHits.clear();
        super.renderBackground(g, mouseX, mouseY, partialTick);
        int mid = left + half, end = mid + half, start = top + 22;
        drawBook(g, mid, end);
        if (discoveries.isEmpty()) centeredFit(g, Component.translatable("screen.agrigenesis.research.crossing"), mid + half / 2, top + 8, half-24);
        if (!discoveries.isEmpty()) {
            String species = discoveries.get(page);
            var view = ClientPlantConditions.current().orElse(null);
            String count = view == null ? "?" : Integer.toString(JournalRecipeView.forParent(species, discoveries, view).size());
            centeredFit(g, Component.translatable("screen.agrigenesis.research.children_count", count),
                    mid + half / 2, top + 8, half - 24);
            g.drawCenteredString(font, font.plainSubstrByWidth(CropSpeciesNames.label(species).getString(), half - 16), left + half / 2, top + 8, INK);
            var info = new ArrayList<>(conditions(view, species));
            if (view != null) view.plants().stream().filter(p -> p.plantId().equals(species)).findFirst()
                    .ifPresent(p -> info.add(Component.translatable("screen.agrigenesis.research.stages", p.stages().size())));
            var plantLines = wrap(info, half - 22);
            var entry = view == null ? null : view.plants().stream()
                    .filter(p -> p.plantId().equals(species)).findFirst().orElse(null);
            var products = entry == null ? List.<dev.illedrabomb.agrigenesis.data.PlantDefinition.HarvestProduct>of() : entry.harvestProducts();
            int stageCount = entry == null ? 0 : entry.stages().size();
            int columns = Math.max(1, (half - 22) / 25);
            int stageRows = (stageCount + columns - 1) / columns;
            int stageHeight = stageRows * 31;
            int leftHeight = 106 + stageHeight + plantLines.size() * 11 + products.size() * 36;
            leftMax = Math.max(0, leftHeight - (bottom - 6 - start));
            leftScroll = Math.min(leftScroll, leftMax);
            g.enableScissor(left + 5, start, mid - 6, bottom - 6);
            int ly = start - leftScroll;
            int total = Math.max(1, stageCount);
            ResearchPlantPictures.draw(g, species, total - 1, total, left + half / 2 - 24, ly + 4, 48);
            hover(mouseX, mouseY, left + half / 2 - 24, ly + 4, 48, 48, speciesTooltip(species));
            for (int i = 0; i < stageCount; i++) {
                int sx = left + 9 + (i % columns) * 25;
                int sy = ly + 55 + (i / columns) * 31;
                ResearchPlantPictures.draw(g, species, i, total, sx, sy, 20);
                g.drawCenteredString(font, Integer.toString(i + 1), sx + 10, sy + 21, INK);
                hoverInfo(mouseX, mouseY, sx, sy, 20, 30, List.of(
                        speciesTooltip(species),
                        Component.translatable("screen.agrigenesis.research.stage_detail", i + 1, stageCount)));
            }
            textLines(g, plantLines, left + 9, ly + 57 + stageHeight);
            int harvestY = ly + 60 + stageHeight + plantLines.size() * 11;
            g.drawString(font, Component.translatable("screen.agrigenesis.research.harvest"), left + 9, harvestY, INK, false);
            if (entry == null) {
                g.drawString(font, Component.translatable("screen.agrigenesis.research.conditions_unavailable"), left + 9, harvestY + 13, INK, false);
            } else {
                int py = harvestY + 13;
                for (var product : products) {
                    var key = net.minecraft.resources.ResourceLocation.tryParse(product.itemId());
                    var item = key == null ? net.minecraft.world.item.Items.AIR :
                            net.minecraft.core.registries.BuiltInRegistries.ITEM.getOptional(key).orElse(net.minecraft.world.item.Items.AIR);
                    var stack = new ItemStack(item);
                    if (!stack.isEmpty()) g.renderItem(stack, left + 9, py);
                    String name = stack.isEmpty() ? product.itemId() : stack.getHoverName().getString();
                    g.drawString(font, font.plainSubstrByWidth(name, half - 40), left + 29, py, INK, false);
                    g.drawString(font, product.minimum() + "–" + product.maximum() + " | " +
                            String.format(java.util.Locale.ROOT, "%.1f%%", product.chance() * 100),
                            left + 29, py + 11, INK, false);
                    hoverInfo(mouseX, mouseY, left + 9, py, half - 22, 23, List.of(
                            Component.literal(name),
                            Component.translatable("screen.agrigenesis.research.base_amount", product.minimum(), product.maximum()),
                            Component.translatable("screen.agrigenesis.research.base_chance",
                                    String.format(java.util.Locale.ROOT, "%.1f%%", product.chance() * 100)),
                            Component.translatable("screen.agrigenesis.research.base_note")));
                    py += 36;
                }
            }
            g.disableScissor();
            scrollbar(g, mid - 7, start, bottom - 6, leftScroll, leftMax);

            var recipes = ResearchCrossingGroups.forSpecies(species, mutations, unlocked);
            List<List<List<FormattedCharSequence>>> details = new ArrayList<>();
            int recipeHeight = 0;
            for (var group : recipes) {
                List<List<FormattedCharSequence>> outcomes = new ArrayList<>();
                int cardHeight = 28;
                for (String child : group.children()) {
                    List<Component> lines = new ArrayList<>(compactConditions(view, child));
                    String key = detailKey(group, child);
                    boolean showAll = expanded.contains(key);
                    if (showAll) {
                        lines.clear();
                        lines.addAll(conditions(view, child));
                    }
                    if (view != null && unlocked.contains(group.parents().a()) && unlocked.contains(group.parents().b())) {
                        var variants = view.mutations().stream()
                                .filter(m -> m.childPlantId().equals(child) && m.matchesParents(group.parents().a(), group.parents().b()))
                                .toList();
                        if (!variants.isEmpty()) {
                            lines.add(Component.translatable("screen.agrigenesis.research.breeding_variants", variants.size()));
                            int number = 0;
                            for (var variant : variants) {
                                number++;
                                if (showAll) {
                                    lines.add(Component.translatable("screen.agrigenesis.research.variant", number));
                                    lines.add(Component.translatable("jei.agrigenesis.breeding.chance",
                                            String.format(java.util.Locale.ROOT, "%.1f", variant.chance() * 100)));
                                    lines.addAll(PlantConditionsText.extraLines(variant));
                                } else {
                                    var humidity = variant.soilChemistry().humidity();
                                    var fluid = variant.environment().fluidId();
                                    if (humidity.isPresent() || fluid.isPresent()) {
                                        lines.add(Component.translatable("screen.agrigenesis.research.variant", number));
                                        humidity.ifPresent(h -> lines.add(Component.translatable(
                                                "jei.agrigenesis.conditions.humidity", h.category(), h.comparison().name(), h.toleranceFactor())));
                                        fluid.ifPresent(id -> lines.add(Component.translatable("jei.agrigenesis.conditions.fluid", id)));
                                    }
                                }
                            }
                        } else {
                            lines.add(Component.translatable("screen.agrigenesis.research.breeding_unavailable"));
                        }
                    } else {
                        lines.add(Component.translatable("screen.agrigenesis.research.breeding_unavailable"));
                    }
                    lines.add(Component.translatable(expanded.contains(key)
                            ? "screen.agrigenesis.research.less" : "screen.agrigenesis.research.more"));
                    var wrapped = wrap(lines, half - 28);
                    outcomes.add(wrapped);
                    cardHeight += 24 + wrapped.size() * 11;
                }
                details.add(outcomes);
                recipeHeight += cardHeight + 4;
            }
            rightMax = Math.max(0, recipeHeight - (bottom - 6 - start));
            rightScroll = Math.min(rightScroll, rightMax);
            g.enableScissor(mid + 5, start, end - 7, bottom - 6);
            int ry = start - rightScroll;
            for (int i = 0; i < recipes.size(); i++) {
                var group = recipes.get(i);
                var outcomes = details.get(i);
                int h = 28;
                for (var lines : outcomes) h += 24 + lines.size() * 11;
                if (ry + h > start && ry < bottom - 6) {
                    g.fill(mid + 7, ry, end - 9, ry + h, 0xffe0c99d);
                    picture(g, group.parents().a(), mid + half / 4, ry + 4, 1);
                    picture(g, group.parents().b(), mid + half * 3 / 4, ry + 4, 1);
                    g.drawCenteredString(font, "+", mid + half / 2, ry + 8, INK);
                    hover(mouseX, mouseY, mid + half / 4 - 8, ry + 4, 16, 16, speciesTooltip(group.parents().a()));
                    hover(mouseX, mouseY, mid + half * 3 / 4 - 8, ry + 4, 16, 16, speciesTooltip(group.parents().b()));
                    int cy = ry + 25;
                    for (int k = 0; k < group.children().size(); k++) {
                        String child = group.children().get(k);
                        g.fill(mid + 10, cy, end - 12, cy + 1, 0xffbda578);
                        picture(g, child, mid + 20, cy + 3, 1);
                        g.drawString(font, font.plainSubstrByWidth(CropSpeciesNames.label(child).getString(), half - 44), mid + 32, cy + 7, INK, false);
                        hover(mouseX, mouseY, mid + 12, cy + 3, half - 24, 17, speciesTooltip(child));
                        textLines(g, outcomes.get(k), mid + 12, cy + 22);
                        int toggleY = cy + 22 + (outcomes.get(k).size() - 1) * 11;
                        detailHits.add(new DetailHit(detailKey(group, child), mid + 12, toggleY, half - 24, 11));
                        cy += 24 + outcomes.get(k).size() * 11;
                    }
                }
                ry += h + 4;
            }
            if (recipes.isEmpty()) g.drawCenteredString(font, Component.translatable("screen.agrigenesis.research.no_crossing"), mid + half / 2, start + 10, INK);
            g.disableScissor();
            scrollbar(g, end - 7, start, bottom - 6, rightScroll, rightMax);
        } else {
            var empty = Component.translatable("screen.agrigenesis.research.empty");
            textLines(g, wrap(List.of(empty), half-28), left+14, start+12);
            textLines(g, wrap(List.of(Component.translatable("screen.agrigenesis.research.empty_help")), half-28), mid+14, start+12);
        }
        g.drawCenteredString(font, (page + 1) + "/" + pages(), mid, bottom + 9, 0xffffffff);
    }
    @Override public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        super.render(g, mouseX, mouseY, partialTick);
        if (hoverDetails != null) g.renderComponentTooltip(font, hoverDetails, mouseX, mouseY);
        else if (hoverText != null) g.renderTooltip(font, hoverText, mouseX, mouseY);
    }
    @Override public boolean isPauseScreen() { return false; }
}
