package dev.illedrabomb.agrigenesis.compat.wateringcans;

/** Limits artificial watering ticks; the normal crop tick still applies genetics and conditions. */
public final class WateringGrowthThrottle {
    private WateringGrowthThrottle() {}

    public static boolean allow(int randomValue) {
        return randomValue == 0;
    }

    public static final int RANDOM_BOUND = 10;
}
