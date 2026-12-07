package dev.illedrabomb.cropgenetics.addon.pam;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.illedrabomb.cropgenetics.CropGeneticsMod;
import dev.illedrabomb.cropgenetics.content.CropComponents;
import dev.illedrabomb.cropgenetics.content.CropItems;
import dev.illedrabomb.cropgenetics.data.*;
import dev.illedrabomb.cropgenetics.genetics.Genome;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;
import java.util.zip.ZipFile;

import static org.junit.jupiter.api.Assertions.*;

/** Complete installed Pam Crops 1.0.9 registry, not two representative crops. */
class PamCatalogContractTest {
    private static final Path RESOURCES = Path.of(System.getProperty("cropgenetics.test.pamResources"));
    private static final Path DATA = RESOURCES.resolve("data/cropgenetics/cropgenetics");
    private AgriPlantsRegistry.Snapshot previous;
    private Map<String, PlantDefinition> plants;
    private Map<String, PlantDefinition> explicit;
    private List<CropReloadReport.Entry> diagnostics;

    @BeforeEach void loadCatalog() throws Exception {
        previous = CropGeneticsMod.plants().snapshot();
        explicit = new HashMap<>();
        for (Path file : jsonFiles(DATA.resolve("plants"))) {
            PlantDefinition plant = AgriPlantsParser.plant(read(file));
            assertNull(explicit.put(plant.id(), plant), "Duplicate species: " + file);
        }
        assertEquals(37, explicit.size());
        plants = new HashMap<>(explicit);
        diagnostics = new ArrayList<>();
        Set<String> seeds = explicit.values().stream().flatMap(p -> p.seedItems().stream()).collect(Collectors.toSet());
        Set<String> produce = explicit.values().stream().flatMap(p -> p.harvestProducts().stream())
                .map(PlantDefinition.HarvestProduct::itemId).collect(Collectors.toSet());
        PamCropAutoDiscovery.addMissing(plants, explicit.keySet(), seeds, produce, diagnostics,
                PamAutoDiscoverySettings.parse(read(DATA.resolve("pam_auto_discovery.json"))));
        CropGeneticsMod.plants().replaceAll(plants, Map.of(), CropReloadReport.empty());
    }

    @AfterEach void restoreCatalog() {
        dev.illedrabomb.cropgenetics.content.SeedBrowserCatalog.update(null);
        if (previous != null) CropGeneticsMod.plants().replaceAll(
                previous.plants(), previous.mutations(), previous.report());
    }

    @Test void allRegisteredSeedProducePairsAreUnambiguousAndExplicitRulesWin() {
        Set<String> seeds = BuiltInRegistries.ITEM.keySet().stream()
                .filter(id -> id.getNamespace().equals("pamhc2crops") && id.getPath().endsWith("seeditem"))
                .map(ResourceLocation::toString).collect(Collectors.toSet());
        assertEquals(97, seeds.size(), "Update the source audit for a new Pam version");
        assertEquals(97, plants.size());
        assertTrue(CropGeneticsMod.plants().ambiguousSeedItems().isEmpty());
        for (String seed : seeds) {
            PlantDefinition plant = CropGeneticsMod.plants().plantForSeed(seed).orElseThrow();
            assertEquals(List.of(), PlantRegistryValidator.errors(plant), plant.id());
            String produce = seed.substring(0, seed.length() - "seeditem".length()) + "item";
            assertTrue(plant.harvestProducts().stream().anyMatch(p -> p.itemId().equals(produce)), seed);
        }
        explicit.forEach((id, plant) -> assertSame(plant, plants.get(id)));
        assertEquals(60, plants.size() - explicit.size());
        assertFalse(diagnostics.stream().anyMatch(d -> d.status() == CropReloadReport.Status.CONFLICT));
    }

