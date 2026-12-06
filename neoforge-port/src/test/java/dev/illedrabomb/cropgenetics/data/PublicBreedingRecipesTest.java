package dev.illedrabomb.cropgenetics.data;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PublicBreedingRecipesTest {
    private static final String A = "minecraft:wheat_plant";
    private static final String B = "minecraft:potato_plant";
    private static final String C = "minecraft:carrot_plant";

    private static List<PlantConditionsView.Entry> entries() {
        return List.of(A, B, C).stream().map(id -> new PlantConditionsView.Entry(
                id, List.of(), PlantRequirements.defaultFarmland(), PlantConditionsView.SiteRule.NONE)).toList();
    }

    @Test
    void breedingRulesRoundTripAllLocationSeasonAndChemistryRestrictions() {
        var m = new MutationDefinition(C, A, B, 0.75,
                List.of("minecraft:plains"), List.of("minecraft:desert"),
                List.of("minecraft:overworld"), List.of("minecraft:the_nether"),
                new EnvironmentFilter(Optional.of(40), Optional.of(120), Optional.of("minecraft:water")),
                new SeasonRule(List.of("spring")),
                new SoilChemistryRule(Optional.of(new SoilChemistryRule.Condition("wet",
                        SoilChemistryRule.Comparison.EQUAL_OR_HIGHER, 0.2)), Optional.empty(), Optional.empty()));
        var view = new PlantConditionsView(entries(), List.of(m));
        assertEquals(view, PlantConditionsWire.decode(PlantConditionsWire.encode(view)));
        assertThrows(UnsupportedOperationException.class, () -> view.mutations().clear());
    }

    @Test
    void invalidReferencesDuplicateRecipesAndInvalidCountsAreRejected() {
        var m = new MutationDefinition(C, A, B, 0.75);
        assertThrows(IllegalArgumentException.class, () -> new PlantConditionsView(List.of(), List.of(m)));
        assertThrows(IllegalArgumentException.class, () -> new PlantConditionsView(entries(), List.of(m, m)));
        byte[] empty = PlantConditionsWire.encode(new PlantConditionsView(List.of()));
        java.util.Arrays.fill(empty, empty.length - 4, empty.length, (byte) 0xff);
        assertThrows(IllegalArgumentException.class, () -> PlantConditionsWire.decode(empty));
        byte[] tooMany = PlantConditionsWire.encode(new PlantConditionsView(List.of()));
        java.nio.ByteBuffer.wrap(tooMany).putInt(8, PlantConditionsView.MAX_MUTATIONS + 1);
        assertThrows(IllegalArgumentException.class, () -> PlantConditionsWire.decode(tooMany));
        byte[] oldProtocol = new byte[] {0,0,0,1,0,0,0,0};
        assertThrows(IllegalArgumentException.class, () -> PlantConditionsWire.decode(oldProtocol));
    }

    @Test
    void snapshotIncludesOnlyActiveSpeciesAndReloadDoesNotRetainOldRecipes() {
        var registry = new AgriPlantsRegistry();
        var defs = new java.util.HashMap<String, PlantDefinition>();
        for (String id : List.of(A, B, C)) defs.put(id, plant(id));
        var recipe = new MutationDefinition(C, A, B, 0.75);
        registry.replaceAll(defs, Map.of("cropgenetics:carrot", recipe), CropReloadReport.empty());
        var before = PlantConditionsView.from(registry.snapshot());
        assertEquals(List.of(recipe), before.mutations());
        registry.replaceAll(defs, Map.of(), CropReloadReport.empty());
        assertTrue(PlantConditionsView.from(registry.snapshot()).mutations().isEmpty());
        assertEquals(List.of(recipe), before.mutations());
        assertThrows(IllegalArgumentException.class,
                () -> registry.replaceAll(Map.of(A, plant(A), B, plant(B)),
                        Map.of("cropgenetics:carrot", recipe), CropReloadReport.empty()));
        assertTrue(PlantConditionsView.from(registry.snapshot()).mutations().isEmpty());
    }

    private static PlantDefinition plant(String id) {
        return new PlantDefinition(id, List.of(), List.of(), List.of(0, 1), 1, 0.5,
                0, true, 0, List.of(new PlantDefinition.HarvestProduct("minecraft:wheat", 1, 1, 1)),
                PlantRequirements.defaultFarmland(), HarvestMode.STANDARD, 0);
    }
}
