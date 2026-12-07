package dev.illedrabomb.cropgenetics.content;

import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.event.level.BlockEvent;

/** Native shovel path owns protection, application and durability. */
public final class WaterPadTools {
    private WaterPadTools() {}
    public static void modify(BlockEvent.BlockToolModificationEvent event) {
        if (event.isCanceled() || event.getItemAbility() != ItemAbilities.SHOVEL_FLATTEN
                || event.getPlayer() == null || !event.getPlayer().isShiftKeyDown()
                || !event.getContext().getItemInHand().canPerformAction(ItemAbilities.SHOVEL_FLATTEN)
                || !event.getContext().getLevel().getBlockState(event.getPos().above()).isAir()) return;
        if (event.getState().is(Blocks.FARMLAND)) event.setFinalState(CropBlocks.WATER_PAD.get().defaultBlockState());
        else if (event.getState().is(CropBlocks.WATER_PAD.get())) event.setFinalState(Blocks.DIRT.defaultBlockState());
        // Filled/occupied pads must first be drained/cleared. Never uproot crops.
    }
}
