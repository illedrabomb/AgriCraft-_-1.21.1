package dev.illedrabomb.cropgenetics.client;

import net.minecraft.client.gui.GuiGraphics;
import org.joml.Matrix4f;
import org.joml.Vector3f;

/** Minecraft's scissor API expects window GUI coordinates, not pose-local ones. */
public final class GuiClip {
    private GuiClip() {}
    public record Bounds(int left,int top,int right,int bottom) {}
    public static Bounds screenBounds(Matrix4f pose,int left,int top,int right,int bottom) {
        float minX=Float.POSITIVE_INFINITY,minY=minX,maxX=Float.NEGATIVE_INFINITY,maxY=maxX;
        for(int x:new int[]{left,right})for(int y:new int[]{top,bottom}) {
            var p=pose.transformPosition(new Vector3f(x,y,0));
            minX=Math.min(minX,p.x);minY=Math.min(minY,p.y);maxX=Math.max(maxX,p.x);maxY=Math.max(maxY,p.y);
        }
        int x=(int)Math.floor(minX),y=(int)Math.floor(minY);
        return new Bounds(x,y,right==left?x:(int)Math.ceil(maxX),bottom==top?y:(int)Math.ceil(maxY));
    }
    public static void enable(GuiGraphics graphics,int left,int top,int right,int bottom) {
        var r=screenBounds(graphics.pose().last().pose(),left,top,right,bottom);
        graphics.enableScissor(r.left(),r.top(),r.right(),r.bottom());
    }
}
