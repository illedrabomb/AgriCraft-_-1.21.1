package dev.illedrabomb.cropgenetics.compat.jei;

import dev.illedrabomb.cropgenetics.client.ClientPlantConditions;
import dev.illedrabomb.cropgenetics.content.CropComponents;
import dev.illedrabomb.cropgenetics.content.CropItems;
import dev.illedrabomb.cropgenetics.content.SeedBrowserCatalog;
import dev.illedrabomb.cropgenetics.genetics.Genome;
import java.util.List;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.runtime.IJeiRuntime;

/** JEI browser ingredients must follow the same live catalogue as recipes. */
public final class LiveSeedIngredientsJei {
    private static IJeiRuntime runtime;
    private static List<String> visible = List.of();
    private LiveSeedIngredientsJei() {}

    public static void available(IJeiRuntime jei) {
        runtime = jei;
        visible = jei.getIngredientManager().getAllIngredients(VanillaTypes.ITEM_STACK).stream()
                .filter(s -> s.is(CropItems.GENETIC_SEED.get()) && s.has(CropComponents.GENOME.get()))
                .map(s -> s.get(CropComponents.GENOME.get()).plantId()).distinct().sorted().toList();
        refresh();
    }
    public static void unavailable() { runtime = null; visible = List.of(); }
    public static void refresh() {
        if (runtime == null) return;
        var rules = ClientPlantConditions.current().orElse(null);
        var next = SeedBrowserCatalog.species(rules);
        var delta = SeedBrowserCatalog.difference(visible, next);
        var manager = runtime.getIngredientManager();
        if (!delta.removed().isEmpty()) manager.removeIngredientsAtRuntime(VanillaTypes.ITEM_STACK,
                delta.removed().stream().map(id -> CropItems.seedWithGenome(Genome.basic(id))).toList());
        if (!delta.added().isEmpty()) manager.addIngredientsAtRuntime(VanillaTypes.ITEM_STACK,
                SeedBrowserCatalog.seeds(rules).stream().filter(stack ->
                        delta.added().contains(stack.get(CropComponents.GENOME.get()).plantId())).toList());
        visible = next;
    }
}
