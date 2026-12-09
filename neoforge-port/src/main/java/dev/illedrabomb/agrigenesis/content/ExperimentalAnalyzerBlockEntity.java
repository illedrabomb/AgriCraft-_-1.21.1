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
        if (slot != 0) return ExperimentalBookAccess.accepts(stack);
        return !ExperimentalBookAccess.accepts(stack) && (CropItems.isGeneticSeedStack(stack)
                || CropGeneticsSeedRecognition.isUnmodifiedRegisteredSeed(stack));
    }

    @Override public void setItem(int slot, ItemStack stack) {
        super.setItem(slot, slot == 0 && level != null && !level.isClientSide
                && CropBalanceConfig.ENABLE_EXPERIMENTAL_ANALYZER.get()
                ? CropItems.analyzedSeedCopy(stack) : stack);
    }

    // No world renderer consumes inventory data. Only an authorized open menu
    // receives the real stacks; chunk watchers receive an empty update tag.
    @Override public net.minecraft.nbt.CompoundTag getUpdateTag(net.minecraft.core.HolderLookup.Provider registries) {
        return new net.minecraft.nbt.CompoundTag();
    }

    @Override protected void onStored(int slot, ItemStack stack) {
        if (level == null || level.isClientSide || !CropBalanceConfig.ENABLE_EXPERIMENTAL_ANALYZER.get()) return;
        if (slot == 0 && !stack.isEmpty()) CropItems.analyzeSeed(stack);
        reconcileBooks();
    }

    void reconcileBooks() {
        if (level == null || level.isClientSide || !CropBalanceConfig.ENABLE_EXPERIMENTAL_ANALYZER.get()) return;
        ItemStack seed = getItem(0);
        var mutations = CropGeneticsMod.plants().snapshot().mutations();
        if (ExperimentalBookBatch.reconcile(index -> ExperimentalBookAccess.reconcile(
                getItem(index), seed, mutations))) setChanged();
    }
}
