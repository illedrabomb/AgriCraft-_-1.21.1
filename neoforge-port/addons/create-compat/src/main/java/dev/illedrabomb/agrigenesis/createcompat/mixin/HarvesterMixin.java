package dev.illedrabomb.agrigenesis.createcompat.mixin;

import com.simibubi.create.api.behaviour.movement.MovementBehaviour;
import com.simibubi.create.content.contraptions.behaviour.MovementContext;
import dev.illedrabomb.agrigenesis.content.CropSticksBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "com.simibubi.create.content.contraptions.actors.harvester.HarvesterMovementBehaviour", remap = false)
public abstract class HarvesterMixin {
    @Inject(method = "visitNewPosition", at = @At("HEAD"), cancellable = true, remap = false, require = 1)
    private void agrigenesis$harvest(MovementContext context, BlockPos pos, CallbackInfo ci) {
        if (!(context.world instanceof ServerLevel level) || !level.hasChunkAt(pos)) return;
        if (!(level.getBlockState(pos).getBlock() instanceof CropSticksBlock sticks)) return;
        // Never let Create's generic break-and-replace route destroy our block entity.
        ci.cancel();
        if (context.position == null) return;
        sticks.harvestForAutomation(level, pos,
                stack -> ((MovementBehaviour) (Object) this).collectOrDropItem(context, stack));
    }
}
