package dev.illedrabomb.cropgenetics.addon.pam;

import com.google.gson.JsonParser;
import dev.illedrabomb.cropgenetics.CropGeneticsMod;
import dev.illedrabomb.cropgenetics.content.CropItems;
import dev.illedrabomb.cropgenetics.content.CropComponents;
import dev.illedrabomb.cropgenetics.content.CropHarvest;
import dev.illedrabomb.cropgenetics.data.*;
import dev.illedrabomb.cropgenetics.genetics.Genome;
import dev.illedrabomb.cropgenetics.genetics.SpeciesGeneLimits;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.*;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Real installed Pam 1.0.9 registry + add-on discovery + shared core contracts. */
class PamCoreContractTest {
    private AgriPlantsRegistry.Snapshot previous;
    private Map<String, PlantDefinition> plants;

    @BeforeEach
    void discoverAgainstRealPamRegistry() throws Exception {
        previous = CropGeneticsMod.plants().snapshot();
        plants = new HashMap<>();
        try (var stream = getClass().getClassLoader().getResourceAsStream(
                "data/cropgenetics/cropgenetics/plants/pamhc2_bean.json")) {
            assertNotNull(stream);
            var bean = AgriPlantsParser.plant(JsonParser.parseReader(
                    new InputStreamReader(stream, StandardCharsets.UTF_8)).getAsJsonObject());
            plants.put(bean.id(), bean);
            PamCropAutoDiscovery.addMissing(plants, Set.of(bean.id()), Set.copyOf(bean.seedItems()),
                    Set.of("pamhc2crops:beanitem"), new ArrayList<>(), PamAutoDiscoverySettings.DEFAULT);
            assertSame(bean, plants.get(bean.id()), "Explicit rules must not be overwritten by fallback");
        }
        assertTrue(plants.containsKey("pamhc2crops:agave_plant"));
        CropGeneticsMod.plants().replaceAll(plants, Map.of(), CropReloadReport.empty());
    }

    @AfterEach
    void restore() {
        if (previous != null) CropGeneticsMod.plants().replaceAll(
                previous.plants(), previous.mutations(), previous.report());
    }

    @Test
    void beanAndAgaveSeedsAreMappedAndAnalyzedWithoutChangingSourceStacks() {
        for (String crop : List.of("bean", "agave")) {
            String seedId = "pamhc2crops:" + crop + "seeditem";
            String species = "pamhc2crops:" + crop + "_plant";
            var item = BuiltInRegistries.ITEM.getOptional(ResourceLocation.parse(seedId)).orElseThrow();
            var source = new ItemStack(item, 2);
            assertEquals(species, CropGeneticsMod.plants().plantForSeed(seedId).orElseThrow().id());
            var analyzed = CropItems.analyzedSeedCopy(source);
            assertTrue(analyzed.is(CropItems.GENETIC_SEED.get()));
            assertEquals(Genome.basic(species), analyzed.get(CropComponents.GENOME.get()));
            assertEquals(seedId, analyzed.get(CropComponents.ORIGINAL_SEED.get()));
            assertTrue(CropItems.isAnalyzed(analyzed));
            assertEquals(2, analyzed.getCount());
            assertEquals(2, source.getCount());
            assertFalse(CropItems.hasGenome(source));
            assertEquals(item, CropItems.recoverOriginalSeed(analyzed).orElseThrow().getItem());
        }
    }

    @Test
    void pamHarvestUsesSharedMultiplierAndOneStackPerProductLimit() {
        for (String crop : List.of("bean", "agave")) {
            var plant = plants.get("pamhc2crops:" + crop + "_plant");
            var genome = new Genome(plant.id(), 10, 10, 10);
            assertTrue(CropHarvest.products(plant, genome, RandomSource.create(123), 0).isEmpty());
            var drops = CropHarvest.products(plant, genome, RandomSource.create(123), 64);
            assertFalse(drops.isEmpty());
            assertEquals(drops.size(), drops.stream().map(ItemStack::getItem).distinct().count());
            assertTrue(drops.stream().allMatch(s -> s.getCount() > 0 && s.getCount() <= Math.min(64, s.getMaxStackSize())));
        }
    }

    @Test
    void pamSpeciesCannotBypassNewSpeciesAndMixedParentGeneCaps() {
        var foreignParents = List.of(new Genome("minecraft:carrot_plant", 10,10,10),
                new Genome("minecraft:potato_plant", 10,10,10));
        assertEquals(new Genome("pamhc2crops:agave_plant",4,4,4), SpeciesGeneLimits.apply(
                new Genome("pamhc2crops:agave_plant",10,10,10), foreignParents));
        var mixed = List.of(new Genome("pamhc2crops:bean_plant",5,5,5),
                new Genome("minecraft:carrot_plant",10,10,10));
        assertEquals(new Genome("pamhc2crops:bean_plant",5,5,5), SpeciesGeneLimits.apply(
                new Genome("pamhc2crops:bean_plant",10,10,10), mixed));
    }
}
