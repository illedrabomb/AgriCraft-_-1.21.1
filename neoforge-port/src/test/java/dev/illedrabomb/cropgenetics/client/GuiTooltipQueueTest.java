package dev.illedrabomb.cropgenetics.client;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.chat.Component;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class GuiTooltipQueueTest {
    @Test void specificSoilHitWinsOverEnclosingRecipeRegardlessOfRequestOrder(){
        var q=new GuiTooltipQueue();q.offer(List.of(Component.literal("soil")),1);q.offer(List.of(Component.literal("plant")),0);
        assertEquals("soil",q.lines().getFirst().getString());
        q.clear();q.offer(List.of(Component.literal("plant")),0);q.offer(List.of(Component.literal("soil")),1);
        assertEquals("soil",q.lines().getFirst().getString());
    }
    @Test void theNextFrameCannotKeepThePreviousHoverTooltip(){
        var q=new GuiTooltipQueue();q.offer(List.of(Component.literal("old")),1);q.clear();
        assertTrue(q.lines().isEmpty());q.offer(List.of(Component.literal("new")),0);
        assertEquals("new",q.lines().getFirst().getString());
    }
    @Test void deferredContentsAreSnapshotsRatherThanMutableBodyReferences(){
        var q=new GuiTooltipQueue();var text=Component.literal("original");var input=new ArrayList<Component>(List.of(text));
        q.offer(input,0);input.clear();text.append(" changed");
        assertEquals("original",q.lines().getFirst().getString());
    }
}
