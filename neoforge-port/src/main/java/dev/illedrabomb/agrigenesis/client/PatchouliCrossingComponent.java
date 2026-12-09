package dev.illedrabomb.agrigenesis.client;

import dev.illedrabomb.agrigenesis.content.CropSpeciesNames;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.HolderLookup;
import java.util.function.UnaryOperator;
import java.util.*;
import vazkii.patchouli.api.*;

/** Discovered outcomes only; unknown parents never receive names or icons. */
public final class PatchouliCrossingComponent implements ICustomComponent {
    private transient int x,y,offset,childPage,variantPage,conditionPage;
    private transient String previousSpecies;
    @Override public void onVariablesAvailable(UnaryOperator<IVariable> lookup, HolderLookup.Provider registries) {}
    @Override public void build(int componentX,int componentY,int pageNum) { x=componentX;y=componentY;offset=0; }
    @Override public void render(GuiGraphics g,IComponentRenderContext context,float pticks,int mouseX,int mouseY) {
        var snapshot=PatchouliResearchBridge.current();
        if(snapshot.isEmpty()) return;
        var known=Set.copyOf(snapshot.get().discoveries());
        var selected=PatchouliResearchBridge.selectedSpecies();
        if(selected.isEmpty()) return;
        String id=selected.get();
        if(!Objects.equals(previousSpecies,id)){offset=0;childPage=0;variantPage=0;conditionPage=0;previousSpecies=id;}
        var groups=ResearchCrossingGroups.forSpecies(id,snapshot.get().mutations(),known);
        offset=Math.max(0,Math.min(offset,Math.max(0,groups.size()-2)));
        var font=Minecraft.getInstance().font;
        for(int i=0;i<2 && i+offset<groups.size();i++){
            var group=groups.get(i+offset);int yy=y+i*54;
            drawSpecies(g,group.parents().a(),known,x,yy);
            g.drawString(font,"+",x+20,yy+4,0x403020,false);
            drawSpecies(g,group.parents().b(),known,x+30,yy);
            g.drawString(font,">",x+50,yy+4,0x403020,false);
            int start=Math.floorMod(childPage*3,group.children().size());
            for(int j=0;j<3 && start+j<group.children().size();j++)
                drawSpecies(g,group.children().get(start+j),known,x+62+j*16,yy);
            g.drawString(font,(start+1)+"-"+Math.min(start+3,group.children().size())+"/"+group.children().size(),x,yy+19,0x403020,false);
            if(known.contains(group.parents().a()) && known.contains(group.parents().b())){
                var child=group.children().get(start);
                var variants=ClientPlantConditions.current().map(c -> c.mutations().stream()
                    .filter(m -> m.childPlantId().equals(child) &&
                        ResearchCrossingGroups.Parents.of(m.parentA(),m.parentB()).equals(group.parents())).toList()).orElse(List.of());
                if(!variants.isEmpty()){
                    var variant=variants.get(Math.floorMod(variantPage,variants.size()));
                    var lines=dev.illedrabomb.agrigenesis.compat.jei.PlantConditionsText.extraLines(variant);
                    var wrapped=lines.stream().flatMap(line->font.split(line,110).stream()).toList();
                    if(!wrapped.isEmpty()) g.drawString(font,wrapped.get(Math.floorMod(conditionPage,wrapped.size())),x,yy+32,0x403020,false);
                    g.drawString(font,"V "+(Math.floorMod(variantPage,variants.size())+1)+"/"+variants.size(),x,yy+42,0x403020,false);
                }
            }
        }
        g.drawString(font,"- / +",x,y+114,0x403020,false);
    }
    private static void drawSpecies(GuiGraphics g,String id,Set<String> known,int x,int y){
        if(known.contains(id)) g.renderItem(ResearchBookIcons.produce(id),x,y);
        else g.drawString(Minecraft.getInstance().font,"?",x+4,y+4,0x403020,false);
    }
    @Override public boolean mouseClicked(IComponentRenderContext context,double mx,double my,int button){
        if(button!=0 || mx<x || mx>=x+110) return false;
        if(my>=y && my<y+108){
            int local=(int)(my-y)%54;
            if(local<30){childPage++;variantPage=0;conditionPage=0;}
            else if(local<42) conditionPage++;
            else {variantPage++;conditionPage=0;}
            return true;
        }
        if(mx>=x+40 || my<y+114 || my>=y+124) return false;
        offset=Math.max(0,offset+(mx<x+15?-1:1));return true;
    }
}
