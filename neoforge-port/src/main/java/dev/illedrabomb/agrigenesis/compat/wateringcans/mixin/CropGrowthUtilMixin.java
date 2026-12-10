package dev.illedrabomb.agrigenesis.compat.wateringcans.mixin;

import dev.illedrabomb.agrigenesis.content.CropSticksBlock;
import dev.illedrabomb.agrigenesis.compat.wateringcans.WateringGrowthThrottle;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "me.tyzo.wateringcans.util.CropGrowthUtil", remap = false)
public abstract class CropGrowthUtilMixin {
    @Inject(method = "isBoostableCrop(Lnet/minecraft/world/level/block/state/BlockState;)Z",
            at = @At("RETURN"), cancellable = true, remap = false, require = 1)
    private static void agrigenesis$allowCropAndCrossingSticks(BlockState state, CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValueZ() && state.getBlock() instanceof CropSticksBlock
                && WateringGrowthThrottle.eligible(state.getValue(CropSticksBlock.PLANTED),
                        state.getValue(CropSticksBlock.CROSS)) && state.isRandomlyTicking()) {
            cir.setReturnValue(true);
        }
    }

    @Redirect(method = "tryApplyCropBoost(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;I)Z",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;randomTick(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/util/RandomSource;)V"),
            remap = false, require = 1)
    private static void agrigenesis$throttleWateringTicks(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!(state.getBlock() instanceof CropSticksBlock)
                || WateringGrowthThrottle.allow(random.nextInt(WateringGrowthThrottle.RANDOM_BOUND))) {
            state.randomTick(level, pos, random);
        }
    }
}
