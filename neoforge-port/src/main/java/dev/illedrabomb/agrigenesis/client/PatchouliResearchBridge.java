package dev.illedrabomb.agrigenesis.client;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.neoforged.fml.ModList;
import vazkii.patchouli.api.PatchouliAPI;

/** Client-only optional bridge. No Patchouli types in the public signature. */
public final class PatchouliResearchBridge {
    private static final ResourceLocation BOOK =
            ResourceLocation.fromNamespaceAndPath("agrigenesis", "research_journal");

    private PatchouliResearchBridge() {}

    public static void open(ItemStack stack) {
        if (!ModList.get().isLoaded("patchouli")) return;
        // Keep research accessible until native dynamic pages are implemented.
        VanillaResearchBookScreen.open(stack);
    }

    /** Native opening entry point for the forthcoming dynamic page adapter. */
    static void openNative() {
        if (ModList.get().isLoaded("patchouli") && !PatchouliAPI.get().isStub())
            PatchouliAPI.get().openBookGUI(BOOK);
    }
}
