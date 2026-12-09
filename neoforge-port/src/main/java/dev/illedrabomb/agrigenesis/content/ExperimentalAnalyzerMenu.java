package dev.illedrabomb.agrigenesis.content;

import dev.illedrabomb.agrigenesis.config.CropBalanceConfig;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

/** Menu backed by persistent server block inventory and client dummy storage. */
public final class ExperimentalAnalyzerMenu extends AbstractContainerMenu {
    private final Player owner;
    private final Container inputs;

    public ExperimentalAnalyzerMenu(int id, Inventory inventory) {
        this(id, inventory, new SimpleContainer(ExperimentalBookBatch.SLOT_COUNT));
    }

    ExperimentalAnalyzerMenu(int id, Inventory inventory, Container inputs) {
        super(CropMenus.EXPERIMENTAL_ANALYZER.get(), id);
        this.inputs = inputs;
        checkContainerSize(inputs, ExperimentalBookBatch.SLOT_COUNT);
        owner = inventory.player;
        for (int i = 0; i < ExperimentalBookBatch.SLOT_COUNT; i++) {
            final int index = i;
            addSlot(new Slot(inputs, i, i == 0 ? 80 : 44 + (i - 1) * 24, i == 0 ? 24 : 52) {
                @Override public boolean mayPlace(ItemStack stack) {
                    if (!stillValid(owner) || stack.isEmpty()) return false;
                    if (index != 0) return ExperimentalBookAccess.accepts(stack);
                    if (ExperimentalBookAccess.accepts(stack)) return false;
                    return owner.level().isClientSide || CropItems.isGeneticSeedStack(stack)
                            || CropGeneticsSeedRecognition.isUnmodifiedRegisteredSeed(stack);
                }
                @Override public boolean mayPickup(Player player) { return stillValid(player); }
                @Override public int getMaxStackSize() { return index == 0 ? 64 : 1; }
            });
        }
        for (int row = 0; row < 3; row++)
            for (int col = 0; col < 9; col++)
                addSlot(new Slot(inventory, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
        for (int col = 0; col < 9; col++)
            addSlot(new Slot(inventory, col, 8 + col * 18, 142));

    }

    @Override public boolean stillValid(Player player) {
        return player == owner && player.getAbilities().instabuild
                && (player.level().isClientSide || (CropBalanceConfig.ENABLE_EXPERIMENTAL_ANALYZER.get()
                        && inputs.stillValid(player)));
    }

    @Override public ItemStack quickMoveStack(Player player, int index) {
        if (!stillValid(player) || index < 0 || index >= slots.size()) return ItemStack.EMPTY;
        Slot source = slots.get(index);
        if (!source.hasItem() || !source.mayPickup(player)) return ItemStack.EMPTY;
        ItemStack stack = source.getItem();
        ItemStack original = stack.copy();
        int inputCount = ExperimentalBookBatch.SLOT_COUNT;
        if (index < inputCount) {
            if (!moveItemStackTo(stack, inputCount, slots.size(), true)) return ItemStack.EMPTY;
        } else if (ExperimentalBookAccess.accepts(stack)) {
            if (!moveItemStackTo(stack, 1, inputCount, false)) return ItemStack.EMPTY;
        } else {
            if (!slots.get(0).mayPlace(stack) || !moveItemStackTo(stack, 0, 1, false))
                return ItemStack.EMPTY;
        }
        if (stack.isEmpty()) source.set(ItemStack.EMPTY);
        else source.setChanged();
        if (stack.getCount() == original.getCount()) return ItemStack.EMPTY;
        source.onTake(player, stack);
        if (inputs instanceof ExperimentalAnalyzerBlockEntity analyzer && !owner.level().isClientSide)
            analyzer.reconcileBooks();
        return original;
    }
}
