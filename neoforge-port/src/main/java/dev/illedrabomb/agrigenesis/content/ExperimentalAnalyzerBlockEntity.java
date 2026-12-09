package dev.illedrabomb.agrigenesis.content;

import dev.illedrabomb.agrigenesis.CropGeneticsMod;
import dev.illedrabomb.agrigenesis.config.CropBalanceConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;

public final class ExperimentalAnalyzerBlockEntity extends SeedInventoryBlockEntity {
    public ExperimentalAnalyzerBlockEntity(BlockPos pos, BlockState state) {
        super(CropBlocks.EXPERIMENTAL_ANALYZER_ENTITY.get(), pos, state, ExperimentalBookBatch.SLOT_COUNT);
    }

    @Override protected int maxStackSizeForSlot(int slot) { return slot == 0 ? 64 : 1; }

    @Override public boolean canPlaceItem(int slot, ItemStack stack) {
        if (slot < 0 || slot >= getContainerSize() || stack.isEmpty()) return false;
        if (slot != 0) return stack.is(CropItems.SEED_JOURNAL.get());
        return CropItems.isGeneticSeedStack(stack)
                || CropGeneticsSeedRecognition.isUnmodifiedRegisteredSeed(stack);
    }

    @Override public void setItem(int slot, ItemStack stack) {
        super.setItem(slot, slot == 0 && level != null && !level.isClientSide
                && CropBalanceConfig.ENABLE_EXPERIMENTAL_ANALYZER.get()
                ? CropItems.analyzedSeedCopy(stack) : stack);
    }

    @Override protected void onStored(int slot, ItemStack stack) { reconcileBooks(); }

    void reconcileBooks() {
        if (level == null || level.isClientSide || !CropBalanceConfig.ENABLE_EXPERIMENTAL_ANALYZER.get()) return;
        ItemStack seed = getItem(0);
        if (ExperimentalBookBatch.reconcile(index -> {
            ItemStack book = getItem(index);
            if (!book.is(CropItems.SEED_JOURNAL.get())) return false;
            boolean changed = false;
            if (CropItems.isAnalyzed(seed) && CropItems.hasGenome(seed))
                changed = SeedJournalItem.recordDiscovery(book, seed.get(CropComponents.GENOME.get()).plantId());
            changed |= SeedJournalItem.refreshKnownMutations(book, CropGeneticsMod.plants().snapshot().mutations());
            return changed;
        })) setChanged();
    }
}
