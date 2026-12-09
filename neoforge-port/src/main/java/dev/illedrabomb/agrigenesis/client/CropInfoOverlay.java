package dev.illedrabomb.agrigenesis.client;

import dev.illedrabomb.agrigenesis.CropGeneticsMod;
import dev.illedrabomb.agrigenesis.content.CropBlocks;
import dev.illedrabomb.agrigenesis.content.CropSpeciesNames;
import dev.illedrabomb.agrigenesis.content.CropSticksBlockEntity;
import dev.illedrabomb.agrigenesis.genetics.Genome;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;

/**
 * Standalone crop information line. Optional look-at mods (Jade, Identify,
 * WTHIT) are not assumed to provide an AgriCraft growth-stage integration.
 * Keep the small native line visible beside them until an actual integration
 * explicitly replaces it, without accessing their internals.
 *
 * Never render the stored genome's individual gene values here.
 */
@EventBusSubscriber(modid = CropGeneticsMod.MOD_ID, value = Dist.CLIENT)
public final class CropInfoOverlay {
    private static boolean enabled = true;

    private CropInfoOverlay() {}

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        while (CropGeneticsClient.TOGGLE_CROP_OVERLAY.consumeClick()) {
            // Never toggle while typing or navigating a menu.
            if (Minecraft.getInstance().screen == null) enabled = !enabled;
        }
    }

    @SubscribeEvent
    public static void onRenderGui(RenderGuiEvent.Post event) {
        if (!enabled) return;
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null || minecraft.player == null || minecraft.options.hideGui
                || !(minecraft.hitResult instanceof BlockHitResult hit)
                || hit.getType() != HitResult.Type.BLOCK
                || !minecraft.level.getBlockState(hit.getBlockPos())
                        .is(CropBlocks.CROP_STICKS.get())
                || !(minecraft.level.getBlockEntity(hit.getBlockPos()) instanceof CropSticksBlockEntity crop)) {
            return;
        }
        var lines = dev.illedrabomb.agrigenesis.content.CropDisplayLines.lines(crop);
        if (lines.isEmpty()) return;
        int maxWidth = Math.max(1, event.getGuiGraphics().guiWidth() - 16);
        var visible = new java.util.ArrayList<net.minecraft.util.FormattedCharSequence>();
        for (var line : lines) visible.addAll(minecraft.font.split(line, maxWidth));
        int bottom = Math.max(4, event.getGuiGraphics().guiHeight() - 62);
        int y = Math.max(4, bottom - visible.size() * 10);
        for (var line : visible) {
            if (y + 9 > bottom) break;
            event.getGuiGraphics().drawString(minecraft.font, line, 8, y, 0xFFFFFF, true);
            y += 10;
        }
    }

}
