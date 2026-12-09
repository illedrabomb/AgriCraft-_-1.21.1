package dev.illedrabomb.agrigenesis.content;

import java.util.List;
import java.util.Set;
import net.minecraft.world.item.ItemStack;

/** Immutable, per-opening research context. No global or player-wide unlocks. */
public record ResearchBookSnapshot(List<String> discoveries,
                                   List<ResearchBookData.MutationHint> mutations) {
    public ResearchBookSnapshot {
        discoveries = List.copyOf(discoveries);
        Set<String> unlocked = Set.copyOf(discoveries);
        mutations = mutations.stream().filter(h -> unlocked.contains(h.child())).toList();
    }

    public static ResearchBookSnapshot from(ItemStack book) {
        return new ResearchBookSnapshot(ResearchBookData.discovered(book),
                ResearchBookData.knownMutations(book));
    }

    public boolean isDiscovered(String species) {
        return discoveries.contains(species);
    }
}
