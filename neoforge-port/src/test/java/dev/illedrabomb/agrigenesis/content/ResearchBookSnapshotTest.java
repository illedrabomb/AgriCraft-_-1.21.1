package dev.illedrabomb.agrigenesis.content;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ResearchBookSnapshotTest {
    @Test void snapshotsAreIndependentAndHideUnknownResults() {
        var discoveries = new ArrayList<>(List.of("test:a"));
        var hint = new ResearchBookData.MutationHint("test:a", "test:b", "test:c");
        var first = new ResearchBookSnapshot(discoveries, List.of(hint));
        discoveries.add("test:c");
        var second = new ResearchBookSnapshot(discoveries, List.of(hint));
        assertFalse(first.isDiscovered("test:c"));
        assertTrue(first.mutations().isEmpty());
        assertTrue(second.isDiscovered("test:c"));
        assertEquals(List.of(hint), second.mutations());
        assertThrows(UnsupportedOperationException.class, () -> first.discoveries().clear());
    }
}
