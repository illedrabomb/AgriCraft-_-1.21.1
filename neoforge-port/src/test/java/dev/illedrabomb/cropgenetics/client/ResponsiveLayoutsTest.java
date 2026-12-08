package dev.illedrabomb.cropgenetics.client;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class ResponsiveLayoutsTest {
    @Test void analyzerArtworkAndPointerUseTheSameTransformAtEverySupportedSize(){
        for(int[] size:new int[][]{{320,180},{426,240},{640,360},{960,540}})for(boolean chest:new boolean[]{false,true}){
            var l=AnalyzerLayout.fit(size[0],size[1],chest);
            assertTrue((chest?374:186)*l.scale()<=size[0]-15);
            assertTrue(186*l.scale()<=size[1]-15);
            for(int point:new int[]{0,14,69,186,374})assertEquals(point,l.pointer(point*l.scale()),.001);
        }
    }
    @Test void journalUsesAvailableSpaceAndOffersMoreThanTwoRecipesAtNormalGuiSizes(){
        var small=JournalLayout.fit(426,240);var large=JournalLayout.fit(960,540);
        assertTrue(small.recipeRows()*small.recipeColumns()>=4);
        assertTrue(large.listRows()>small.listRows());
        assertTrue(large.recipeRows()*large.recipeColumns()>small.recipeRows()*small.recipeColumns());
        for(var l:new JournalLayout[]{small,large,JournalLayout.fit(320,180)}){
            assertTrue(l.contentTop()+l.contentHeight()<l.navigationY());
            assertTrue(l.listRows()*22<=l.contentHeight());
            assertTrue(l.recipeRows()*l.recipeRowHeight()<=l.recipeHeight());
        }
    }
}
