package dev.illedrabomb.cropgenetics.content;

import dev.illedrabomb.cropgenetics.data.PlantConditionsView;
import dev.illedrabomb.cropgenetics.genetics.Genome;
import java.util.List;
import java.util.Set;
import net.minecraft.world.item.ItemStack;

/** Public server catalogue only; no installed-mod guesses or player seed data. */
public final class SeedBrowserCatalog {
    private static volatile PlantConditionsView current;
    private SeedBrowserCatalog() {}

    public static void update(PlantConditionsView rules) { current = rules; }
    public static List<ItemStack> seeds() { return seeds(current); }

    public static List<String> species(PlantConditionsView rules) {
        return rules == null ? List.of() : rules.plants().stream()
                .map(PlantConditionsView.Entry::plantId).sorted().toList();
    }

    public static List<ItemStack> seeds(PlantConditionsView rules) {
        if (rules == null) return List.of();
        return rules.plants().stream().sorted(java.util.Comparator.comparing(PlantConditionsView.Entry::plantId))
                .map(entry -> {
                    // A fresh public 1/1/1 template, not an actual player's stack.
                    ItemStack stack = new ItemStack(CropItems.GENETIC_SEED.get());
                    stack.set(CropComponents.GENOME.get(), Genome.basic(entry.plantId()));
                    if (entry.seedItems().size() == 1)
                        stack.set(CropComponents.ORIGINAL_SEED.get(), entry.seedItems().getFirst());
                    return stack;
                }).toList();
    }

    public record Delta(List<String> removed, List<String> added) {}
    public static Delta difference(List<String> before, List<String> after) {
        Set<String> old = Set.copyOf(before), next = Set.copyOf(after);
        return new Delta(old.stream().filter(id -> !next.contains(id)).sorted().toList(),
                next.stream().filter(id -> !old.contains(id)).sorted().toList());
    }
}
