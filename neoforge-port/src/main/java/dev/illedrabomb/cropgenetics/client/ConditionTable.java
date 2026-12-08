package dev.illedrabomb.cropgenetics.client;

import dev.illedrabomb.cropgenetics.content.PlantConditionRows.Row;
import java.util.List;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

/** Wrapped two-column table; clipping, scroll extent and text use the same geometry. */
public final class ConditionTable {
    private ConditionTable() {}
    private static final float SCALE=.8F;
    private static int height(Font font,Row row,int width) {
        int left=Math.max(42,width*38/100);
        int a=font.split(row.label(),Math.max(10,(int)((row.heading()?width-10:left-(row.icons().isEmpty()?7:19))/SCALE))).size();
        int b=row.heading()?0:font.split(row.value(),Math.max(10,(int)((width-left-7)/SCALE))).size();
        return Math.max(row.icons().isEmpty()?18:22,Math.max(a,b)*8+6);
    }
    public static int maximumScroll(Font font,List<Row> rows,int width,int height) {
        return Math.max(0,rows.stream().mapToInt(r->height(font,r,width-6)).sum()-height);
    }
    public static void draw(GuiGraphics g,Font font,List<Row> rows,int x,int y,int width,int height,int scroll) {
        int max=maximumScroll(font,rows,width,height); scroll=Math.max(0,Math.min(max,scroll));
        int contentWidth=width-6,left=Math.max(42,contentWidth*38/100),cy=y-scroll,index=0;
        GuiClip.enable(g,x,y,x+width,y+height);
        try {
        for(Row row:rows) {
            int rh=height(font,row,contentWidth);
            if(cy+rh>=y && cy<y+height) {
                g.fill(x,cy,x+contentWidth,cy+rh,row.heading()?0xFFCEBA92:index%2==0?0xFFF6EDD8:0xFFE9DBBE);
                if(!row.heading())g.fill(x+left,cy,x+left+1,cy+rh,0xFFCCB992);
                text(g,font,row.label(),x+3,cy+3,row.heading()?contentWidth-7:left-(row.icons().isEmpty()?7:19));
                if(!row.heading())text(g,font,row.value(),x+left+4,cy+3,contentWidth-left-7);
                if(!row.icons().isEmpty()) {
                    String id=row.icons().get((int)((System.currentTimeMillis()/1400)%row.icons().size()));
                    var key=ResourceLocation.tryParse(id);
                    int iconY=cy+rh-12;
                    if(key!=null)BuiltInRegistries.ITEM.getOptional(key).ifPresent(item->{
                        g.pose().pushPose();g.pose().translate(x+left-15,iconY,0);g.pose().scale(.65F,.65F,1);
                        g.renderItem(new ItemStack(item),0,0);g.pose().popPose();
                    });
                }
            }
            cy+=rh;index++;
        }
        } finally { g.disableScissor(); }
        if(max>0) {
            g.fill(x+width-4,y,x+width-1,y+height,0xFFB4A17D);
            int thumb=Math.max(10,height*height/(height+max));
            int top=y+(height-thumb)*scroll/max;
            g.fill(x+width-4,top,x+width-1,top+thumb,0xFF675039);
        }
    }
    private static void text(GuiGraphics g,Font font,net.minecraft.network.chat.Component text,int x,int y,int width) {
        g.pose().pushPose();g.pose().translate(x,y,0);g.pose().scale(SCALE,SCALE,1);
        int lineY=0;for(var line:font.split(text,Math.max(10,(int)(width/SCALE)))) {
            g.drawString(font,line,0,lineY,0xFF49301C,false);lineY+=10;
        }
        g.pose().popPose();
    }
}
