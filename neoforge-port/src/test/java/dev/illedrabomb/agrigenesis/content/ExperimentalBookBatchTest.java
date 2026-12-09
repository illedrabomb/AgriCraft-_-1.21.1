package dev.illedrabomb.agrigenesis.content;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ExperimentalBookBatchTest {
    @Test
    void visitsEveryBookEvenAfterFirstChangeAndNeverVisitsSeed() {
        List<Integer> visited = new ArrayList<>();
        assertTrue(ExperimentalBookBatch.reconcile(slot -> {
            visited.add(slot);
            return slot == 1;
        }));
        assertEquals(List.of(1, 2, 3, 4), visited);
    }

    @Test
    void reportsNoChangeWhenAllBooksAreUnchanged() {
        assertFalse(ExperimentalBookBatch.reconcile(slot -> false));
    }

    @Test
    void reportsChangeInLastBook() {
        assertTrue(ExperimentalBookBatch.reconcile(slot -> slot == 4));
    }
}