    @Test void everyCropSupportsStackAnalysisAndKeepsGeneticIdentityOnReanalysis() {
        for (PlantDefinition plant : plants.values()) {
            String seed = plant.seedItems().getFirst();
            ItemStack source = new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.parse(seed)), 64);
            ItemStack analyzed = CropItems.analyzedSeedCopy(source);
            assertTrue(analyzed.is(CropItems.GENETIC_SEED.get()), seed);
            assertEquals(64, analyzed.getCount(), seed);
            assertEquals(Genome.basic(plant.id()), analyzed.get(CropComponents.GENOME.get()));
            assertEquals(seed, analyzed.get(CropComponents.ORIGINAL_SEED.get()));
            assertTrue(CropItems.isAnalyzed(analyzed));
            assertEquals(64, source.getCount());
            assertFalse(CropItems.hasGenome(source));
            assertEquals(source.getItem(), CropItems.recoverOriginalSeed(analyzed).orElseThrow().getItem());
            analyzed.set(CropComponents.GENOME.get(), new Genome(plant.id(), 2, 5, 8));
            analyzed.set(DataComponents.CUSTOM_NAME, Component.literal("Pam regression"));
            ItemStack again = CropItems.analyzedSeedCopy(analyzed);
            assertTrue(ItemStack.isSameItemSameComponents(analyzed, again), seed);
            assertEquals(analyzed.getCount(), again.getCount());
        }
    }

    @Test void allPublishedMutationsResolveWithCurrentVanillaCatalog() throws Exception {
        Map<String, PlantDefinition> combined = new HashMap<>(plants);
        Path coreData = Path.of(System.getProperty("cropgenetics.test.coreResources"))
                .resolve("data/cropgenetics/cropgenetics");
        for (Path file : jsonFiles(coreData.resolve("plants"))) {
            PlantDefinition plant = AgriPlantsParser.plant(read(file));
            assertNull(combined.put(plant.id(), plant));
        }
        Map<String, MutationDefinition> mutations = new HashMap<>();
        List<Path> pamRecipes = jsonFiles(DATA.resolve("mutations"));
        assertEquals(33, pamRecipes.size());
        for (Path file : pamRecipes) mutations.put("pam/" + file.getFileName(), AgriPlantsParser.mutation(read(file)));
        for (Path file : jsonFiles(coreData.resolve("mutations")))
            mutations.put("vanilla/" + file.getFileName(), AgriPlantsParser.mutation(read(file)));
        AgriPlantsRegistry registry = new AgriPlantsRegistry();
        registry.replaceAll(combined, mutations, CropReloadReport.empty());
        assertEquals(139, registry.plants().size());
        assertEquals(71, registry.mutations().size());
        assertTrue(registry.ambiguousSeedItems().isEmpty());
        var publicRules = PlantConditionsView.from(registry.snapshot());
        dev.illedrabomb.cropgenetics.content.SeedBrowserCatalog.update(publicRules);
        var displayed = dev.illedrabomb.cropgenetics.content.SeedBrowserCatalog.seeds(publicRules);
        assertEquals(139, displayed.size(), "Creative/JEI must include active addon species");
        var rice = displayed.stream().filter(s -> s.get(CropComponents.GENOME.get()).plantId()
                .equals("pamhc2crops:rice_plant")).findFirst().orElseThrow();
        assertEquals("pamhc2crops:riceseeditem", rice.get(CropComponents.ORIGINAL_SEED.get()));
        for (var entry : publicRules.plants()) if (entry.plantId().startsWith("pamhc2crops:")) {
            assertEquals(entry.seedItems().getFirst(), dev.illedrabomb.cropgenetics.content.SeedBrowserCatalog.visualSource(
                    entry.plantId(), entry.seedItems().getFirst()), entry.plantId());
        }
        var humidity = plants.get("pamhc2crops:rice_plant").requirements().soilChemistry().humidity().orElseThrow();
        assertFalse(SoilChemistryRule.matches(SoilChemistryRule.Humidity.class, SoilChemistryRule.Humidity.WET, humidity, 1));
        assertTrue(SoilChemistryRule.matches(SoilChemistryRule.Humidity.class, SoilChemistryRule.Humidity.WATERY, humidity, 1));
        assertTrue(registry.mutations().values().stream().anyMatch(m ->
                m.childPlantId().equals("pamhc2crops:rice_plant")
                        && java.util.Set.of(m.parentA(), m.parentB()).equals(java.util.Set.of(
                                "pamhc2crops:rye_plant", "minecraft:sugar_cane_plant"))));
    }

    @Test void everyGrowthFrameMatchesRealPamModelAndExistingTexture() throws Exception {
        String pamJar = Objects.requireNonNull(System.getProperty("cropgenetics.test.pamJar"), "Supply -PpamJar");
        Path visuals = RESOURCES.resolve("assets/cropgenetics_pam/cropgenetics/plant_visuals");
        assertEquals(97, jsonFiles(visuals).size());
        try (ZipFile jar = new ZipFile(pamJar)) {
            for (PlantDefinition plant : plants.values()) {
                String crop = plant.id().substring("pamhc2crops:".length()).replaceFirst("_plant$", "");
                JsonObject visual = read(visuals.resolve(crop + ".json"));
                assertEquals(plant.id(), visual.get("plant").getAsString());
                assertEquals("hash", visual.get("geometry").getAsString());
                assertEquals(8, visual.getAsJsonArray("textures").size());
                JsonObject variants = read(jar, "assets/pamhc2crops/blockstates/pam" + crop + "crop.json")
                        .getAsJsonObject("variants");
                for (int age = 0; age < 8; age++) {
                    String modelId = variants.getAsJsonObject("age=" + age).get("model").getAsString();
                    JsonObject model = read(jar, asset(modelId, "models/", ".json"));
                    assertEquals("block/crop", model.get("parent").getAsString());
                    String texture = model.getAsJsonObject("textures").get("crop").getAsString();
                    assertEquals(texture, visual.getAsJsonArray("textures").get(age).getAsString(), plant.id());
                    assertNotNull(jar.getEntry(asset(texture, "textures/", ".png")), texture);
                }
            }
        }
    }

    private static String asset(String id, String type, String suffix) {
        ResourceLocation key = ResourceLocation.parse(id);
        return "assets/" + key.getNamespace() + "/" + type + key.getPath() + suffix;
    }

    @Test void diagnosticsCountOnlyActiveExplicitPamSpeciesOnce() {
        var source = ResourceLocation.parse("cropgenetics:cropgenetics/plants/test.json");
        var report = new CropReloadReport(List.of(
                new CropReloadReport.Entry(CropReloadReport.Kind.PLANT, source, "pamhc2crops:bean_plant", CropReloadReport.Status.LOADED, ""),
                new CropReloadReport.Entry(CropReloadReport.Kind.PLANT, source, "pamhc2crops:bean_plant", CropReloadReport.Status.WARNING, ""),
                new CropReloadReport.Entry(CropReloadReport.Kind.PLANT, source, "minecraft:wheat_plant", CropReloadReport.Status.LOADED, ""),
                new CropReloadReport.Entry(CropReloadReport.Kind.PLANT, source, "pamhc2crops:agave_plant", CropReloadReport.Status.AUTO_DISCOVERED, ""),
                new CropReloadReport.Entry(CropReloadReport.Kind.PLANT, source, "pamhc2crops:absent_plant", CropReloadReport.Status.LOADED, ""),
                new CropReloadReport.Entry(CropReloadReport.Kind.PLANT, source, "pamhc2crops:barley_plant", CropReloadReport.Status.DISABLED, ""),
                new CropReloadReport.Entry(CropReloadReport.Kind.MUTATION, source, "pamhc2crops:rice_plant", CropReloadReport.Status.LOADED, "")));
        AgriPlantsRegistry registry = new AgriPlantsRegistry();
        registry.replaceAll(plants, Map.of(), report);
        assertEquals(1, PamDataCommands.explicitPamPlantsLoaded(registry.snapshot()));
    }

    @Test void diagnosticsIncludeCoreSuspensionAndAtomicDiscoveryFailure() {
        for (var status : List.of(CropReloadReport.Status.WARNING, CropReloadReport.Status.INVALID)) {
            var report = new CropReloadReport(List.of(new CropReloadReport.Entry(
                    CropReloadReport.Kind.PLANT, ResourceLocation.parse("cropgenetics:auto_addons/cropgenetics_pam"),
                    "", status, "core rejected discovery before addon diagnostics")));
            var registry = new AgriPlantsRegistry();
            registry.replaceAll(Map.of(), Map.of(), report);
            assertTrue(PamDataCommands.discoverySuspended(registry.snapshot()), status.toString());
        }
        for (String source : List.of("cropgenetics:auto_addons/other_addon",
                "othermod:auto_addons/cropgenetics_pam")) {
            var registry = new AgriPlantsRegistry();
            registry.replaceAll(Map.of(), Map.of(), new CropReloadReport(List.of(new CropReloadReport.Entry(
                    CropReloadReport.Kind.PLANT, ResourceLocation.parse(source), "", CropReloadReport.Status.INVALID, ""))));
            assertFalse(PamDataCommands.discoverySuspended(registry.snapshot()), source);
        }
        var registry = new AgriPlantsRegistry();
        registry.replaceAll(Map.of(), Map.of(), new CropReloadReport(List.of(new CropReloadReport.Entry(
                CropReloadReport.Kind.PLANT, ResourceLocation.parse("cropgenetics:cropgenetics/pam_auto_discovery.json"),
                "", CropReloadReport.Status.INVALID, ""))));
        assertTrue(PamDataCommands.discoverySuspended(registry.snapshot()));
        assertFalse(PamDataCommands.discoverySuspended(new AgriPlantsRegistry().snapshot()));
    }
    private static JsonObject read(ZipFile jar, String path) throws Exception {
        var entry = Objects.requireNonNull(jar.getEntry(path), path);
        try (var stream = jar.getInputStream(entry)) {
            return JsonParser.parseString(new String(stream.readAllBytes(), StandardCharsets.UTF_8)).getAsJsonObject();
        }
    }
    private static JsonObject read(Path path) throws Exception {
        return JsonParser.parseString(Files.readString(path)).getAsJsonObject();
    }
    private static List<Path> jsonFiles(Path path) throws Exception {
        try (var files = Files.list(path)) {
            return files.filter(p -> p.toString().endsWith(".json")).sorted().toList();
        }
    }
}
