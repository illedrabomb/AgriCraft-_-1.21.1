package dev.illedrabomb.agrigenesis.compat.wateringcans;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class WateringGrowthThrottleTest {
    @Test void exactlyOneOfTenOutcomesAllowsAnAdditionalTick() {
        int accepted = 0;
        for (int i = 0; i < WateringGrowthThrottle.RANDOM_BOUND; i++) {
            if (WateringGrowthThrottle.allow(i)) accepted++;
        }
        assertEquals(10, WateringGrowthThrottle.RANDOM_BOUND);
        assertEquals(1, accepted);
    }
}
