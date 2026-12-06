package dev.illedrabomb.cropgenetics.content;

import com.google.gson.JsonParser;
import dev.illedrabomb.cropgenetics.CropGeneticsMod;
import dev.illedrabomb.cropgenetics.data.AgriPlantsParser;
import dev.illedrabomb.cropgenetics.data.AgriPlantsRegistry;
import dev.illedrabomb.cropgenetics.data.CropReloadReport;
import dev.illedrabomb.cropgenetics.genetics.Genome;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AnalyzedSeedNormalizationTest {
    private AgriPlantsRegistry.Snapshot previous;

    @BeforeEach
    void registerCarrot() throws Exception {
        previous = CropGeneticsMod.plants().snapshot();
        try (var stream = getClass().getClassLoader().getResourceAsStream(
                "data/cropgenetics/cropgenetics/plants/carrot.json")) {
            assertNotNull(stream);
            var plant = AgriPlantsParser.plant(JsonParser.parseReader(
                    new InputStreamReader(stream, StandardCharsets.UTF_8)).getAsJsonObject());
            CropGeneticsMod.plants().replaceAll(Map.of(plant.id(), plant),
                    Map.of(), CropReloadReport.empty());
        }
    }

    @AfterEach
    void restoreRegistry() {
        CropGeneticsMod.plants().replaceAll(previous.plants(), previous.mutations(), previous.report());
    }

    @Test
    void ordinaryCarrotBecomesNonEdibleSeedAndStacksWithEquivalentAnalyzedHarvestSeed() {
        ItemStack input = new ItemStack(Items.CARROT, 6);
        ItemStack normalized = CropItems.analyzedSeedCopy(input);
        assertTrue(normalized.is(CropItems.GENETIC_SEED.get()));
        assertEquals(6, normalized.getCount());
        assertNull(normalized.get(DataComponents.FOOD));
        assertEquals("minecraft:carrot", normalized.get(CropComponents.ORIGINAL_SEED.get()));
        assertTrue(CropItems.isAnalyzed(normalized));
        ItemStack harvestSeed = CropItems.seedWithGenome(Genome.basic("minecraft:carrot_plant"));
        CropItems.markAnalyzed(harvestSeed);
        assertTrue(ItemStack.isSameItemSameComponents(harvestSeed, normalized));
        assertTrue(input.is(Items.CARROT));
        assertEquals(6, input.getCount());
        assertFalse(CropItems.hasGenome(input));
        assertNotNull(input.get(DataComponents.FOOD));
    }

    @Test
    void legacyAnalyzedOrdinaryCarrotKeepsExactGenesAndOrigin() {
        ItemStack legacy = new ItemStack(Items.CARROT);
        Genome genome = new Genome("minecraft:carrot_plant", 3, 9, 5);
        legacy.set(CropComponents.GENOME.get(), genome);
        legacy.set(CropComponents.ANALYZED.get(), true);
        legacy.set(CropComponents.ORIGINAL_SEED.get(), "minecraft:carrot");
        ItemStack normalized = CropItems.analyzedSeedCopy(legacy);
        assertTrue(normalized.is(CropItems.GENETIC_SEED.get()));
        assertEquals(genome, normalized.get(CropComponents.GENOME.get()));
        assertEquals("minecraft:carrot", normalized.get(CropComponents.ORIGINAL_SEED.get()));
        assertTrue(CropItems.isAnalyzed(normalized));
        assertTrue(legacy.is(Items.CARROT));
    }

    @Test
    void customComponentsOnLegacySeedBlockLossyConversion() {
        ItemStack legacy = new ItemStack(Items.CARROT);
        legacy.set(CropComponents.GENOME.get(), Genome.basic("minecraft:carrot_plant"));
        legacy.set(CropComponents.ANALYZED.get(), true);
        legacy.set(DataComponents.CUSTOM_NAME, Component.literal("keep this"));
        ItemStack result = CropItems.analyzedSeedCopy(legacy);
        assertTrue(ItemStack.isSameItemSameComponents(legacy, result));
        assertTrue(result.is(Items.CARROT));
    }

    @Test
    void customizedUnanalyzedAndUnsupportedItemsStayUntouched() {
        ItemStack custom = new ItemStack(Items.CARROT, 3);
        custom.set(DataComponents.CUSTOM_NAME, Component.literal("unique carrot"));
        ItemStack result = CropItems.analyzedSeedCopy(custom);
        assertTrue(ItemStack.isSameItemSameComponents(custom, result));
        assertEquals(3, result.getCount());
        assertFalse(CropItems.hasGenome(result));
        ItemStack unrelated = new ItemStack(Items.STICK, 2);
        assertTrue(ItemStack.isSameItemSameComponents(unrelated, CropItems.analyzedSeedCopy(unrelated)));
        assertTrue(CropItems.analyzedSeedCopy(ItemStack.EMPTY).isEmpty());
    }

    @Test
    void geneticSeedKeepsExternalComponentsAndIsNeverRegenerated() {
        ItemStack seed = CropItems.seedWithGenome(new Genome("minecraft:carrot_plant", 2, 8, 4));
        seed.set(DataComponents.CUSTOM_NAME, Component.literal("special seed"));
        ItemStack expected = seed.copy();
        expected.set(CropComponents.ANALYZED.get(), true);
        ItemStack result = CropItems.analyzedSeedCopy(seed);
        assertTrue(ItemStack.isSameItemSameComponents(expected, result));
        assertFalse(CropItems.isAnalyzed(seed));
        assertTrue(ItemStack.isSameItemSameComponents(result, CropItems.analyzedSeedCopy(result)));
    }

    @Test
    void missingOriginMatchesObservedCarrotPairAfterReanalysisWithoutChangingInput() {
        ItemStack old = new ItemStack(CropItems.GENETIC_SEED.get());
        old.set(CropComponents.GENOME.get(), Genome.basic("minecraft:carrot_plant"));
        old.set(CropComponents.ANALYZED.get(), true);
        ItemStack ordinary = CropItems.analyzedSeedCopy(new ItemStack(Items.CARROT, 3));
        ItemStack repaired = CropItems.analyzedSeedCopy(old);
        assertTrue(ItemStack.isSameItemSameComponents(ordinary, repaired));
        assertEquals(1, repaired.getCount());
        assertEquals(3, ordinary.getCount());
        assertFalse(old.has(CropComponents.ORIGINAL_SEED.get()));
        assertTrue(ItemStack.isSameItemSameComponents(repaired, CropItems.analyzedSeedCopy(repaired)));
    }

    @Test
    void completingMissingOriginKeepsGenesCountAndForeignComponents() {
        ItemStack seed = new ItemStack(CropItems.GENETIC_SEED.get(), 9);
        seed.set(CropComponents.GENOME.get(), new Genome("minecraft:carrot_plant", 3, 9, 5));
        seed.set(DataComponents.CUSTOM_NAME, Component.literal("Do not erase"));
        ItemStack expected = seed.copy();
        expected.set(CropComponents.ANALYZED.get(), true);
        expected.set(CropComponents.ORIGINAL_SEED.get(), "minecraft:carrot");
        ItemStack repaired = CropItems.analyzedSeedCopy(seed);
        assertTrue(ItemStack.isSameItemSameComponents(expected, repaired));
        assertEquals(9, repaired.getCount());
        assertFalse(seed.has(CropComponents.ORIGINAL_SEED.get()));
        assertFalse(CropItems.isAnalyzed(seed));
    }

    @Test
    void recordedOriginAndUnknownSpeciesAreNotGuessedOrOverwritten() {
        ItemStack known = CropItems.seedWithGenome(Genome.basic("minecraft:carrot_plant"));
        known.set(CropComponents.ORIGINAL_SEED.get(), "oldmod:historical_carrot_seed");
        assertEquals("oldmod:historical_carrot_seed", CropItems.analyzedSeedCopy(known)
                .get(CropComponents.ORIGINAL_SEED.get()));
        ItemStack unknown = new ItemStack(CropItems.GENETIC_SEED.get());
        unknown.set(CropComponents.GENOME.get(), Genome.basic("removedmod:unknown_plant"));
        assertFalse(CropItems.analyzedSeedCopy(unknown).has(CropComponents.ORIGINAL_SEED.get()));
    }

    @Test
    void multipleSourceItemsDoNotInventAnOrigin() throws Exception {
        try (var stream = getClass().getClassLoader().getResourceAsStream(
                "data/cropgenetics/cropgenetics/plants/carrot.json")) {
            var json = JsonParser.parseReader(new InputStreamReader(stream, StandardCharsets.UTF_8)).getAsJsonObject();
            var second = new com.google.gson.JsonObject();
            second.addProperty("type", "item");
            second.addProperty("object", "minecraft:potato");
            second.addProperty("useTag", false);
            json.getAsJsonArray("seed_items").add(second);
            var plant = AgriPlantsParser.plant(json);
            CropGeneticsMod.plants().replaceAll(Map.of(plant.id(), plant), Map.of(), CropReloadReport.empty());
            ItemStack seed = new ItemStack(CropItems.GENETIC_SEED.get());
            seed.set(CropComponents.GENOME.get(), Genome.basic(plant.id()));
            assertFalse(CropItems.analyzedSeedCopy(seed).has(CropComponents.ORIGINAL_SEED.get()));
        }
    }
}
