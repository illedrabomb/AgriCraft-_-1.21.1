package dev.illedrabomb.agrigenesis.client;

import dev.illedrabomb.agrigenesis.compat.jei.PlantConditionsText;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.HolderLookup;
import net.minecraft.network.chat.Component;
import java.util.function.UnaryOperator;
import java.util.List;
import vazkii.patchouli.api.*;

/** Prototype native component: only discovered species are selectable. */
public final class PatchouliPlantComponent implements ICustomComponent {
    private transient int x, y, selected, offset, stageOffset, harvestOffset;
    @Override public void onVariablesAvailable(UnaryOperator<IVariable> lookup, HolderLookup.Provider registries) {}
    @Override public void build(int componentX, int componentY, int pageNum) {
        x = componentX; y = componentY; selected = 0; offset = 0; stageOffset = 0; harvestOffset = 0;
    }
    private List<String> species() {
        return PatchouliResearchBridge.current().map(s -> s.discoveries()).orElse(List.of());
    }
    @Override public void render(GuiGraphics g, IComponentRenderContext context, float pticks, int mouseX, int mouseY) {
        var font = Minecraft.getInstance().font;
        var ids = species();
        if (ids.isEmpty()) {
            var message = Component.translatable(PatchouliResearchBridge.current().isEmpty()
                    ? "screen.agrigenesis.patchouli.no_context" : "screen.agrigenesis.patchouli.no_discoveries");
            var wrapped = font.split(message, 110);
            for (int i=0; i<wrapped.size(); i++)
                g.drawString(font, wrapped.get(i), x, y+i*10, 0x403020, false);
            return;
        }
        selected = Math.floorMod(PatchouliResearchBridge.selection(), ids.size());
        String id = ids.get(selected);
        var plant = ClientPlantConditions.current().flatMap(c -> c.plants().stream()
                .filter(p -> p.plantId().equals(id)).findFirst());
        g.drawString(font, "< " + (selected + 1) + "/" + ids.size() + " >", x, y, 0x403020, false);
        g.drawString(font, font.plainSubstrByWidth(dev.illedrabomb.agrigenesis.content.CropSpeciesNames.label(id).getString(), 110), x, y+12, 0x403020, false);
        int stages = plant.map(p -> p.stages().size()).orElse(0);
        ResearchPlantPictures.draw(g, id, Math.max(0, stages-1), Math.max(1, stages), x, y+24, 32);
        stageOffset = Math.max(0, Math.min(stageOffset, Math.max(0, ((stages-1)/4)*4)));
        for (int i=0; i<4 && i+stageOffset<stages; i++) {
            ResearchPlantPictures.draw(g,id,i+stageOffset,stages,x+36+(i%2)*18,y+24+(i/2)*16,14);
        }
        if (stages>4) g.drawString(font, "+", x+94,y+36,0x403020,false);
        if (plant.isPresent() && !plant.get().harvestProducts().isEmpty()) {
            var products = plant.get().harvestProducts();
            harvestOffset = Math.floorMod(harvestOffset, products.size());
            var product = products.get(harvestOffset);
            net.minecraft.core.registries.BuiltInRegistries.ITEM.getOptional(net.minecraft.resources.ResourceLocation.parse(product.itemId()))
                    .ifPresent(item -> {
                        var stack = new net.minecraft.world.item.ItemStack(item);
                        g.renderItem(stack, x+76,y+24);
                        if (context.isAreaHovered(mouseX,mouseY,x+76,y+24,16,16))
                            context.setHoverTooltipComponents(List.of(stack.getHoverName(),
                                    Component.translatable("screen.agrigenesis.research.base_amount", product.minimum(), product.maximum()),
                                    Component.literal(String.format(java.util.Locale.ROOT,"%.1f%%",product.chance()*100))));
                    });
        }
        var lines = new java.util.ArrayList<Component>();
        plant.ifPresent(p -> {
            lines.addAll(PlantConditionsText.lines(p));
            for (var product : p.harvestProducts())
                lines.add(Component.literal(net.minecraft.core.registries.BuiltInRegistries.ITEM.getOptional(net.minecraft.resources.ResourceLocation.parse(product.itemId())).map(item -> item.getDescription().getString()).orElse(product.itemId())+" "+product.minimum()+"-"+product.maximum()+" ("+String.format(java.util.Locale.ROOT,"%.1f%%",product.chance()*100)+")"));
        });
        var wrapped = lines.stream().flatMap(line -> font.split(line,110).stream()).toList();
        offset = Math.max(0, Math.min(offset, Math.max(0, wrapped.size()-5)));
        for (int i=0; i<5 && i+offset<wrapped.size(); i++)
            g.drawString(font, wrapped.get(i+offset), x, y+60+i*10, 0x403020, false);
        g.drawString(font, "-", x+4, y+114, 0x403020, false);
        g.drawString(font, "+", x+24, y+114, 0x403020, false);
    }
    @Override public boolean mouseClicked(IComponentRenderContext context, double mx, double my, int button) {
        if (button != 0 || mx < x || mx >= x+110 || species().isEmpty()) return false;
        if (my >= y && my < y+10 && !species().isEmpty()) {
            PatchouliResearchBridge.select(mx<x+25?-1:1);
            selected = PatchouliResearchBridge.selection();
            offset=0; stageOffset=0; harvestOffset=0; return true;
        }
        if (my >= y+24 && my < y+40 && mx >= x+76 && mx < x+92) { harvestOffset++; return true; }
        if (my >= y+24 && my < y+56 && mx >= x+94) {
            stageOffset += 4;
            int count = ClientPlantConditions.current().flatMap(c -> c.plants().stream()
                    .filter(p -> !species().isEmpty() && p.plantId().equals(species().get(Math.floorMod(selected,species().size())))).findFirst())
                    .map(p -> p.stages().size()).orElse(0);
            if (stageOffset >= count) stageOffset=0;
            return true;
        }
        if (my >= y+114 && my < y+124 && mx < x+40) {
            offset=Math.max(0,offset+(mx<x+15?-1:1)); return true;
        }
        return false;
    }
}
