package dev.illedrabomb.agrigenesis.content;

import dev.illedrabomb.agrigenesis.data.PlantRequirements;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Soil denial must name the actual rule rather than guess a specific block. */
class CropPlantingSoilDescriptionTest {
    @Test
    void exactSoilRuleNamesRequiredBlock() {
        PlantRequirements farmland = new PlantRequirements(9,15,Optional.of("minecraft:farmland"),Optional.empty(),0);
        assertEquals("minecraft:farmland", CropPlantingFeedback.requiredSoil(farmland));
    }

    @Test void defaultFarmlandExplicitlyIncludesTheWaterPadFamily() {
        assertEquals("#agrigenesis:farmland_soils",CropPlantingFeedback.requiredSoil(PlantRequirements.defaultFarmland()));
    }

    @Test
    void tagRuleKeepsTagMarkerInsteadOfInventingABlock() {
        PlantRequirements soils = new PlantRequirements(0, 15,
                Optional.empty(), Optional.of("agrigenesis:soils/mushrooms"), 0);
        assertEquals("#agrigenesis:soils/mushrooms",
                CropPlantingFeedback.requiredSoil(soils));
    }
}
