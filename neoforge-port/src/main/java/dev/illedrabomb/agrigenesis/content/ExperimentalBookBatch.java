package dev.illedrabomb.agrigenesis.content;

import java.util.Objects;
import java.util.function.IntPredicate;

/** Slot traversal for the separate experimental analyzer; no world or client access. */
final class ExperimentalBookBatch {
    static final int SEED_SLOT = 0;
    static final int BOOK_SLOTS = 4;
    static final int SLOT_COUNT = BOOK_SLOTS + 1;

    private ExperimentalBookBatch() {}

    /**
     * Invoke the supplied server-side reconciliation for every book slot.
     * The callback must ignore empty or unsupported stacks and return true
     * only when that slot changed. Do not short-circuit after the first change.
     */
    static boolean reconcile(IntPredicate reconcileSlot) {
        Objects.requireNonNull(reconcileSlot);
        boolean changed = false;
        for (int slot = 1; slot < SLOT_COUNT; slot++) {
            changed |= reconcileSlot.test(slot);
        }
        return changed;
    }
}
