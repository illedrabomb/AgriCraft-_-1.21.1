package dev.illedrabomb.agrigenesis.compat.wateringcans;

/** Limits artificial watering ticks; the normal crop tick still applies genetics and conditions. */
public final class WateringGrowthThrottle {
    private WateringGrowthThrottle() {}

    /** Empty single sticks are excluded; crossing sticks use the normal breeding tick. */
    public static boolean eligible(boolean planted, boolean crossing) {
        return planted || crossing;
    }

    public static boolean allow(int randomValue) {
        return randomValue == 0;
    }

    public static final int RANDOM_BOUND = 10;
}
