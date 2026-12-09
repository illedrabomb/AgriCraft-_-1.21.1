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
    private transient int x, y, selected, offset;
    @Override public void onVariablesAvailable(UnaryOperator<IVariable> lookup, HolderLookup.Provider registries) {}
    @Override public void build(int componentX, int componentY, int pageNum) {
        x = componentX; y = componentY; selected = 0; offset = 0;
    }
    private List<String> species() {
        return PatchouliResearchBridge.current().map(s -> s.discoveries()).orElse(List.of());
    }
    @Override public void render(GuiGraphics g, IComponentRenderContext context, float pticks, int mouseX, int mouseY) {
        var font = Minecraft.getInstance().font;
        var ids = species();
        if (ids.isEmpty()) return;
        selected = Math.floorMod(selected, ids.size());
        String id = ids.get(selected);
        var plant = ClientPlantConditions.current().flatMap(c -> c.plants().stream()
                .filter(p -> p.plantId().equals(id)).findFirst());
        g.drawString(font, "< " + (selected + 1) + "/" + ids.size() + " >", x, y, 0x403020, false);
        g.drawString(font, font.plainSubstrByWidth(id, 110), x, y+12, 0x403020, false);
        int stages = plant.map(p -> p.stages().size()).orElse(0);
        ResearchPlantPictures.draw(g, id, Math.max(0, stages-1), Math.max(1, stages), x, y+24, 32);
        var lines = new java.util.ArrayList<Component>();
        plant.ifPresent(p -> {
            lines.addAll(PlantConditionsText.lines(p));
            for (var product : p.harvestProducts())
                lines.add(Component.literal(product.itemId()+" "+product.min()+"-"+product.max()));
        });
        var wrapped = lines.stream().flatMap(line -> font.split(line,110).stream()).toList();
        offset = Math.max(0, Math.min(offset, Math.max(0, wrapped.size()-5)));
        for (int i=0; i<5 && i+offset<wrapped.size(); i++)
            g.drawString(font, wrapped.get(i+offset), x, y+60+i*10, 0x403020, false);
        g.drawString(font, "- / +", x, y+114, 0x403020, false);
    }
    @Override public boolean mouseClicked(IComponentRenderContext context, double mx, double my, int button) {
        if (button != 0 || mx < x || mx >= x+110) return false;
        if (my >= y && my < y+10 && !species().isEmpty()) {
            selected = Math.floorMod(selected+(mx<x+25?-1:1), species().size());
            offset=0; return true;
        }
        if (my >= y+114 && my < y+124) {
            offset=Math.max(0,offset+(mx<x+15?-1:1)); return true;
        }
        return false;
    }
}
