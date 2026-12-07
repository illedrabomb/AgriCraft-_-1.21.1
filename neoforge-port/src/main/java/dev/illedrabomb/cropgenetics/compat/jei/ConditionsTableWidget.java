package dev.illedrabomb.cropgenetics.compat.jei;

import dev.illedrabomb.cropgenetics.client.ConditionTable;
import dev.illedrabomb.cropgenetics.content.PlantConditionRows;
import java.util.List;
import java.util.function.Supplier;
import mezz.jei.api.gui.widgets.IRecipeWidget;
import mezz.jei.api.gui.inputs.IJeiGuiEventListener;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.navigation.ScreenPosition;
import net.minecraft.client.gui.navigation.ScreenRectangle;

/** JEI owns placement; the supplier revalidates the live snapshot on every draw. */
final class ConditionsTableWidget implements IRecipeWidget,IJeiGuiEventListener {
    private final int x,y,width,height;
    private final Supplier<List<PlantConditionRows.Row>> rows;
    private int scroll;
    ConditionsTableWidget(int x,int y,int width,int height,Supplier<List<PlantConditionRows.Row>> rows) {
        this.x=x;this.y=y;this.width=width;this.height=height;this.rows=rows;
    }
    @Override public ScreenPosition getPosition() { return new ScreenPosition(x,y); }
    @Override public ScreenRectangle getArea() { return new ScreenRectangle(x,y,width,height); }
    @Override public ScreenRectangle getScreenRectangle() { return getArea(); }
    @Override public void drawWidget(GuiGraphics graphics,double mouseX,double mouseY) {
        var current=rows.get();var font=Minecraft.getInstance().font;
        scroll=Math.min(scroll,ConditionTable.maximumScroll(font,current,width,height));
        ConditionTable.draw(graphics,font,current,0,0,width,height,scroll);
    }
    @Override public boolean mouseScrolled(double mouseX,double mouseY,double dx,double dy) {
        int max=ConditionTable.maximumScroll(Minecraft.getInstance().font,rows.get(),width,height);
        scroll=Math.max(0,Math.min(max,scroll-(int)(dy*22)));return max>0;
    }
}
