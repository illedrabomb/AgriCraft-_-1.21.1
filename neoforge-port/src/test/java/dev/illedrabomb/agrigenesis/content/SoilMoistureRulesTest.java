package dev.illedrabomb.agrigenesis.content;
import dev.illedrabomb.agrigenesis.data.SoilChemistryRule.*;
import net.minecraft.world.level.block.Blocks;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class SoilMoistureRulesTest {
    private SoilChemistryAccess.Sample sample(Humidity h){return new SoilChemistryAccess.Sample(h,Acidity.NEUTRAL,Nutrients.LOW);}
    @Test void placingSticksOnOldWateryOrFloodedFarmlandResetsOnlyHumidity(){
        for(var h:new Humidity[]{Humidity.WATERY,Humidity.FLOODED}){
            var old=sample(h);var next=SoilMoistureRules.normalize(Blocks.FARMLAND.defaultBlockState(),true,old);
            assertEquals(sample(Humidity.WET),next);
            assertEquals(old,SoilMoistureRules.normalize(Blocks.FARMLAND.defaultBlockState(),false,old));
        }
        assertEquals(sample(Humidity.DRY),SoilMoistureRules.normalize(Blocks.FARMLAND.defaultBlockState(),true,sample(Humidity.DRY)));
    }
    @Test void waterAndRainCannotMakeAnEmptyBasinWateryOrAFullBasinDry(){
        for(var h:Humidity.values()){
            assertEquals(sample(Humidity.DRY),SoilMoistureRules.normalize(CropBlocks.WATER_PAD.get().defaultBlockState(),true,sample(h)));
            assertEquals(sample(Humidity.DAMP),SoilMoistureRules.normalize(CropBlocks.STRAW_PAD.get().defaultBlockState(),true,sample(h)));
            assertEquals(sample(Humidity.WATERY),SoilMoistureRules.normalize(CropBlocks.FILLED_WATER_PAD.get().defaultBlockState(),true,sample(h)));
        }
    }
    @Test void otherSoilsKeepTheirDeclaredChemistryAndRepeatedReadsAreIdempotent(){
        var old=sample(Humidity.FLOODED);
        assertEquals(sample(Humidity.WET),SoilMoistureRules.normalize(Blocks.DIRT.defaultBlockState(),true,old));
        assertEquals(old,SoilMoistureRules.normalize(Blocks.CLAY.defaultBlockState(),true,old));
        assertSame(old,SoilMoistureRules.normalize(Blocks.MUD.defaultBlockState(),true,old));
        var first=SoilMoistureRules.normalize(Blocks.FARMLAND.defaultBlockState(),true,old);
        assertSame(first,SoilMoistureRules.normalize(Blocks.FARMLAND.defaultBlockState(),true,first));
    }
}
