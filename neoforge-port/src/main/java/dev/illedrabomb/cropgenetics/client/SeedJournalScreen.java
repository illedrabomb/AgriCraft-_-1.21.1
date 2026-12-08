package dev.illedrabomb.cropgenetics.client;

import com.mojang.blaze3d.platform.InputConstants;
import dev.illedrabomb.cropgenetics.content.*;
import dev.illedrabomb.cropgenetics.data.PlantConditionsView;
import dev.illedrabomb.cropgenetics.genetics.Genome;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.lwjgl.glfw.GLFW;

/** Read-only tabbed book. Embedded mode keeps the original analyzer menu alive. */
public final class SeedJournalScreen extends Screen {
    private enum Section { GUIDE,PLANTS,RECIPES }
    private static final int GUIDE_PAGES=5;
    private final Runnable embeddedClose;
    private List<String> discovered;
    private PlantConditionsView rules;
    private List<JournalRecipeView.OffspringRecipe> recipes=List.of();
    private List<JournalRecipeView.OffspringRecipe> visibleRecipes=List.of();
    private Section section=Section.GUIDE;
    private JournalLayout layout;
    private String selectedSpecies,recipeParent;
    private int guidePage,listScroll,recipeScroll,detailScroll,guideScroll,guideMax;
    private boolean awaitingOverlayKey,draggingList;
    private Button back,overlayKeyButton;
    private EditBox recipeSearch;
    private String searchText="";
    private final GuiTooltipQueue tooltips=new GuiTooltipQueue();
    private final List<Button> tabs=new ArrayList<>();
    private final List<Button> chapters=new ArrayList<>();
    private SeedJournalScreen(ItemStack book,Runnable close) {
        super(Component.translatable("screen.cropgenetics.journal"));
        discovered=SeedJournalItem.discovered(book);embeddedClose=close;
    }
    public static void open(ItemStack book){Minecraft.getInstance().setScreen(new SeedJournalScreen(book.copy(),null));}
    public static SeedJournalScreen embedded(ItemStack book,Runnable close){return new SeedJournalScreen(book.copy(),java.util.Objects.requireNonNull(close));}
    public void updateJournal(ItemStack book){
        var current=SeedJournalItem.discovered(book);
        if(!current.equals(discovered)){
            discovered=current;if(selectedSpecies!=null&&!current.contains(selectedSpecies))selectedSpecies=null;
            if(recipeParent!=null&&!current.contains(recipeParent))recipeParent=null;
            refreshRecipes();
        }
    }
    private void refreshRecipes(){
        rules=ClientPlantConditions.current().orElse(null);
        recipes=recipeParent==null?JournalRecipeView.forOverview(discovered,rules):JournalRecipeView.forParent(recipeParent,discovered,rules);
        visibleRecipes=JournalRecipeView.matching(recipes,searchText,id->CropSpeciesNames.label(id).getString());
        clamp();updateButtons();
    }
    private void clamp(){
        if(layout==null)return;
        listScroll=Math.max(0,Math.min(listScroll,Math.max(0,discovered.size()-layout.listRows())));
        recipeScroll=Math.max(0,Math.min(recipeScroll,recipeMax()));
    }
    private int recipeMax(){return Math.max(0,(visibleRecipes.size()+layout.recipeColumns()-1)/layout.recipeColumns()-layout.recipeRows());}
    @Override public void tick(){if(rules!=ClientPlantConditions.current().orElse(null))refreshRecipes();}
    @Override protected void init(){
        super.init();layout=JournalLayout.fit(width,height);tabs.clear();chapters.clear();
        int tabW=(layout.width()-28)/3;
        for(Section value:Section.values()){
            var tab=addRenderableWidget(Button.builder(Component.translatable("screen.cropgenetics.journal.tab."+value.name().toLowerCase(java.util.Locale.ROOT)),
                    b->{section=value;if(value==Section.RECIPES){recipeParent=null;recipeScroll=0;refreshRecipes();}awaitingOverlayKey=false;updateButtons();})
                    .bounds(layout.firstX()+value.ordinal()*tabW,layout.top()+9,tabW-3,18).build());tabs.add(tab);
        }
        int bottom=layout.navigationY();
        for(int i=0;i<GUIDE_PAGES;i++){
            final int chapter=i;
            chapters.add(addRenderableWidget(Button.builder(Component.translatable("screen.cropgenetics.journal.chapter."+i),b->{
                guidePage=chapter;guideScroll=0;awaitingOverlayKey=false;updateButtons();
            }).bounds(layout.firstX()+i*layout.chapterWidth(),layout.chapterY(),layout.chapterWidth()-2,18)
                    .tooltip(net.minecraft.client.gui.components.Tooltip.create(Component.translatable("screen.cropgenetics.journal_"+guideSuffix(i))))
                    .build()));
        }
        back=addRenderableWidget(Button.builder(Component.translatable("screen.cropgenetics.journal_back"),b->{
            selectedSpecies=null;recipeParent=null;detailScroll=0;recipeScroll=0;refreshRecipes();
        }).bounds(layout.firstX(),bottom,Math.max(35,Math.min(100,layout.width()-150)),18).build());
        overlayKeyButton=addRenderableWidget(Button.builder(Component.empty(),b->{awaitingOverlayKey=true;updateButtons();})
                .bounds(layout.firstX(),layout.contentTop(),Math.min(250,layout.pageWidth()),18).build());
        recipeSearch=addRenderableWidget(new EditBox(font,layout.firstX(),layout.contentTop(),layout.width()-28,18,
                Component.translatable("screen.cropgenetics.journal.search")));
        recipeSearch.setHint(Component.translatable("screen.cropgenetics.journal.search"));
        recipeSearch.setMaxLength(80);
        recipeSearch.setValue(searchText);
        recipeSearch.setResponder(value->{searchText=value;
            visibleRecipes=JournalRecipeView.matching(recipes,value,id->CropSpeciesNames.label(id).getString());
            recipeScroll=0;updateButtons();
        });
        if(embeddedClose!=null)addRenderableWidget(Button.builder(Component.translatable("screen.cropgenetics.journal.return_analyzer"),b->onClose())
                .bounds(layout.left()+layout.width()-122,bottom,108,18).build());
        refreshRecipes();
    }
    private void updateButtons(){
        if(layout==null)return;
        for(int i=0;i<tabs.size();i++)tabs.get(i).active=i!=section.ordinal();
        for(int i=0;i<chapters.size();i++){
            chapters.get(i).visible=section==Section.GUIDE;
            chapters.get(i).active=i!=guidePage;
        }
        if(back!=null)back.visible=section!=Section.GUIDE&&(selectedSpecies!=null||recipeParent!=null);
        if(overlayKeyButton!=null){overlayKeyButton.visible=section==Section.GUIDE&&guidePage==3;
            overlayKeyButton.setMessage(awaitingOverlayKey?Component.translatable("screen.cropgenetics.overlay_key_waiting"):
                    Component.translatable("screen.cropgenetics.overlay_key_current",CropGeneticsClient.TOGGLE_CROP_OVERLAY.getTranslatedKeyMessage()));}
        if(recipeSearch!=null){recipeSearch.visible=section==Section.RECIPES;
            if(!recipeSearch.visible)recipeSearch.setFocused(false);
        }
    }
    @Override public void onClose(){if(embeddedClose!=null)embeddedClose.run();else super.onClose();}
    @Override public void render(GuiGraphics graphics,int mouseX,int mouseY,float partialTick){
        tooltips.clear();
        super.render(graphics,mouseX,mouseY,partialTick);
        // Body, item icons, scrollbars and widgets are complete before the overlay.
        tooltips.draw(graphics,font,mouseX,mouseY);
    }
    @Override public void renderBackground(GuiGraphics g,int mx,int my,float delta){
        super.renderBackground(g,mx,my,delta);
        int x=layout.left(),y=layout.top(),w=layout.width(),h=layout.height();
        g.fill(x,y,x+w,y+h,0xFF493322);g.fill(x+4,y+3,x+w-4,y+h-4,0xFFCAB486);g.fill(x+8,y+7,x+w-8,y+h-8,0xFFF0E3C4);
        if(layout.spread() && section!=Section.RECIPES){
            int middle=x+w/2,end=section==Section.GUIDE?layout.chapterY()-4:layout.navigationY()-6;
            g.fill(middle-2,y+33,middle+2,end,0xFFCAB486);g.fill(middle,y+33,middle+1,end,0xFF9B825F);
        }
        if(section==Section.GUIDE)guide(g);
        else if(section==Section.PLANTS)plants(g,mx,my);
        else recipes(g,mx,my);
    }
    private void heading(GuiGraphics g,Component text,int x,int y,int width){fitText(g,text,x,y,width,1F);}
    private void fitText(GuiGraphics g,Component text,int x,int y,int width,float maximum){
        float scale=Math.min(maximum,(float)width/Math.max(1,font.width(text)));
        g.pose().pushPose();g.pose().translate(x,y,0);g.pose().scale(scale,scale,1);
        g.drawString(font,text,0,0,0x49301C,false);g.pose().popPose();
    }
    private static String guideSuffix(int chapter){return switch(chapter){case 0->"intro";case 1->"genetics";case 2->"crossing";case 3->"overlay";default->"soil";};}
    private record GuideBlock(List<net.minecraft.util.FormattedCharSequence> lines,List<ItemStack> tools){
        int height(){return lines.isEmpty()?tools.size()*22:lines.size()*11+5;}
    }
    private void guide(GuiGraphics g){
        heading(g,Component.translatable("screen.cropgenetics.journal_"+guideSuffix(guidePage)),layout.firstX(),layout.top()+39,layout.pageWidth());
        int top=layout.contentTop()+(guidePage==3?24:0),h=layout.guideHeight(top);
        var blocks=new ArrayList<GuideBlock>();
        for(int i=guidePage==3?1:0;i<6;i++)blocks.add(new GuideBlock(font.split(Component.translatable(
                "screen.cropgenetics.guide_"+guidePage+"_"+i),layout.pageWidth()-6),List.of()));
        if(guidePage==0)blocks.add(new GuideBlock(List.of(),List.of(CropItems.CROP_STICKS.get().getDefaultInstance(),
                CropItems.SEED_ANALYZER.get().getDefaultInstance(),CropItems.SEED_JOURNAL.get().getDefaultInstance(),CropItems.SOIL_PROBE.get().getDefaultInstance())));
        var flow=GuideColumnFlow.fit(blocks.stream().map(GuideBlock::height).toList(),layout.spread()?2:1,h);
        guideMax=Math.max(0,flow.columnHeight()-h);guideScroll=Math.max(0,Math.min(guideScroll,guideMax));
        for(int column=0;column<(layout.spread()?2:1);column++){
            int x=column==0?layout.firstX():layout.secondX();
            GuiClip.enable(g,x,top,x+layout.pageWidth(),top+h);
            try {
                for(int i=0;i<blocks.size();i++){
                    var at=flow.placements().get(i);if(at.column()!=column)continue;
                    var block=blocks.get(i);int cy=top+at.y()-guideScroll;
                    for(var line:block.lines()){g.drawString(font,line,x,cy,0x49301C,false);cy+=11;}
                    for(var tool:block.tools()){
                        g.renderItem(tool,x,cy);fitText(g,tool.getHoverName(),x+22,cy+4,layout.pageWidth()-28,1F);cy+=22;
                    }
                }
            } finally { g.disableScissor(); }
        }
        scrollbar(g,layout.left()+layout.width()-17,top,h,guideScroll,guideMax);
    }
    private void plants(GuiGraphics g,int mx,int my){
        boolean detailOnly=!layout.spread()&&selectedSpecies!=null;
        if(!detailOnly)heading(g,Component.translatable("screen.cropgenetics.journal_count",discovered.size()),layout.firstX(),layout.top()+39,layout.pageWidth());
        if(!detailOnly){
            for(int i=0;i<layout.listRows()&&listScroll+i<discovered.size();i++){
                String id=discovered.get(listScroll+i);int y=layout.contentTop()+i*22;
                boolean hover=mx>=layout.firstX()&&mx<layout.firstX()+layout.pageWidth()-6&&my>=y&&my<y+21;
                g.fill(layout.firstX(),y,layout.firstX()+layout.pageWidth()-6,y+21,id.equals(selectedSpecies)?0xFFD8E1B7:hover?0xFFE0CCA6:0xFFF7EED9);
                g.renderItem(iconFor(id),layout.firstX()+2,y+2);
                fitText(g,CropSpeciesNames.label(id),layout.firstX()+23,y+7,layout.pageWidth()-32,.9F);
                if(hover)tooltips.offer(List.of(CropSpeciesNames.label(id)),0);
            }
            scrollbar(g,layout.firstX()+layout.pageWidth()-4,layout.contentTop(),layout.contentHeight(),listScroll,Math.max(0,discovered.size()-layout.listRows()));
        }
        if(selectedSpecies!=null){
            int x=layout.spread()?layout.secondX():layout.firstX();
            heading(g,CropSpeciesNames.label(selectedSpecies),x,layout.top()+39,layout.pageWidth());
            var offspring=JournalRecipeView.forParent(selectedSpecies,discovered,rules);
            int y=layout.contentTop();
            // Count is visible without requiring a successful mutation first.
            var count=Component.translatable("screen.cropgenetics.journal.offspring_count",offspring.size());
            g.fill(x,y,x+layout.pageWidth(),y+19,0xFFE0CCA6);fitText(g,count,x+3,y+5,layout.pageWidth()-7,.9F);
            var table=selectedRows();ConditionTable.draw(g,font,table,x,y+23,layout.pageWidth(),Math.max(1,layout.contentHeight()-23),detailScroll);
        }else if(discovered.isEmpty())fitText(g,Component.translatable("screen.cropgenetics.journal_empty"),layout.firstX(),layout.contentTop()+25,layout.width()-28,.85F);
    }
    private List<PlantConditionRows.Row> selectedRows(){
        if(rules==null)return List.of(PlantConditionRows.row("status",Component.translatable("jei.cropgenetics.conditions.pending")));
        return rules.plants().stream().filter(p->p.plantId().equals(selectedSpecies)).findFirst().map(PlantConditionRows::plant).orElse(List.of());
    }
    private void recipes(GuiGraphics g,int mx,int my){
        heading(g,Component.translatable("screen.cropgenetics.journal.progress",JournalRecipeView.discoveredCount(recipes),recipes.size()),layout.firstX(),layout.top()+39,layout.width()-28);
        if(visibleRecipes.isEmpty()){
            String message=recipes.isEmpty()?(rules==null?"jei.cropgenetics.conditions.pending":"screen.cropgenetics.journal_no_mutations"):
                    "screen.cropgenetics.journal.no_match";
            fitText(g,Component.translatable(message),layout.firstX(),layout.recipeTop()+15,layout.width()-28,1F);
            return;
        }
        int columns=layout.recipeColumns(),w=(layout.width()-34)/columns,first=recipeScroll*columns;
        for(int i=0;i<layout.recipeRows()*columns&&first+i<visibleRecipes.size();i++){
            int x=layout.firstX()+(i%columns)*w,y=layout.recipeTop()+(i/columns)*layout.recipeRowHeight();
            recipeCard(g,visibleRecipes.get(first+i),x,y,w-5,mx,my);
        }
        scrollbar(g,layout.left()+layout.width()-16,layout.recipeTop(),layout.recipeHeight(),recipeScroll,recipeMax());
    }
    private void recipeCard(GuiGraphics g,JournalRecipeView.OffspringRecipe recipe,int x,int y,int w,int mx,int my){
        g.fill(x,y,x+w,y+41,0xFFE1D0AD);g.fill(x+1,y+1,x+w-1,y+40,0xFFF8EFD9);
        String[] ids={recipe.parent(),recipe.otherParent(),recipe.child()};
        for(int i=0;i<3;i++){
            int center=x+w*(2*i+1)/6;
            if(ids[i]==null)g.drawCenteredString(font,"?",center,y+7,0x796342);else g.renderItem(iconFor(ids[i]),center-8,y+3);
            Component name=ids[i]==null?Component.translatable("screen.cropgenetics.journal.hidden_species"):CropSpeciesNames.label(ids[i]);
            var lines=font.split(name,Math.max(12,w/3-6));
            for(int j=0;j<Math.min(2,lines.size());j++)g.drawString(font,lines.get(j),center-font.width(lines.get(j))/2,y+22+j*9,i==2?0x34502A:0x49301C,false);
            if(mx>=center-w/6&&mx<center+w/6&&my>=y&&my<y+41)tooltips.offer(List.of(name),0);
            if(ids[i]!=null)drawSoilBadge(g,ids[i],center,y,mx,my);
        }
        g.drawString(font,"+",x+w/3-3,y+7,0x796342,false);
        int ax=x+w*2/3-5;g.fill(ax,y+10,ax+10,y+11,0xFF796342);g.fill(ax+7,y+8,ax+8,y+13,0xFF796342);g.fill(ax+8,y+9,ax+9,y+12,0xFF796342);
    }
    private void drawSoilBadge(GuiGraphics g,String id,int center,int y,int mx,int my){
        if(rules==null)return;
        rules.plants().stream().filter(p->p.plantId().equals(id)).findFirst().ifPresent(plant->{
            var rows=PlantConditionRows.plant(plant);var soil=rows.get(0);
            if(!soil.icons().isEmpty()){
                var item=BuiltInRegistries.ITEM.getOptional(ResourceLocation.parse(soil.icons().get(0)));
                item.ifPresent(value->{g.pose().pushPose();g.pose().translate(center+8,y+3,0);g.pose().scale(.45F,.45F,1);g.renderItem(new ItemStack(value),0,0);g.pose().popPose();});
            } else g.drawString(font,"S",center+9,y+3,0x796342,false);
            if(mx>=center+7&&mx<center+17&&my>=y+2&&my<y+13)tooltips.offer(
                    rows.stream().<Component>map(r->r.label().copy().append(": ").append(r.value())).toList(),1);
        });
    }
    private void scrollbar(GuiGraphics g,int x,int y,int h,int value,int max){
        if(max<=0)return;g.fill(x,y,x+3,y+h,0xFFBAA67D);int thumb=Math.max(12,h/4),sy=y+(h-thumb)*Math.max(0,Math.min(max,value))/max;g.fill(x,sy,x+3,sy+thumb,0xFF675039);
    }
    private void dragList(double y){int max=Math.max(0,discovered.size()-layout.listRows());listScroll=(int)Math.round(Math.max(0,Math.min(1,(y-layout.contentTop())/Math.max(1,layout.contentHeight()-1)))*max);updateButtons();}
    @Override public boolean mouseClicked(double x,double y,int button){
        if(button==0&&section==Section.PLANTS){
            if((layout.spread()||selectedSpecies==null)&&x>=layout.firstX()+layout.pageWidth()-7&&x<=layout.firstX()+layout.pageWidth()&&y>=layout.contentTop()&&y<layout.contentTop()+layout.contentHeight()){draggingList=true;dragList(y);return true;}
            if(selectedSpecies!=null&&x>=(layout.spread()?layout.secondX():layout.firstX())&&x<(layout.spread()?layout.secondX():layout.firstX())+layout.pageWidth()&&y>=layout.contentTop()&&y<layout.contentTop()+19){
                recipeParent=selectedSpecies;section=Section.RECIPES;recipeScroll=0;refreshRecipes();return true;
            }
            if((layout.spread()||selectedSpecies==null)&&x>=layout.firstX()&&x<layout.firstX()+layout.pageWidth()-7&&y>=layout.contentTop()){
                int row=(int)(y-layout.contentTop())/22;
                if(row<layout.listRows()&&listScroll+row<discovered.size()){selectedSpecies=discovered.get(listScroll+row);detailScroll=0;updateButtons();return true;}
            }
        }
        return super.mouseClicked(x,y,button);
    }
    @Override public boolean mouseDragged(double x,double y,int button,double dx,double dy){if(draggingList){dragList(y);return true;}return super.mouseDragged(x,y,button,dx,dy);}
    @Override public boolean mouseReleased(double x,double y,int button){draggingList=false;return super.mouseReleased(x,y,button);}
    @Override public boolean mouseScrolled(double x,double y,double dx,double dy){
        int direction=dy>0?-1:dy<0?1:0;
        if(section==Section.GUIDE)guideScroll=Math.max(0,Math.min(guideMax,guideScroll+direction*22));
        else if(section==Section.RECIPES){recipeScroll+=direction;clamp();}
        else if(selectedSpecies!=null&&(!layout.spread()||x>=layout.secondX()))detailScroll=Math.max(0,Math.min(ConditionTable.maximumScroll(font,selectedRows(),layout.pageWidth(),Math.max(1,layout.contentHeight()-23)),detailScroll+direction*22));
        else{listScroll+=direction*2;clamp();}
        updateButtons();return true;
    }
    @Override public boolean keyPressed(int key,int scan,int mods){
        if(awaitingOverlayKey){
            if(key==GLFW.GLFW_KEY_ESCAPE)awaitingOverlayKey=false;
            else if(key==GLFW.GLFW_KEY_BACKSPACE||key==GLFW.GLFW_KEY_DELETE)applyOverlayKey(InputConstants.UNKNOWN);
            else if(key!=GLFW.GLFW_KEY_UNKNOWN||scan>0)applyOverlayKey(JournalKeyInput.resolve(key,scan));
            updateButtons();return true;
        }
        return super.keyPressed(key,scan,mods);
    }
    private void applyOverlayKey(InputConstants.Key key){Minecraft client=Minecraft.getInstance();client.options.setKey(CropGeneticsClient.TOGGLE_CROP_OVERLAY,key);KeyMapping.resetMapping();client.options.save();awaitingOverlayKey=false;}
    private static ItemStack iconFor(String species){
        String id=SeedSpeciesCatalog.vanillaProduceForSpecies(species);if(id==null)id=CropSpeciesNames.preferredProduceItem(species);
        if(id!=null){var item=BuiltInRegistries.ITEM.getOptional(ResourceLocation.parse(id));if(item.isPresent()&&item.get()!=net.minecraft.world.item.Items.AIR)return new ItemStack(item.get());}
        var fallback=CropItems.GENETIC_SEED.get().getDefaultInstance();fallback.set(CropComponents.GENOME.get(),Genome.basic(species));return fallback;
    }
    @Override public boolean isPauseScreen(){return false;}
}
