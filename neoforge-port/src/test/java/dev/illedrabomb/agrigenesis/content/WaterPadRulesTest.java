package dev.illedrabomb.agrigenesis.content;

import com.google.gson.JsonParser;
import dev.illedrabomb.agrigenesis.data.SoilChemistryRule;
import dev.illedrabomb.agrigenesis.data.SoilOverrideSavedData;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class WaterPadRulesTest {
    @Test void basinHumidityRejectsOrdinaryPlantsOnDryOrWateryButAllowsSpecialists() {
        var ordinary = java.util.Optional.<SoilChemistryRule.Condition>empty();
        var dry = SoilChemistryRule.Humidity.DRY;
        var damp = SoilChemistryRule.Humidity.DAMP;
        var water = SoilChemistryRule.Humidity.WATERY;
        assertFalse(WaterPadRules.allowsHumidity(dry, ordinary, 1));
        assertTrue(WaterPadRules.allowsHumidity(damp, ordinary, 1));
        assertFalse(WaterPadRules.allowsHumidity(water, ordinary, 1));
        var rice = java.util.Optional.of(new SoilChemistryRule.Condition("watery", SoilChemistryRule.Comparison.EQUAL_OR_HIGHER, 0.15));
        assertTrue(WaterPadRules.allowsHumidity(water, rice, 1));
        assertFalse(WaterPadRules.allowsHumidity(dry, rice, 1));
        var arid = java.util.Optional.of(new SoilChemistryRule.Condition("dry", SoilChemistryRule.Comparison.EQUAL));
        assertTrue(WaterPadRules.allowsHumidity(dry, arid, 1));
        assertFalse(WaterPadRules.allowsHumidity(water, arid, 1));
    }
    @Test void oneBucketTransferHasOnlyOneValidDirectionForEachState() {
        assertEquals(WaterPadRules.Action.FILL,WaterPadRules.bucketAction(false,true,false));
        assertEquals(WaterPadRules.Action.DRAIN,WaterPadRules.bucketAction(true,false,true));
        assertEquals(WaterPadRules.Action.NONE,WaterPadRules.bucketAction(true,true,false));
        assertEquals(WaterPadRules.Action.NONE,WaterPadRules.bucketAction(false,false,true));
    }
    @Test void fillingAndDrainingPreserveAcidityAndDepletedNutrients() {
        var old = new SoilChemistryAccess.Sample(SoilChemistryRule.Humidity.WET,
                SoilChemistryRule.Acidity.NEUTRAL,SoilChemistryRule.Nutrients.LOW);
        var wet = new SoilChemistryAccess.Sample(SoilChemistryRule.Humidity.WATERY,
                SoilChemistryRule.Acidity.SLIGHTLY_ACIDIC,SoilChemistryRule.Nutrients.HIGH);
        var result=WaterPadRules.afterTransfer(old,wet);
        assertEquals(SoilChemistryRule.Humidity.WATERY,result.humidity());
        assertEquals(old.acidity(),result.acidity());
        assertEquals(old.nutrients(),result.nutrients());
        var dry=new SoilChemistryAccess.Sample(SoilChemistryRule.Humidity.DRY,wet.acidity(),wet.nutrients());
        assertEquals(new SoilChemistryAccess.Sample(SoilChemistryRule.Humidity.DRY,old.acidity(),old.nutrients()),
                WaterPadRules.afterTransfer(result,dry));
    }
    @Test void strawCyclePreservesChemistry() {
        var dry = new SoilChemistryAccess.Sample(SoilChemistryRule.Humidity.DRY,
                SoilChemistryRule.Acidity.NEUTRAL, SoilChemistryRule.Nutrients.LOW);
        var damp = new SoilChemistryAccess.Sample(SoilChemistryRule.Humidity.DAMP,
                SoilChemistryRule.Acidity.SLIGHTLY_ACIDIC, SoilChemistryRule.Nutrients.HIGH);
        var filled = WaterPadRules.afterTransfer(dry,damp);
        assertEquals(SoilChemistryRule.Humidity.DAMP,filled.humidity());
        assertEquals(dry.acidity(),filled.acidity());
        assertEquals(dry.nutrients(),filled.nutrients());
        assertEquals(dry,WaterPadRules.afterTransfer(filled,dry));
    }
    @Test void cancelledOrMismatchedWorldChangeNeverPersistsOrPaysABucket() {
        var calls=new ArrayList<String>();
        assertFalse(WaterPadRules.commitTransfer(()->false,()->{calls.add("verify");return true;},
                ()->{calls.add("persist");return true;},()->calls.add("pay")));
        assertTrue(calls.isEmpty());
        assertFalse(WaterPadRules.commitTransfer(()->true,()->false,
                ()->{calls.add("persist");return true;},()->calls.add("pay")));
        assertTrue(calls.isEmpty());
    }
    @Test void successfulTransferCommitsSoilBeforeExactlyOneBucketExchange() {
        var calls=new ArrayList<String>();
        assertTrue(WaterPadRules.commitTransfer(()->{calls.add("replace");return true;},
                ()->{calls.add("verify");return true;},()->{calls.add("persist");return true;},()->calls.add("pay")));
        assertEquals(List.of("replace","verify","persist","pay"),calls);
        assertThrows(IllegalStateException.class,()->WaterPadRules.commitTransfer(()->true,()->true,()->false,()->fail("No payment on persistence failure")));
    }
    @Test void rejectedPersistenceRollsBackWithoutPayment() {
        var calls = new ArrayList<String>();
        assertFalse(WaterPadRules.commitTransfer(()->true,()->true,()->false,
                ()->fail("No material exchange"),()->{calls.add("rollback");return true;}));
        assertEquals(List.of("rollback"),calls);
        assertThrows(IllegalStateException.class,()->WaterPadRules.commitTransfer(
                ()->true,()->true,()->false,()->fail("No material exchange"),()->false));
    }
    @Test void alreadyFullOrEmptyClickCannotChangeAnyHeldStack() {
        var stack=new ItemStack(Items.WATER_BUCKET);
        assertTrue(WaterPadBlock.useBucket(stack,CropBlocks.FILLED_WATER_PAD.get().defaultBlockState(),null,
                BlockPos.ZERO,null,null).consumesAction());
        assertEquals(1,stack.getCount());
        assertTrue(stack.is(Items.WATER_BUCKET));
        var empty=new ItemStack(Items.BUCKET,16);
        assertTrue(WaterPadBlock.useBucket(empty,CropBlocks.WATER_PAD.get().defaultBlockState(),null,
                BlockPos.ZERO,null,null).consumesAction());
        assertEquals(16,empty.getCount());
    }
    @Test void preservedSoilIsBoundToTheNewPadBlockType() throws Exception {
        var constructor=SoilOverrideSavedData.class.getDeclaredConstructor();
        constructor.setAccessible(true);
        var data=constructor.newInstance();
        var sample=new SoilChemistryAccess.Sample(SoilChemistryRule.Humidity.WATERY,
                SoilChemistryRule.Acidity.NEUTRAL,SoilChemistryRule.Nutrients.LOW);
        assertTrue(data.canStore(BlockPos.ZERO));
        assertTrue(data.put(BlockPos.ZERO,CropBlocks.FILLED_WATER_PAD.get().defaultBlockState(),sample));
        assertEquals(sample,data.sample(BlockPos.ZERO,CropBlocks.FILLED_WATER_PAD.get().defaultBlockState()).orElseThrow());
        var saved=data.save(new net.minecraft.nbt.CompoundTag(),null);
        var load=SoilOverrideSavedData.class.getDeclaredMethod("load",net.minecraft.nbt.CompoundTag.class,net.minecraft.core.HolderLookup.Provider.class);
        load.setAccessible(true);
        var reloaded=(SoilOverrideSavedData)load.invoke(null,saved,null);
        assertEquals(sample,reloaded.sample(BlockPos.ZERO,CropBlocks.FILLED_WATER_PAD.get().defaultBlockState()).orElseThrow());
        assertTrue(data.sample(BlockPos.ZERO,net.minecraft.world.level.block.Blocks.DIRT.defaultBlockState()).isEmpty());
        assertEquals(0,data.size());
    }
    @Test void soilFamilyListsBothPadsAndVanillaFarmlandAndPadLootIsOnlyDirt() throws Exception {
        var loader=getClass().getClassLoader();
        try(var stream=loader.getResourceAsStream("data/agrigenesis/tags/block/farmland_soils.json")) {
            var json=JsonParser.parseReader(new InputStreamReader(stream,StandardCharsets.UTF_8)).getAsJsonObject();
            assertEquals(4,json.getAsJsonArray("values").size());
            assertEquals("minecraft:farmland",json.getAsJsonArray("values").get(0).getAsString());
            assertEquals("agrigenesis:water_pad",json.getAsJsonArray("values").get(1).getAsString());
            assertEquals("agrigenesis:filled_water_pad",json.getAsJsonArray("values").get(2).getAsString());
            assertEquals("agrigenesis:straw_pad",json.getAsJsonArray("values").get(3).getAsString());
        }
        for(String name:List.of("water_pad","filled_water_pad")) try(var stream=loader.getResourceAsStream("data/agrigenesis/loot_table/blocks/"+name+".json")) {
            var json=JsonParser.parseReader(new InputStreamReader(stream,StandardCharsets.UTF_8)).getAsJsonObject();
            var pools=json.getAsJsonArray("pools");assertEquals(1,pools.size());
            assertEquals("minecraft:dirt",pools.get(0).getAsJsonObject().getAsJsonArray("entries").get(0).getAsJsonObject().get("name").getAsString());
        }
    }
}
