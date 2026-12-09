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

    private static final ResourceLocation ENTRY = ResourceLocation.fromNamespaceAndPath("agrigenesis", "research/discoveries");
    private static final org.slf4j.Logger LOGGER = com.mojang.logging.LogUtils.getLogger();
    private static ResearchBookSnapshot active;
    private static boolean opening;
    private static int selected;

    static int selection() { return selected; }
    static void select(int delta) {
        var ids = current().map(ResearchBookSnapshot::discoveries).orElse(java.util.List.of());
        selected = ids.isEmpty() ? 0 : Math.floorMod(selected + delta, ids.size());
    }
    static Optional<String> selectedSpecies() {
        return current().filter(s -> !s.discoveries().isEmpty())
                .map(s -> s.discoveries().get(Math.floorMod(selected,s.discoveries().size())));
    }

    private PatchouliResearchBridge() {}

    public static void clear() { active = null; selected = 0; opening = false; }

    static void closedScreen() {
        if (!opening) clear();
    }

    public static Optional<ResearchBookSnapshot> current() {
        if (active == null) return Optional.empty();
        if (!opening) {
            try {
                if (!ModList.get().isLoaded("patchouli") || !BOOK.equals(PatchouliAPI.get().getOpenBookGui())) clear();
            } catch (RuntimeException | LinkageError error) {
                clear();
                LOGGER.warn("Could not validate optional Patchouli research context; discarded it", error);
            }
        }
        return Optional.ofNullable(active);
    }

    public static void open(ItemStack stack) {
        clear();
        if (!ModList.get().isLoaded("patchouli")) return;
        try {
            if (openNative(stack)) return;
        } catch (RuntimeException | LinkageError error) {
            LOGGER.warn("Could not open native Patchouli research journal; using vanilla view", error);
        }
        clear();
        VanillaResearchBookScreen.open(stack);
    }

    /** Preserve the per-stack context while Patchouli constructs its screen synchronously. */
    static boolean openNative(ItemStack stack) {
        clear();
        if (!ModList.get().isLoaded("patchouli") || PatchouliAPI.get().isStub()) return false;
        active = ResearchBookSnapshot.from(stack);
        opening = true;
        try {
            PatchouliAPI.get().openBookEntry(BOOK, ENTRY, 0);
            if (BOOK.equals(PatchouliAPI.get().getOpenBookGui())) return true;
            clear();
            return false;
        } catch (RuntimeException | LinkageError error) {
            clear();
            throw error;
        } finally {
            opening = false;
        }
    }
}
