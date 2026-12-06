package dev.illedrabomb.cropgenetics.client;

/** Geometry shared by journal drawing, buttons and hit testing. GUI coordinates. */
record JournalLayout(int left, int top, int width, int height, boolean spread) {
    static JournalLayout fit(int screenWidth, int screenHeight) {
        boolean spread = screenWidth >= 380;
        int width = Math.min(spread ? 420 : 304, screenWidth - 16);
        int height = Math.min(226, screenHeight - 14);
        return new JournalLayout((screenWidth - width) / 2, (screenHeight - height) / 2,
                width, height, spread);
    }
    int pageWidth() { return spread ? (width - 36) / 2 : width - 28; }
    int firstX() { return left + 14; }
    int secondX() { return spread ? left + width / 2 + 8 : firstX(); }
    int navigationY() { return top + height - 26; }
}
