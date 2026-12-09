package dev.illedrabomb.agrigenesis.client;

import dev.illedrabomb.agrigenesis.CropGeneticsMod;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.ScreenEvent;
import net.neoforged.bus.api.EventPriority;
import net.minecraft.client.gui.screens.Screen;

/** Optional client lifecycle; never resolves the bridge without Patchouli. */
@EventBusSubscriber(modid = CropGeneticsMod.MOD_ID, value = Dist.CLIENT)
public final class PatchouliResearchLifecycle {
    private PatchouliResearchLifecycle() {}
    private static Screen transitioningFrom;
    private static Screen transitioningTo;

    private static void resetTransition() { transitioningFrom = null; transitioningTo = null; }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void opening(ScreenEvent.Opening event) {
        transitioningFrom = event.getCurrentScreen();
        transitioningTo = event.getNewScreen();
    }

    @SubscribeEvent
    public static void closing(ScreenEvent.Closing event) {
        boolean replacing = transitioningFrom == event.getScreen() && transitioningTo != null;
        resetTransition();
        if (ModList.get().isLoaded("patchouli") && !replacing)
            PatchouliResearchBridge.closedScreen();
    }

    @SubscribeEvent
    public static void initialized(ScreenEvent.Init.Post event) {
        resetTransition();
        if (ModList.get().isLoaded("patchouli"))
            PatchouliResearchBridge.current();
    }

    @SubscribeEvent
    public static void tick(ClientTickEvent.Post event) {
        resetTransition();
        if (ModList.get().isLoaded("patchouli"))
            PatchouliResearchBridge.current();
    }

    @SubscribeEvent
    public static void logout(ClientPlayerNetworkEvent.LoggingOut event) {
        resetTransition();
        if (ModList.get().isLoaded("patchouli"))
            PatchouliResearchBridge.clear();
    }
}
