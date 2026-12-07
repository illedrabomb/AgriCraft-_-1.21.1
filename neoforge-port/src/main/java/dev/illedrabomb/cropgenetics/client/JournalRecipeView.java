package dev.illedrabomb.cropgenetics.client;

import dev.illedrabomb.cropgenetics.content.SeedJournalItem;
import dev.illedrabomb.cropgenetics.data.PlantConditionsView;
import java.util.List;
import java.util.Set;

/** Current public server recipes filtered by this book's private discoveries. */
final class JournalRecipeView {
    private JournalRecipeView() {}

    /** Hidden identities are absent, including from tooltips and record text. */
    record OffspringRecipe(String parent, String otherParent, String child) {}

    static List<OffspringRecipe> forParent(String parent, List<String> discovered, PlantConditionsView rules) {
        if (rules == null || parent == null || !discovered.contains(parent)) return List.of();
        Set<String> known = Set.copyOf(discovered);
        return rules.mutations().stream()
                .filter(m -> parent.equals(m.parentA()) || parent.equals(m.parentB()))
                // Parent order and different chances/site variants are not new combinations.
                .map(m -> new SeedJournalItem.MutationHint(
                        m.parentA().compareTo(m.parentB()) <= 0 ? m.parentA() : m.parentB(),
                        m.parentA().compareTo(m.parentB()) <= 0 ? m.parentB() : m.parentA(), m.childPlantId()))
                .distinct()
                .map(m -> known.contains(m.child())
                        ? new OffspringRecipe(parent, parent.equals(m.parentA()) ? m.parentB() : m.parentA(), m.child())
                        : new OffspringRecipe(parent, null, null))
                // Do not collapse identical masked cards: each represents one combination.
                .sorted(java.util.Comparator.comparing((OffspringRecipe r) -> r.child() == null ? "\uffff" : r.child())
                        .thenComparing(r -> r.otherParent() == null ? "" : r.otherParent()))
                .toList();
    }

    /** General page includes every combination, even before any discoveries. */
    static List<OffspringRecipe> forOverview(List<String> discovered, PlantConditionsView rules) {
        if(rules==null)return List.of();
        Set<String> known=Set.copyOf(discovered);
        return rules.mutations().stream().map(m->new SeedJournalItem.MutationHint(
                m.parentA().compareTo(m.parentB())<=0?m.parentA():m.parentB(),
                m.parentA().compareTo(m.parentB())<=0?m.parentB():m.parentA(),m.childPlantId()))
                .distinct().map(m->known.contains(m.child())?new OffspringRecipe(m.parentA(),m.parentB(),m.child())
                        :new OffspringRecipe(known.contains(m.parentA())?m.parentA():known.contains(m.parentB())?m.parentB():null,null,null))
                .sorted(java.util.Comparator.comparing((OffspringRecipe r)->r.child()==null?"\uffff":r.child())
                        .thenComparing(r->r.parent()==null?"\uffff":r.parent()))
                .toList();
    }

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
