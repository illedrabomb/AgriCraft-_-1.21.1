package dev.illedrabomb.agrigenesis.wateringcans.mixin;

import dev.illedrabomb.agrigenesis.content.CropSticksBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Extend the verified NotTyzo 1.0.6 target predicate, not its growth loop. */
@Mixin(targets = "me.tyzo.wateringcans.util.CropGrowthUtil", remap = false)
public abstract class CropGrowthUtilMixin {
    @Inject(method = "isBoostableCrop(Lnet/minecraft/world/level/block/state/BlockState;)Z",
            at = @At("RETURN"), cancellable = true, remap = false, require = 1)
    private static void agrigenesis$allowPlantedSticks(BlockState state, CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValueZ() && state.getBlock() instanceof CropSticksBlock
                && state.getValue(CropSticksBlock.PLANTED) && state.isRandomlyTicking()) {
            cir.setReturnValue(true);
        }
    }
}
