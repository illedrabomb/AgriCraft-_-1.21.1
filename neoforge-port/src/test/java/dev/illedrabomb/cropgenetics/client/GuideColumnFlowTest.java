package dev.illedrabomb.cropgenetics.client;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class GuideColumnFlowTest {
    @Test void introductoryTextAndToolsUseBothPagesWithoutAnUnnecessaryScrollbar(){
        var heights=List.of(16,16,16,16,16,16,88);
        var flow=GuideColumnFlow.fit(heights,2,108);
        assertEquals(108,flow.columnHeight());
        assertEquals(new GuideColumnFlow.Placement(1,0),flow.placements().getLast());
        assertTrue(flow.placements().subList(0,6).stream().allMatch(p->p.column()==0));
    }
    @Test void aTallWindowStillDistributesContentAcrossBothVisiblePages(){
        var flow=GuideColumnFlow.fit(List.of(20,20,20,20),2,400);
        assertEquals(List.of(new GuideColumnFlow.Placement(0,0),new GuideColumnFlow.Placement(0,20),
                new GuideColumnFlow.Placement(1,0),new GuideColumnFlow.Placement(1,20)),flow.placements());
        assertEquals(400,flow.columnHeight());
    }
    @Test void longChaptersStayReachableInCompactAndSpreadViewsWithoutOverlappingBlocks(){
        var heights=List.of(36,48,70,25,48,90);
        for(int columns:new int[]{1,2}){
            var flow=GuideColumnFlow.fit(heights,columns,60);
            assertTrue(flow.columnHeight()>60);
            int[] ends=new int[columns];
            for(int i=0;i<heights.size();i++){
                var p=flow.placements().get(i);assertTrue(p.column()<columns);
                assertTrue(p.y()>=ends[p.column()]);ends[p.column()]=p.y()+heights.get(i);
                assertTrue(ends[p.column()]<=flow.columnHeight());
            }
        }
    }
    @Test void chapterControlsAndBodyFitEverySupportedGuiSize(){
        for(int[] size:new int[][]{{320,180},{426,240},{640,360},{960,540}}){
            var l=JournalLayout.fit(size[0],size[1]);
            assertTrue(l.firstX()+5*l.chapterWidth()<=l.left()+l.width()-14);
            assertTrue(l.chapterY()+18<l.navigationY());
            assertEquals(l.chapterY()-5,l.contentTop()+l.guideHeight(l.contentTop()));
        }
        assertEquals(List.of(),GuideColumnFlow.fit(List.of(),2,80).placements());
        assertThrows(IllegalArgumentException.class,()->GuideColumnFlow.fit(List.of(-1),2,80));
    }
}
