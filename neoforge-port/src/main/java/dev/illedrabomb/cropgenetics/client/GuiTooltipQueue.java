package dev.illedrabomb.cropgenetics.client;

import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;

/** One tooltip per frame; a specific soil hit supersedes its enclosing recipe hit. */
final class GuiTooltipQueue {
    private List<Component> lines=List.of();
    private int priority=Integer.MIN_VALUE;
    void clear(){lines=List.of();priority=Integer.MIN_VALUE;}
    void offer(List<? extends Component> value,int rank){
        if(rank>=priority){lines=value.stream().map(Component::copy).<Component>map(c->c).toList();priority=rank;}
    }
    List<Component> lines(){return lines;}
    void draw(GuiGraphics graphics,Font font,int mouseX,int mouseY){
        if(lines.isEmpty())return;
        graphics.flush();
        graphics.renderComponentTooltip(font,lines,mouseX,mouseY);
    }
}
