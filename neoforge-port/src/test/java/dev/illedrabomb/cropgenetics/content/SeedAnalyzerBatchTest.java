package dev.illedrabomb.cropgenetics.content;

import com.google.gson.JsonParser;
import dev.illedrabomb.cropgenetics.CropGeneticsMod;
import dev.illedrabomb.cropgenetics.data.*;
import dev.illedrabomb.cropgenetics.genetics.Genome;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class SeedAnalyzerBatchTest {
    private AgriPlantsRegistry.Snapshot previous;

    @BeforeEach void registerCarrot() throws Exception {
        previous = CropGeneticsMod.plants().snapshot();
        try (var stream = getClass().getClassLoader().getResourceAsStream(
                "data/cropgenetics/cropgenetics/plants/carrot.json")) {
            var plant = AgriPlantsParser.plant(JsonParser.parseReader(
                    new InputStreamReader(stream, StandardCharsets.UTF_8)).getAsJsonObject());
            CropGeneticsMod.plants().replaceAll(Map.of(plant.id(), plant), Map.of(), CropReloadReport.empty());
        }
    }
    @AfterEach void restore() {
        CropGeneticsMod.plants().replaceAll(previous.plants(), previous.mutations(), previous.report());
    }

    /** Exercise actual Vanilla Slot splitting while the stored item changes type. */
    @Test void cursorInsertionOf65OrdinarySeedsStores64AndReturnsOneUnchangedSeed() {
        SimpleContainer storage = new SimpleContainer(9) {
            @Override public void setItem(int slot, ItemStack stack) {
                super.setItem(slot, slot == 0 ? CropItems.analyzedSeedCopy(stack) : stack);
            }
        };
        Slot slot = new Slot(storage, 0, 0, 0) {
            @Override public int getMaxStackSize() { return SeedAnalyzerCapacity.forSlot(0); }
        };
        ItemStack cursor = new ItemStack(Items.CARROT, 65);
        ItemStack remainder = slot.safeInsert(cursor);
        assertEquals(1, remainder.getCount());
        assertTrue(remainder.is(Items.CARROT));
        assertFalse(CropItems.hasGenome(remainder));
        assertEquals(64, storage.getItem(0).getCount());
        assertTrue(storage.getItem(0).is(CropItems.GENETIC_SEED.get()));
        assertTrue(CropItems.isAnalyzed(storage.getItem(0)));
        assertEquals(Genome.basic("minecraft:carrot_plant"), storage.getItem(0).get(CropComponents.GENOME.get()));
        assertEquals(65, remainder.getCount() + storage.getItem(0).getCount());
    }

    @Test void journalRemainsSingleEvenWhenAnExternalComponentRaisesItsItemLimit() {
        var storage = analyzer();
        var journals = new ItemStack(CropItems.SEED_JOURNAL.get(), 8);
        journals.set(DataComponents.MAX_STACK_SIZE, 64);
        Slot slot = new Slot(storage, 1, 0, 0) {
            @Override public int getMaxStackSize() { return SeedAnalyzerCapacity.forSlot(1); }
        };
        assertEquals(7, slot.safeInsert(journals).getCount());
        assertEquals(1, storage.getItem(1).getCount());
    }

    @Test void storedGeneticBatchSurvivesPersistenceAndRemovalWithAllComponents() {
        var storage = analyzer();
        ItemStack seed = CropItems.seedWithGenome(new Genome("minecraft:carrot_plant", 2,7,9));
        seed.setCount(64);
        seed.set(DataComponents.CUSTOM_NAME, net.minecraft.network.chat.Component.literal("Keep all 64"));
        CropItems.markAnalyzed(seed);
        storage.setItem(0, seed);
        var registries = RegistryAccess.fromRegistryOfRegistries(BuiltInRegistries.REGISTRY);
        var saved = storage.saveWithFullMetadata(registries);
        var restored = analyzer();
        restored.loadWithComponents(saved, registries);
        assertEquals(64, restored.getItem(0).getCount());
        assertTrue(ItemStack.isSameItemSameComponents(seed, restored.getItem(0)));
        var taken = restored.removeItem(0, 64);
        assertEquals(64, taken.getCount());
        assertTrue(restored.getItem(0).isEmpty());
        assertEquals(64, seed.getCount());
    }

    @Test void unlikeGeneticStacksCannotMergeThroughVanillaSlotInsertion() {
        var storage = analyzer();
        var first = CropItems.seedWithGenome(new Genome("minecraft:carrot_plant",1,1,1));
        first.setCount(32);
        var other = CropItems.seedWithGenome(new Genome("minecraft:carrot_plant",1,2,1));
        other.setCount(16);
        storage.setItem(0, first);
        var slot = new Slot(storage, 0,0,0) {
            @Override public int getMaxStackSize() { return SeedAnalyzerCapacity.forSlot(0); }
        };
        assertEquals(16, slot.safeInsert(other).getCount());
        assertEquals(32, storage.getItem(0).getCount());
    }

    private SeedAnalyzerBlockEntity analyzer() {
        return new SeedAnalyzerBlockEntity(BlockPos.ZERO, CropBlocks.SEED_ANALYZER.get().defaultBlockState());
    }
}
