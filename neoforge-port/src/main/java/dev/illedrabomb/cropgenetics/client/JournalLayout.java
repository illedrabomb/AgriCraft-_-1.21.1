package dev.illedrabomb.cropgenetics.client;

/** GUI-scaled coordinates shared by drawing, controls and hit testing. */
record JournalLayout(int left,int top,int width,int height,boolean spread) {
    static JournalLayout fit(int screenWidth,int screenHeight) {
        int w=Math.max(1,Math.min(760,screenWidth-16)),h=Math.max(1,Math.min(540,screenHeight-14));
        return new JournalLayout((screenWidth-w)/2,(screenHeight-h)/2,w,h,w>=380);
    }
    int pageWidth(){return spread?(width-42)/2:width-28;}
    int firstX(){return left+14;}
    int secondX(){return spread?left+width/2+7:firstX();}
    int contentTop(){return top+66;}
    int contentHeight(){return Math.max(1,height-102);}
    int listRows(){return Math.max(1,contentHeight()/22);}
    int recipeColumns(){return width>=300?2:1;}
    int recipeTop(){return contentTop()+22;}
    int recipeHeight(){return Math.max(1,contentHeight()-22);}
    int recipeRowHeight(){return Math.min(43,recipeHeight());}
    int recipeRows(){return Math.max(1,recipeHeight()/recipeRowHeight());}
    int chapterY(){return top+height-48;}
    int chapterWidth(){return Math.max(1,(width-28)/5);}
    int guideHeight(int contentTop){return Math.max(1,chapterY()-5-contentTop);}
    int navigationY(){return top+height-26;}
}
