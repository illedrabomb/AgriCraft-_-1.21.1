package dev.illedrabomb.cropgenetics.client;

import java.util.ArrayList;
import java.util.List;

/** Keeps paragraphs together and uses both visible book pages before scrolling. */
final class GuideColumnFlow {
    private GuideColumnFlow() {}
    record Placement(int column,int y) {}
    record Flow(List<Placement> placements,int columnHeight) {
        Flow { placements=List.copyOf(placements); }
    }
    static Flow fit(List<Integer> heights,int columns,int viewportHeight) {
        if(columns<1 || viewportHeight<1 || heights.stream().anyMatch(h->h<0))throw new IllegalArgumentException("Invalid guide bounds");
        int low=0,high=0;
        for(int h:heights){low=Math.max(low,h);high=Math.addExact(high,h);}
        low=Math.max(low,high/columns+(high%columns==0?0:1));
        while(low<high){int capacity=low+(high-low)/2;
            if(columnsNeeded(heights,capacity)<=columns)high=capacity;else low=capacity+1;
        }
        var placements=new ArrayList<Placement>();int column=0,y=0;
        for(int h:heights){if(y>0 && y+h>low){column++;y=0;}placements.add(new Placement(column,y));y+=h;}
        return new Flow(placements,Math.max(viewportHeight,low));
    }
    private static int columnsNeeded(List<Integer> heights,int capacity){
        int columns=1,y=0;for(int h:heights){if(y>0 && y+h>capacity){columns++;y=0;}y+=h;}return columns;
    }
}
