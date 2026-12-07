package dev.illedrabomb.cropgenetics.content;

import dev.illedrabomb.cropgenetics.data.PlantConditionsView;
import dev.illedrabomb.cropgenetics.data.PlantRequirements;
import dev.illedrabomb.cropgenetics.genetics.Genome;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SeedBrowserCatalogTest {
    private static final String RICE = "pamhc2crops:rice_plant";
    private PlantConditionsView view(String id, List<String> seeds) {
        return new PlantConditionsView(List.of(new PlantConditionsView.Entry(
                id, seeds, PlantRequirements.defaultFarmland(), PlantConditionsView.SiteRule.NONE)));
    }
    @AfterEach void clear() { SeedBrowserCatalog.update(null); }

    @Test void activeAddonSpeciesGetsUsableBasicSeedAndExactSourceWithoutDiscoveryRequirement() {
        var rules = view(RICE,List.of("pamhc2crops:riceseeditem"));
        var seeds = SeedBrowserCatalog.seeds(rules);
        assertEquals(1,seeds.size());
        var seed = seeds.getFirst();
        assertTrue(seed.is(CropItems.GENETIC_SEED.get()));
        assertEquals(Genome.basic(RICE),seed.get(CropComponents.GENOME.get()));
        assertEquals("pamhc2crops:riceseeditem",seed.get(CropComponents.ORIGINAL_SEED.get()));
        assertEquals(1,seed.getCount());
        assertFalse(CropItems.isAnalyzed(seed));
        seed.setCount(42);
        assertEquals(1,SeedBrowserCatalog.seeds(rules).getFirst().getCount(),"No mutable display stack shared");
    }
    @Test void changedServerAndMissingRulesRemoveOldAddonEntriesRatherThanGuessFromInstalledItems() {
        var rice = view(RICE,List.of("pamhc2crops:riceseeditem"));
        var wheat = view("minecraft:wheat_plant",List.of("minecraft:wheat_seeds"));
        SeedBrowserCatalog.update(rice);
        assertEquals(RICE,SeedBrowserCatalog.seeds().getFirst().get(CropComponents.GENOME.get()).plantId());
        var change=SeedBrowserCatalog.difference(SeedBrowserCatalog.species(rice),SeedBrowserCatalog.species(wheat));
        assertEquals(List.of(RICE),change.removed());
        assertEquals(List.of("minecraft:wheat_plant"),change.added());
        SeedBrowserCatalog.update(null);
        assertTrue(SeedBrowserCatalog.seeds().isEmpty());
        assertEquals(List.of(RICE),SeedBrowserCatalog.difference(SeedBrowserCatalog.species(rice),List.of()).removed());
    }
    @Test void repeatedSnapshotNeedsNoIngredientMutationAndAmbiguousOriginIsNotInvented() {
        var rules=view(RICE,List.of("pamhc2crops:riceseeditem","pamhc2crops:riceitem"));
        assertFalse(SeedBrowserCatalog.seeds(rules).getFirst().has(CropComponents.ORIGINAL_SEED.get()));
        var species=SeedBrowserCatalog.species(rules);
        assertEquals(new SeedBrowserCatalog.Delta(List.of(),List.of()),SeedBrowserCatalog.difference(species,species));
        assertTrue(SeedBrowserCatalog.species(null).isEmpty());
    }
}
