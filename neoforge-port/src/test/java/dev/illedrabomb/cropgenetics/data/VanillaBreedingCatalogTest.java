package dev.illedrabomb.cropgenetics.data;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.illedrabomb.cropgenetics.content.SeedSpeciesCatalog;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.*;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Items;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VanillaBreedingCatalogTest {
    private final Map<String,PlantDefinition> plants = new HashMap<>();
    private final Map<String,MutationDefinition> mutations = new HashMap<>();
    private static String stem(String id) { return id.substring(id.indexOf(':')+1).replace("_plant","").replace("beet_root","beetroot"); }
    private JsonObject read(String path) throws Exception {
        try(var stream=getClass().getClassLoader().getResourceAsStream(path)) {
            assertNotNull(stream,path);
            return JsonParser.parseReader(new InputStreamReader(stream,StandardCharsets.UTF_8)).getAsJsonObject();
        }
    }
    @BeforeEach void load() throws Exception {
        String root="data/cropgenetics/cropgenetics/";
        for(String id:SeedSpeciesCatalog.DEFAULT_SPECIES) {
            var plant=AgriPlantsParser.plant(read(root+"plants/"+stem(id)+".json"));
            assertEquals(id,plant.id());
            assertEquals(List.of(),PlantRegistryValidator.errors(plant),id);
            plants.put(id,plant);
            if(getClass().getClassLoader().getResource(root+"mutations/"+stem(id)+".json")!=null) {
                var mutation=AgriPlantsParser.mutation(read(root+"mutations/"+stem(id)+".json"));
                mutations.put(id,mutation);
            }
        }
    }
    private Set<String> reachable(Set<String> start) {
        Set<String> result=new HashSet<>(start);
        boolean changed;
        do {
            changed=false;
            for(var m:mutations.values()) {
                if(m.chance()>0 && result.contains(m.parentA()) && result.contains(m.parentB()))
                    changed|=result.add(m.childPlantId());
            }
        } while(changed);
        return result;
    }
    @Test void threeOriginalStartsReachEveryOverworldCropAndFlowerWithoutCyclesBlockingProgress() {
        var reached=reachable(Set.of("minecraft:wheat_plant","minecraft:potato_plant","minecraft:beet_root_plant"));
        var expected=new HashSet<>(plants.keySet());
        expected.removeAll(Set.of("minecraft:nether_wart_plant","minecraft:crimson_fungus_plant",
                "minecraft:warped_fungus_plant","minecraft:chorus_flower_plant"));
        assertEquals(38,expected.size());
        assertEquals(expected,reached);
        var withNether=new HashSet<>(reached);withNether.add("minecraft:nether_wart_plant");
        assertEquals(plants.keySet(),reachable(withNether));
        assertEquals(List.of("minecraft:the_end"),mutations.get("minecraft:chorus_flower_plant").allowedDimensions());
        assertEquals(List.of("minecraft:the_end"),plants.get("minecraft:chorus_flower_plant").requirements().allowedDimensions());
    }
    @Test void all27OriginalRecipesKeepExactParentsAndChanceWithOnlyExplicitSugarcaneAlias() throws Exception {
        try(var stream=getClass().getClassLoader().getResourceAsStream("vanilla-original-recipes.json")) {
            assertNotNull(stream);
            var originals=JsonParser.parseReader(new InputStreamReader(stream,StandardCharsets.UTF_8)).getAsJsonArray();
            assertEquals(27,originals.size());
            for(var e:originals) {
                var d=e.getAsJsonObject();
                var m=mutations.get(alias(d.get("child").getAsString()));
                assertNotNull(m);
                assertEquals(alias(d.get("parent1").getAsString()),m.parentA());
                assertEquals(alias(d.get("parent2").getAsString()),m.parentB());
                assertEquals(d.get("chance").getAsDouble(),m.chance());
            }
        }
    }
    @Test void registryAcceptsAllReferencesAndEveryVanillaCropSeedHasAnUnambiguousSpecies() {
        var registry=new AgriPlantsRegistry();registry.replaceAll(plants,mutations,CropReloadReport.empty());
        assertEquals(42,registry.snapshot().plants().size());
        assertEquals(38,registry.snapshot().mutations().size());
        for(var item:List.of(Items.WHEAT_SEEDS,Items.BEETROOT_SEEDS,Items.MELON_SEEDS,
                Items.PUMPKIN_SEEDS,Items.TORCHFLOWER_SEEDS,Items.PITCHER_POD)) {
            assertTrue(registry.plantForSeed(BuiltInRegistries.ITEM.getKey(item).toString()).isPresent(),item.toString());
        }
        assertTrue(registry.snapshot().ambiguousSeedItems().isEmpty());
    }
    @Test void allNonWoodyVanillaFlowersHaveSpeciesAndVisualFrames() throws Exception {
        var flowers=List.of("dandelion","poppy","blue_orchid","allium","azure_bluet","red_tulip",
                "orange_tulip","white_tulip","pink_tulip","oxeye_daisy","cornflower","lily_of_the_valley",
                "wither_rose","sunflower","lilac","rose_bush","peony","torchflower","pitcher_plant",
                "pink_petals","spore_blossom","chorus_flower");
        var products=plants.values().stream().flatMap(p->p.harvestProducts().stream())
                .map(PlantDefinition.HarvestProduct::itemId).collect(java.util.stream.Collectors.toSet());
        for(String flower:flowers) assertTrue(products.contains("minecraft:"+flower),flower);
        for(var p:plants.values()) {
            var visual=read("assets/cropgenetics/cropgenetics/plant_visuals/"+stem(p.id())+".json");
            var frames=visual.has("textures")?visual.getAsJsonArray("textures"):visual.getAsJsonArray("stages");
            assertEquals(p.stages().size(),frames.size(),p.id());
        }
    }
    private static String alias(String id) { return id.equals("minecraft:sugarcane_plant")?"minecraft:sugar_cane_plant":id; }
}
