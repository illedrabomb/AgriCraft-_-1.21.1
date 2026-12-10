package dev.illedrabomb.agrigenesis.compat.wateringcans;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class WateringGrowthThrottleTest {
    @Test void wateringTargetsCrossingPlotsButNotEmptySingleSticks() {
        assertFalse(WateringGrowthThrottle.eligible(false, false));
        assertTrue(WateringGrowthThrottle.eligible(true, false));
        assertTrue(WateringGrowthThrottle.eligible(false, true));
    }

    @Test void exactlyOneOfTenOutcomesAllowsAnAdditionalTick() {
        int accepted = 0;
        for (int i = 0; i < WateringGrowthThrottle.RANDOM_BOUND; i++) {
            if (WateringGrowthThrottle.allow(i)) accepted++;
        }
        assertEquals(10, WateringGrowthThrottle.RANDOM_BOUND);
        assertEquals(1, accepted);
    }
}
