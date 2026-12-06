package dev.illedrabomb.cropgenetics.content;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

/** Persisted server-owned inventory shared by the analyzer and seed chest. */
abstract class SeedInventoryBlockEntity extends BlockEntity implements Container {
    private final NonNullList<ItemStack> items;

    protected SeedInventoryBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, int size) {
        super(type, pos, state);
        items = NonNullList.withSize(size, ItemStack.EMPTY);
    }

    @Override public int getContainerSize() { return items.size(); }
    @Override public boolean isEmpty() {
        for (ItemStack item : items) if (!item.isEmpty()) return false;
        return true;
    }
    @Override public ItemStack getItem(int slot) { return items.get(slot); }
    @Override public ItemStack removeItem(int slot, int count) {
        ItemStack removed = ContainerHelper.removeItem(items, slot, count);
        if (!removed.isEmpty()) setChanged();
        return removed;
    }
    @Override public ItemStack removeItemNoUpdate(int slot) {
        ItemStack removed = ContainerHelper.takeItem(items, slot);
        if (!removed.isEmpty()) setChanged();
        return removed;
    }
    @Override public void setItem(int slot, ItemStack stack) {
        // Never mutate the caller's stack when limiting an inventory slot.
        // In particular, a 64-count vanilla seed stack may be a reference
        // still owned by the player's inventory or another container.
        ItemStack stored = stack.copy();
        if (!stored.isEmpty()) {
            // A container's own limit must never override an item's smaller
            // stack size (especially the unstackable genetic seed).
            int limit = SeedInventoryStackLimits.allowedCount(stored, maxStackSizeForSlot(slot));
            if (stored.getCount() > limit) stored.setCount(limit);
        }
        items.set(slot, stored);
        onStored(slot, stored);
        setChanged();
    }
    protected void onStored(int slot, ItemStack stack) {}
    protected int maxStackSizeForSlot(int slot) { return getMaxStackSize(); }
    @Override public boolean stillValid(Player player) {
        return level != null && level.getBlockEntity(worldPosition) == this
                && player.distanceToSqr(worldPosition.getX() + 0.5D,
                        worldPosition.getY() + 0.5D, worldPosition.getZ() + 0.5D) <= 64.0D;
    }
    @Override public void clearContent() {
        for (int i = 0; i < items.size(); i++) items.set(i, ItemStack.EMPTY);
        setChanged();
    }
    @Override protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        ContainerHelper.saveAllItems(tag, items, registries);
    }
    @Override protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        // loadAllItems only restores explicitly serialized occupied slots.
        // Clear any previous in-memory contents first: loading a snapshot
        // into an existing block entity must not retain ghost items from
        // slots omitted by the new save (including an empty saved chest).
        SeedInventoryRestoreRules.clearBeforeLoad(items);
        ContainerHelper.loadAllItems(tag, items, registries);
    }
}
