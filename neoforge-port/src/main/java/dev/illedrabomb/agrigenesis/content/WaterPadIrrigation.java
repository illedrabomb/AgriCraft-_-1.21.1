package dev.illedrabomb.agrigenesis.content;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import dev.illedrabomb.agrigenesis.data.SoilChemistryRule.Humidity;

/** Local, reversible humidity contribution; never loads neighboring chunks. */
public final class WaterPadIrrigation {
    private WaterPadIrrigation() {}

    public static boolean eligible(BlockState soil) {
        return soil.is(Blocks.FARMLAND) || soil.is(Blocks.DIRT)
                || soil.is(Blocks.GRASS_BLOCK) || soil.is(Blocks.COARSE_DIRT)
                || soil.is(Blocks.ROOTED_DIRT) || soil.is(Blocks.DIRT_PATH);
    }

    public static boolean hasFilledNeighbor(ServerLevel level, BlockPos pos) {
        for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                if (dx == 0 && dz == 0) continue;
                BlockPos neighbor = pos.offset(dx, 0, dz);
                if (level.isInWorldBounds(neighbor) && level.hasChunkAt(neighbor)
                        && WaterPadBlock.isFilled(level.getBlockState(neighbor))) return true;
            }
        }
        return false;
    }

    /** Refresh only existing farmland; never convert dirt or create fluid. */
    public static void hydrateFarmland(ServerLevel level, BlockPos pad) {
        if (!WaterPadBlock.isFilled(level.getBlockState(pad))) return;
        for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                if (dx == 0 && dz == 0) continue;
                BlockPos pos = pad.offset(dx, 0, dz);
                if (!level.isInWorldBounds(pos) || !level.hasChunkAt(pos)) continue;
                BlockState soil = level.getBlockState(pos);
                if (soil.is(Blocks.FARMLAND)) {
                    var moisture = net.minecraft.world.level.block.FarmBlock.MOISTURE;
                    if (soil.getValue(moisture) < 7)
                        level.setBlock(pos, soil.setValue(moisture, 7), 2);
                }
            }
        }
    }

    public static SoilChemistryAccess.Sample apply(ServerLevel level, BlockPos pos,
                                                    BlockState soil, SoilChemistryAccess.Sample sample) {
        if (!eligible(soil) || sample.humidity().ordinal() >= Humidity.WET.ordinal()
                || !hasFilledNeighbor(level, pos)) return sample;
        return new SoilChemistryAccess.Sample(Humidity.WET, sample.acidity(), sample.nutrients());
    }
}
