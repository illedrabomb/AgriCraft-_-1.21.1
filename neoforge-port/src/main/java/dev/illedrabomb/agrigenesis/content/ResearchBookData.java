package dev.illedrabomb.agrigenesis.content;

import dev.illedrabomb.agrigenesis.data.MutationDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;
import java.util.TreeSet;

/** Shared per-stack research data for the two new book variants only. */
public final class ResearchBookData {
    private ResearchBookData() {}

    public static List<String> discovered(ItemStack journal) {
        if (!(journal.getItem() instanceof ResearchBookItem)) return List.of();
        String stored = journal.getOrDefault(CropComponents.JOURNAL_DISCOVERIES.get(), "");
        TreeSet<String> unique = new TreeSet<>();
        for (String id : stored.split("\\|")) {
            ResourceLocation resource = ResourceLocation.tryParse(id);
            if (resource != null && id.equals(resource.toString())) unique.add(id);
        }
        return List.copyOf(unique);
    }

    /** Returns true only when this analysis unlocks a new species. */
    public static boolean recordDiscovery(ItemStack journal, String plantId) {
        if (!(journal.getItem() instanceof ResearchBookItem)) return false;
        ResourceLocation parsed = ResourceLocation.tryParse(plantId);
        if (parsed == null || !plantId.equals(parsed.toString())) return false;
        TreeSet<String> all = new TreeSet<>(discovered(journal));
        if (!all.add(plantId)) return false;
        journal.set(CropComponents.JOURNAL_DISCOVERIES.get(), String.join("|", all));
        return true;
    }

    /** Discovering the result unlocks its server-approved breeding recipes. */
    public record MutationHint(String parentA, String parentB, String child) {}

    public static List<MutationHint> knownMutations(ItemStack journal) {
        if (!(journal.getItem() instanceof ResearchBookItem)) return List.of();
        Set<String> unlocked = new HashSet<>(discovered(journal));
        return journal.getOrDefault(CropComponents.JOURNAL_MUTATIONS.get(), List.<String>of())
                .stream()
                .map(value -> value.split(">", -1))
                .filter(parts -> parts.length == 3 && unlocked.contains(parts[2]))
                .map(parts -> new MutationHint(parts[0], parts[1], parts[2]))
                .toList();
    }

    /** Rebuilds server-approved mutation hints from the active datapack snapshot. */
    public static boolean refreshKnownMutations(ItemStack journal,
                                                  Map<String, MutationDefinition> definitions) {
        if (!(journal.getItem() instanceof ResearchBookItem)) return false;
        Set<String> unlocked = new HashSet<>(discovered(journal));
        List<String> known = JournalMutationRules.revealedTriples(
                unlocked, definitions.values());
        List<String> previous = journal.getOrDefault(
                CropComponents.JOURNAL_MUTATIONS.get(), List.<String>of());
        if (previous.equals(known)) return false;
        journal.set(CropComponents.JOURNAL_MUTATIONS.get(), known);
        return true;
    }

}
