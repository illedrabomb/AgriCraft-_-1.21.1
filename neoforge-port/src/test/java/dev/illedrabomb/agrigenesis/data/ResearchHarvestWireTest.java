package dev.illedrabomb.agrigenesis.data;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ResearchHarvestWireTest {
    @Test void productValidationRejectsInvalidChance() {
        assertThrows(IllegalArgumentException.class, () ->
                new PlantDefinition.HarvestProduct("minecraft:wheat", 1, 2, Double.NaN));
    }
    private static PlantConditionsView.Entry entry(List<Integer> stages, List<PlantDefinition.HarvestProduct> products) {
        return new PlantConditionsView.Entry("minecraft:wheat_plant", List.of("minecraft:wheat_seeds"),
                PlantRequirements.defaultFarmland(), PlantConditionsView.SiteRule.NONE, stages, products);
    }
    @Test void stageAndProductRoundTripPreservesValuesAndOrder() {
        var view = new PlantConditionsView(List.of(entry(List.of(0, 2, 8, 4096), List.of(
                new PlantDefinition.HarvestProduct("minecraft:wheat", 1, 4096, 1),
                new PlantDefinition.HarvestProduct("minecraft:wheat_seeds", 0, 3, 0.125)))));
        assertEquals(view, PlantConditionsWire.decode(PlantConditionsWire.encode(view)));
    }
    @Test void rejectsExcessiveStagesAndProducts() {
        var product = new PlantDefinition.HarvestProduct("minecraft:wheat", 1, 1, 1);
        assertThrows(IllegalArgumentException.class, () -> entry(java.util.Collections.nCopies(65,0), List.of()));
        assertThrows(IllegalArgumentException.class, () -> entry(List.of(4097), List.of()));
        assertThrows(IllegalArgumentException.class, () -> entry(List.of(-1), List.of()));
        assertThrows(IllegalArgumentException.class, () -> entry(List.of(0), java.util.Collections.nCopies(65,product)));
    }
    @Test void maximumListSizesRoundTrip() {
        var view = new PlantConditionsView(List.of(entry(java.util.stream.IntStream.range(0,64).boxed().toList(),
                java.util.Collections.nCopies(64,new PlantDefinition.HarvestProduct("minecraft:wheat",0,4096,0)))));
        assertEquals(view, PlantConditionsWire.decode(PlantConditionsWire.encode(view)));
    }
    @Test void truncatedHarvestFrameRejectedAtEveryByte() {
        var view = new PlantConditionsView(List.of(entry(List.of(0,7),
                List.of(new PlantDefinition.HarvestProduct("minecraft:wheat",1,3,0.5)))));
        byte[] bytes = PlantConditionsWire.encode(view);
        for(int i=0;i<bytes.length;i++){
            byte[] truncated = java.util.Arrays.copyOf(bytes,i);
            assertThrows(IllegalArgumentException.class, () -> PlantConditionsWire.decode(truncated));
        }
    }
    @Test void emptyCatalogueRoundTrips() {
        var view = new PlantConditionsView(List.of());
        assertEquals(view, PlantConditionsWire.decode(PlantConditionsWire.encode(view)));
    }
}
