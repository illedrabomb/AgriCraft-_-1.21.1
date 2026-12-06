package dev.illedrabomb.cropgenetics.client;

import dev.illedrabomb.cropgenetics.content.SeedJournalItem;
import dev.illedrabomb.cropgenetics.data.PlantConditionsView;
import java.util.List;
import java.util.Set;

/** Current public server recipes filtered by this book's private discoveries. */
final class JournalRecipeView {
    private JournalRecipeView() {}
    static List<SeedJournalItem.MutationHint> forBook(List<String> discovered, PlantConditionsView rules) {
        if (rules == null) return List.of(); // Never display stale recipes from another world.
        Set<String> known = Set.copyOf(discovered);
        return rules.mutations().stream().filter(m -> known.contains(m.childPlantId()))
                .map(m -> new SeedJournalItem.MutationHint(m.parentA(), m.parentB(), m.childPlantId()))
                .distinct().sorted(java.util.Comparator.comparing(SeedJournalItem.MutationHint::child)
                        .thenComparing(SeedJournalItem.MutationHint::parentA)
                        .thenComparing(SeedJournalItem.MutationHint::parentB)).toList();
    }
}
