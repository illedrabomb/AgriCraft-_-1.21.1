package dev.illedrabomb.agrigenesis.client;

import net.minecraft.resources.ResourceLocation;
import dev.illedrabomb.agrigenesis.content.ResearchBookSnapshot;
import java.util.Optional;
import net.minecraft.world.item.ItemStack;
import net.neoforged.fml.ModList;
import vazkii.patchouli.api.PatchouliAPI;

/** Client-only optional bridge. No Patchouli types in the public signature. */
public final class PatchouliResearchBridge {
    private static final ResourceLocation BOOK =
            ResourceLocation.fromNamespaceAndPath("agrigenesis", "research_journal");

    private static ResearchBookSnapshot active;

    private PatchouliResearchBridge() {}

    public static void clear() { active = null; }

    public static Optional<ResearchBookSnapshot> current() {
        if (!ModList.get().isLoaded("patchouli") || !BOOK.equals(PatchouliAPI.get().getOpenBookGui())) {
            clear();
        }
        return Optional.ofNullable(active);
    }

    public static void open(ItemStack stack) {
        clear();
        if (!ModList.get().isLoaded("patchouli")) return;
        // Keep research accessible until native dynamic pages are implemented.
        VanillaResearchBookScreen.open(stack);
    }

    /** Native opening entry point for the forthcoming dynamic page adapter. */
    static void openNative(ItemStack stack) {
        clear();
        if (!ModList.get().isLoaded("patchouli") || PatchouliAPI.get().isStub()) return;
        active = ResearchBookSnapshot.from(stack);
        try {
            PatchouliAPI.get().openBookGUI(BOOK);
        } catch (RuntimeException | LinkageError error) {
            clear();
            throw error;
        }
    }
}
