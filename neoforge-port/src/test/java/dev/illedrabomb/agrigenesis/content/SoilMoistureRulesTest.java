package dev.illedrabomb.agrigenesis.content;
import dev.illedrabomb.agrigenesis.data.SoilChemistryRule.*;
import net.minecraft.world.level.block.Blocks;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class SoilMoistureRulesTest {
    private SoilChemistryAccess.Sample sample(Humidity h){return new SoilChemistryAccess.Sample(h,Acidity.NEUTRAL,Nutrients.LOW);}
    @Test void farmlandTracksVanillaMoistureWithOrWithoutSticks(){
        var property=net.minecraft.world.level.block.FarmBlock.MOISTURE;
        for(int moisture=0;moisture<=7;moisture++){
            var expected=moisture==0?Humidity.DRY:moisture==7?Humidity.WET:Humidity.DAMP;
            var soil=Blocks.FARMLAND.defaultBlockState().setValue(property,moisture);
            for(var h:Humidity.values())
                for(boolean sticks:new boolean[]{false,true})
                    assertEquals(sample(expected),SoilMoistureRules.normalize(soil,sticks,sample(h)));
        }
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
