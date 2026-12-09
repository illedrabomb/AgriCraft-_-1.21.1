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
    private transient int x,y,offset;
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
        if(!Objects.equals(previousSpecies,id)){offset=0;previousSpecies=id;}
        var groups=ResearchCrossingGroups.forSpecies(id,snapshot.get().mutations(),known);
        var rows=new ArrayList<Map.Entry<ResearchCrossingGroups.Parents,String>>();
        for(var group:groups) for(String child:group.children()) rows.add(Map.entry(group.parents(),child));
        offset=Math.max(0,Math.min(offset,Math.max(0,rows.size()-3)));
        var font=Minecraft.getInstance().font;
        for(int i=0;i<3 && i+offset<rows.size();i++){
            var row=rows.get(i+offset);int yy=y+i*36;
            drawSpecies(g,row.getKey().a(),known,x,yy);
            g.drawString(font,"+",x+20,yy+4,0x403020,false);
            drawSpecies(g,row.getKey().b(),known,x+30,yy);
            g.drawString(font,">",x+50,yy+4,0x403020,false);
            drawSpecies(g,row.getValue(),known,x+62,yy);
            g.drawString(font,font.plainSubstrByWidth(CropSpeciesNames.label(row.getValue()).getString(),110),x,yy+18,0x403020,false);
        }
        g.drawString(font,"- / +",x,y+114,0x403020,false);
    }
    private static void drawSpecies(GuiGraphics g,String id,Set<String> known,int x,int y){
        if(known.contains(id)) g.renderItem(ResearchBookIcons.produce(id),x,y);
        else g.drawString(Minecraft.getInstance().font,"?",x+4,y+4,0x403020,false);
    }
    @Override public boolean mouseClicked(IComponentRenderContext context,double mx,double my,int button){
        if(button!=0 || mx<x || mx>=x+40 || my<y+114 || my>=y+124) return false;
        offset=Math.max(0,offset+(mx<x+15?-1:1));return true;
    }
}
