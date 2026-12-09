package dev.illedrabomb.agrigenesis.content;

import dev.illedrabomb.agrigenesis.data.MutationDefinition;
import java.util.Map;
import net.minecraft.world.item.ItemStack;

/** Explicit adapter boundary; legacy book methods remain untouched. */
final class ExperimentalBookAccess {
    private ExperimentalBookAccess() {}

    static boolean accepts(ItemStack stack) {
        return !stack.isEmpty() && (stack.getItem() instanceof SeedJournalItem
                || stack.getItem() instanceof ResearchBookItem);
    }

    static boolean reconcile(ItemStack book, ItemStack seed, Map<String, MutationDefinition> mutations) {
        if (!accepts(book)) return false;
        boolean legacy = book.getItem() instanceof SeedJournalItem;
        boolean changed = false;
        if (CropItems.isAnalyzed(seed) && CropItems.hasGenome(seed)) {
            String plant = seed.get(CropComponents.GENOME.get()).plantId();
            changed = legacy ? SeedJournalItem.recordDiscovery(book, plant)
                    : ResearchBookData.recordDiscovery(book, plant);
        }
        changed |= legacy ? SeedJournalItem.refreshKnownMutations(book, mutations)
                : ResearchBookData.refreshKnownMutations(book, mutations);
        return changed;
    }
}
