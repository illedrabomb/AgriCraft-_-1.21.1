package dev.illedrabomb.agrigenesis.client;
import dev.illedrabomb.agrigenesis.content.ResearchBookData.MutationHint;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

class ResearchCrossingGroupsTest {
    @Test void reversedParentsAndDuplicateChildrenAreGroupedWithoutUnlockingOthers() {
        var hints = List.of(new MutationHint("a","b","c"), new MutationHint("b","a","d"),
                new MutationHint("b","a","c"), new MutationHint("a","b","secret"));
        var groups = ResearchCrossingGroups.forSpecies("c", hints, Set.of("c","d"));
        assertEquals(1, groups.size());
        assertEquals(List.of("c","d"), groups.getFirst().children());
    }
    @Test void unrelatedPairIsExcluded() {
        assertTrue(ResearchCrossingGroups.forSpecies("x", List.of(new MutationHint("a","b","c")), Set.of("c")).isEmpty());
    }
}
