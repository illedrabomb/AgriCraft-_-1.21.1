package dev.illedrabomb.agrigenesis.client;

import dev.illedrabomb.agrigenesis.content.CropSpeciesNames;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.HolderLookup;
import net.minecraft.network.chat.Component;
import java.util.function.UnaryOperator;
import java.util.*;
import vazkii.patchouli.api.*;

/** Discovered outcomes only; unknown parents never receive names or icons. */
public final class PatchouliCrossingComponent implements ICustomComponent {
    private transient int x,y,offset;
    private transient Map<ResearchCrossingGroups.Parents, CardState> states = new HashMap<>();
    private static final class CardState { int child, variant, condition; }
    private transient List<ResearchCrossingGroups.Group> visible = List.of();
    private transient String previousSpecies;
    @Override public void onVariablesAvailable(UnaryOperator<IVariable> lookup, HolderLookup.Provider registries) {}
    @Override public void build(int componentX,int componentY,int pageNum) { x=componentX;y=componentY;offset=0;states=new HashMap<>();visible=List.of(); }
    private void message(GuiGraphics g, String key, int yy) {
        var font = Minecraft.getInstance().font;
        var lines=font.split(Component.translatable(key),110);
        for(int i=0;i<Math.min(3,lines.size());i++)
            g.drawString(font,lines.get(i),x,yy+i*10,0x403020,false);
    }
    @Override public void render(GuiGraphics g,IComponentRenderContext context,float pticks,int mouseX,int mouseY) {
        var snapshot=PatchouliResearchBridge.current();
        visible=List.of();
        if(snapshot.isEmpty()) { states.clear(); message(g,"screen.agrigenesis.patchouli.no_context",y); return; }
        var known=Set.copyOf(snapshot.get().discoveries());
        var selected=PatchouliResearchBridge.selectedSpecies();
        if(selected.isEmpty()) { message(g,"screen.agrigenesis.patchouli.no_discoveries",y); return; }
        String id=selected.get();
        if(!Objects.equals(previousSpecies,id)){offset=0;states.clear();previousSpecies=id;}
        var groups=ResearchCrossingGroups.forSpecies(id,snapshot.get().mutations(),known);
        offset=Math.max(0,Math.min(offset,Math.max(0,groups.size()-2)));
        visible=groups.subList(offset,Math.min(offset+2,groups.size()));
        var font=Minecraft.getInstance().font;
        if(groups.isEmpty()) message(g,"screen.agrigenesis.patchouli.no_crossings",y);
        for(int i=0;i<2 && i+offset<groups.size();i++){
            var group=groups.get(i+offset);int yy=y+i*54;
            var state=states.computeIfAbsent(group.parents(),k->new CardState());
            drawSpecies(g,context,mouseX,mouseY,group.parents().a(),known,x,yy);
            g.drawString(font,"+",x+20,yy+4,0x403020,false);
            drawSpecies(g,context,mouseX,mouseY,group.parents().b(),known,x+30,yy);
            g.drawString(font,">",x+50,yy+4,0x403020,false);
            int chosen=Math.floorMod(state.child,group.children().size());
            int start=(chosen/3)*3;
            for(int j=0;j<3 && start+j<group.children().size();j++)
                {
                    if(start+j==chosen) g.fill(x+62+j*16,yy,x+78+j*16,yy+16,0x557A6030);
                    drawSpecies(g,context,mouseX,mouseY,group.children().get(start+j),known,x+62+j*16,yy);
                }
            g.drawString(font,font.plainSubstrByWidth(CropSpeciesNames.label(group.children().get(chosen)).getString(),78),x,yy+19,0x403020,false);
            g.drawString(font,"> "+(chosen+1)+"/"+group.children().size(),x+80,yy+19,0x403020,false);
            if(known.contains(group.parents().a()) && known.contains(group.parents().b())){
                var child=group.children().get(chosen);
                var variants=ClientPlantConditions.current().map(c -> c.mutations().stream()
                    .filter(m -> m.childPlantId().equals(child) &&
                        ResearchCrossingGroups.Parents.of(m.parentA(),m.parentB()).equals(group.parents())).toList()).orElse(List.of());
                if(!variants.isEmpty()){
                    var variant=variants.get(Math.floorMod(state.variant,variants.size()));
                    var lines=new ArrayList<Component>();
                    lines.add(Component.translatable("jei.agrigenesis.breeding.chance",
                            String.format(java.util.Locale.ROOT, "%.1f", variant.chance() * 100)));
                    lines.addAll(dev.illedrabomb.agrigenesis.compat.jei.PlantConditionsText.extraLines(variant));
                    var wrapped=lines.stream().flatMap(line->font.split(line,110).stream()).toList();
                    if(!wrapped.isEmpty()) g.drawString(font,wrapped.get(Math.floorMod(state.condition,wrapped.size())),x,yy+32,0x403020,false);
                    if(context.isAreaHovered(mouseX,mouseY,x,yy+32,110,10))
                        context.setHoverTooltipComponents(lines);
                    g.drawString(font,"V "+(Math.floorMod(state.variant,variants.size())+1)+"/"+variants.size(),x,yy+42,0x403020,false);
                } else {
                    g.drawString(font,font.plainSubstrByWidth(Component.translatable("screen.agrigenesis.patchouli.no_rules").getString(),110),x,yy+32,0x403020,false);
                }
            } else {
                g.drawString(font,font.plainSubstrByWidth(Component.translatable("screen.agrigenesis.patchouli.locked_rules").getString(),110),x,yy+32,0x403020,false);
            }
        }
        g.drawString(font,"- / +",x,y+114,0x403020,false);
        var rules = ClientPlantConditions.current().orElse(null);
        String count = rules == null ? "?" : Integer.toString(JournalRecipeView.forParent(id, snapshot.get().discoveries(), rules).size());
        g.drawString(font, font.plainSubstrByWidth(Component.translatable("screen.agrigenesis.research.children_count", count).getString(), 68), x+42, y+114, 0x403020, false);
    }
    private static void drawSpecies(GuiGraphics g,IComponentRenderContext context,int mouseX,int mouseY,String id,Set<String> known,int x,int y){
        if(context.isAreaHovered(mouseX,mouseY,x,y,16,16)) context.setHoverTooltipComponents(List.of(known.contains(id)?CropSpeciesNames.label(id):Component.literal("?")));
        if(known.contains(id)) g.renderItem(ResearchBookIcons.produce(id),x,y);
        else g.drawString(Minecraft.getInstance().font,"?",x+4,y+4,0x403020,false);
    }
    @Override public boolean mouseClicked(IComponentRenderContext context,double mx,double my,int button){
        if(button!=0 || mx<x || mx>=x+110) return false;
        if(my>=y && my<y+108){
            int card=(int)(my-y)/54, local=(int)(my-y)%54;
            if(card>=visible.size()) return false;
            var group=visible.get(card);
            var state=states.computeIfAbsent(group.parents(),k->new CardState());
            if(local<16 && mx>=x+62){
                int chosen=Math.floorMod(state.child,group.children().size());
                int target=(chosen/3)*3+(int)(mx-x-62)/16;
                if(target>=group.children().size()) return false;
                state.child=target;state.variant=0;state.condition=0;
            } else if(local>=19 && local<30 && mx>=x+80){
                state.child=Math.floorMod(state.child+1,group.children().size());state.variant=0;state.condition=0;
            } else if(local>=32 && local<42) state.condition++;
            else if(local>=42 && local<52){state.variant++;state.condition=0;}
            else return false;
            return true;
        }
        if(mx>=x+40 || my<y+114 || my>=y+124) return false;
        offset=Math.max(0,offset+(mx<x+15?-1:1));return true;
    }
}
