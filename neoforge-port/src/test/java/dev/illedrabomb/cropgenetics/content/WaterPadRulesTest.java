package dev.illedrabomb.cropgenetics.content;

import com.google.gson.JsonParser;
import dev.illedrabomb.cropgenetics.data.SoilChemistryRule;
import dev.illedrabomb.cropgenetics.data.SoilOverrideSavedData;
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
        var dry=new SoilChemistryAccess.Sample(SoilChemistryRule.Humidity.DAMP,wet.acidity(),wet.nutrients());
        assertEquals(new SoilChemistryAccess.Sample(SoilChemistryRule.Humidity.DAMP,old.acidity(),old.nutrients()),
                WaterPadRules.afterTransfer(result,dry));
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
        try(var stream=loader.getResourceAsStream("data/cropgenetics/tags/block/farmland_soils.json")) {
            var json=JsonParser.parseReader(new InputStreamReader(stream,StandardCharsets.UTF_8)).getAsJsonObject();
            assertEquals(3,json.getAsJsonArray("values").size());
            assertEquals("minecraft:farmland",json.getAsJsonArray("values").get(0).getAsString());
            assertEquals("cropgenetics:water_pad",json.getAsJsonArray("values").get(1).getAsString());
            assertEquals("cropgenetics:filled_water_pad",json.getAsJsonArray("values").get(2).getAsString());
        }
        for(String name:List.of("water_pad","filled_water_pad")) try(var stream=loader.getResourceAsStream("data/cropgenetics/loot_table/blocks/"+name+".json")) {
            var json=JsonParser.parseReader(new InputStreamReader(stream,StandardCharsets.UTF_8)).getAsJsonObject();
            var pools=json.getAsJsonArray("pools");assertEquals(1,pools.size());
            assertEquals("minecraft:dirt",pools.get(0).getAsJsonObject().getAsJsonArray("entries").get(0).getAsJsonObject().get("name").getAsString());
        }
    }
}
