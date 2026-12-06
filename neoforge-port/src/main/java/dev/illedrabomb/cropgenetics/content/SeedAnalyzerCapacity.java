package dev.illedrabomb.cropgenetics.content;

/** Shared by live storage and both synchronized menu layouts. */
public final class SeedAnalyzerCapacity {
    private SeedAnalyzerCapacity() {}

    public static int forSlot(int slot) {
        if (slot < 0 || slot >= 9) throw new IllegalArgumentException("Invalid analyzer slot");
        return slot == 0 ? 64 : 1;
    }
}
