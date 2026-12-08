package dev.illedrabomb.cropgenetics.client;
import org.joml.Matrix4f;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class GuiClipTest {
    @Test void journalWithIdentityPoseRetainsItsWindowClip(){
        assertEquals(new GuiClip.Bounds(14,66,410,200),GuiClip.screenBounds(new Matrix4f(),14,66,410,200));
    }
    @Test void jeiLocalTableClipFollowsParentTranslationAndScale(){
        var pose=new Matrix4f().translate(80,40,0).scale(1.5F,1.5F,1);
        assertEquals(new GuiClip.Bounds(80,80,335,265),GuiClip.screenBounds(pose,0,27,170,150));
    }
    @Test void fractionalAndMirroredCoordinatesRoundOutwardWithoutAnInvertedRectangle(){
        var pose=new Matrix4f().translate(10.25F,-3.25F,0).scale(-.5F,.5F,1);
        assertEquals(new GuiClip.Bounds(-40,-4,11,22),GuiClip.screenBounds(pose,0,0,100,50));
    }
    @Test void parentTransformsAreNotMutatedAndEmptyViewportsDoNotGainAPixel(){
        var pose=new Matrix4f().translate(10.25F,20.25F,0);var before=new Matrix4f(pose);
        assertEquals(new GuiClip.Bounds(10,20,10,20),GuiClip.screenBounds(pose,0,0,0,0));
        assertEquals(before,pose);
    }
}
