package dev.illedrabomb.agrigenesis.data;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ResearchHarvestWireTest {
    @Test void productValidationRejectsInvalidChance() {
        assertThrows(IllegalArgumentException.class, () ->
                new PlantDefinition.HarvestProduct("minecraft:wheat", 1, 2, Double.NaN));
    }
    @Test void emptyCatalogueRoundTrips() {
        var view = new PlantConditionsView(List.of());
        assertEquals(view, PlantConditionsWire.decode(PlantConditionsWire.encode(view)));
    }
}
