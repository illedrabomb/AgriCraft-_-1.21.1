package dev.illedrabomb.agrigenesis.client;

import dev.illedrabomb.agrigenesis.content.ResearchBookData.MutationHint;
import java.util.*;

final class ResearchCrossingGroups {
    record Parents(String a, String b) {
        static Parents of(String a, String b) {
            return a.compareTo(b) <= 0 ? new Parents(a,b) : new Parents(b,a);
        }
    }
    record Group(Parents parents, List<String> children) {}
    static List<Group> forSpecies(String species, List<MutationHint> hints, Set<String> unlocked) {
        Map<Parents, Set<String>> groups = new LinkedHashMap<>();
        for (var hint : hints) {
            if (!unlocked.contains(hint.child())) continue;
            var parents = Parents.of(hint.parentA(), hint.parentB());
            groups.computeIfAbsent(parents, k -> new TreeSet<>()).add(hint.child());
        }
        return groups.entrySet().stream()
                .filter(e -> e.getKey().a().equals(species) || e.getKey().b().equals(species)
                        || e.getValue().contains(species))
                .map(e -> new Group(e.getKey(), List.copyOf(e.getValue())))
                .toList();
    }
}
