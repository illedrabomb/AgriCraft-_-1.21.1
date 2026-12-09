package dev.illedrabomb.agrigenesis.client;

import dev.illedrabomb.agrigenesis.CropGeneticsMod;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;

/** Optional client lifecycle; never resolves the bridge without Patchouli. */
@EventBusSubscriber(modid = CropGeneticsMod.MOD_ID, value = Dist.CLIENT)
public final class PatchouliResearchLifecycle {
    private PatchouliResearchLifecycle() {}

    @SubscribeEvent
    public static void tick(ClientTickEvent.Post event) {
        if (ModList.get().isLoaded("patchouli"))
            PatchouliResearchBridge.current();
    }

    @SubscribeEvent
    public static void logout(ClientPlayerNetworkEvent.LoggingOut event) {
        if (ModList.get().isLoaded("patchouli"))
            PatchouliResearchBridge.clear();
    }
}
