package dev.illedrabomb.cropgenetics.client;

/** One transform for analyzer art, slots, tooltips and pointer events. */
record AnalyzerLayout(float scale,int virtualWidth,int virtualHeight) {
    static AnalyzerLayout fit(int width,int height,boolean chest) {
        float scale=Math.max(.1F,Math.min(1.5F,Math.min((width-16F)/(chest?374:186),(height-16F)/186)));
        return new AnalyzerLayout(scale,Math.round(width/scale),Math.round(height/scale));
    }
    double pointer(double coordinate){return coordinate/scale;}
    int screen(int coordinate){return Math.round(coordinate*scale);}
}
