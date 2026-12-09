package dev.illedrabomb.agrigenesis.content;

import dev.illedrabomb.agrigenesis.data.SoilChemistryRule.Humidity;
import dev.illedrabomb.agrigenesis.data.SoilOverrideSavedData;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/** Contained water needs a basin. Foreign soil profiles remain authoritative. */
public final class SoilMoistureRules {
    private SoilMoistureRules() {}
    public static SoilChemistryAccess.Sample normalize(BlockState soil, boolean cropSticks,
                                                       SoilChemistryAccess.Sample sample) {
        Humidity humidity = sample.humidity();
        if (WaterPadBlock.isPad(soil)) humidity = WaterPadBlock.isFilled(soil) ? Humidity.WATERY : WaterPadBlock.isStraw(soil) ? Humidity.DAMP : Humidity.DRY;
        else if (soil.is(Blocks.FARMLAND)) {
            int moisture = soil.getValue(net.minecraft.world.level.block.FarmBlock.MOISTURE);
            humidity = moisture == 0 ? Humidity.DRY : moisture == 7 ? Humidity.WET : Humidity.DAMP;
        } else if (cropSticks && (soil.is(Blocks.DIRT) || soil.is(Blocks.GRASS_BLOCK)
                || soil.is(Blocks.COARSE_DIRT) || soil.is(Blocks.ROOTED_DIRT) || soil.is(Blocks.DIRT_PATH)) && humidity.ordinal() > Humidity.WET.ordinal())
            humidity = Humidity.WET;
        return humidity == sample.humidity() ? sample
                : new SoilChemistryAccess.Sample(humidity,sample.acidity(),sample.nutrients());
    }
    /** Migrate an existing override, never create a profile or alter other values. */
    public static void persistBelowCrop(ServerLevel level, BlockPos cropPos) {
        BlockPos pos=cropPos.below();
        if (!level.hasChunkAt(pos) || !level.isInWorldBounds(pos)) return;
        BlockState soil=level.getBlockState(pos);
        var saved=SoilOverrideSavedData.get(level);
        saved.sample(pos,soil).ifPresent(old -> {
            var next=normalize(soil,true,old);
            if (!next.equals(old)) saved.put(pos,soil,next);
        });
    }
}
