package dev.illedrabomb.agrigenesis.content;

import dev.illedrabomb.agrigenesis.CropGeneticsMod;
import dev.illedrabomb.agrigenesis.config.CropBalanceConfig;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

/** Session-local inventory, returned on close; never persisted inside the tool. */
public final class ExperimentalAnalyzerMenu extends AbstractContainerMenu {
    private final Player owner;
    private final SimpleContainer inputs = new SimpleContainer(ExperimentalBookBatch.SLOT_COUNT);
    private boolean reconciling;

    public ExperimentalAnalyzerMenu(int id, Inventory inventory) {
        super(CropMenus.EXPERIMENTAL_ANALYZER.get(), id);
        owner = inventory.player;
        for (int i = 0; i < ExperimentalBookBatch.SLOT_COUNT; i++) {
            final int index = i;
            addSlot(new Slot(inputs, i, i == 0 ? 80 : 44 + (i - 1) * 24, i == 0 ? 24 : 52) {
                @Override public boolean mayPlace(ItemStack stack) {
                    if (!stillValid(owner) || stack.isEmpty()) return false;
                    if (index != 0) return stack.is(CropItems.SEED_JOURNAL.get());
                    if (stack.is(CropItems.SEED_JOURNAL.get())) return false;
                    return owner.level().isClientSide || CropItems.isGeneticSeedStack(stack)
                            || CropGeneticsSeedRecognition.isUnmodifiedRegisteredSeed(stack);
                }
                @Override public int getMaxStackSize() { return index == 0 ? 64 : 1; }
            });
        }
        for (int row = 0; row < 3; row++)
            for (int col = 0; col < 9; col++)
                addSlot(new Slot(inventory, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
        for (int col = 0; col < 9; col++)
            addSlot(new Slot(inventory, col, 8 + col * 18, 142));
        inputs.addListener(this::slotsChanged);
    }

    @Override public boolean stillValid(Player player) {
        return player == owner && player.getAbilities().instabuild
                && (player.level().isClientSide || CropBalanceConfig.ENABLE_EXPERIMENTAL_ANALYZER.get());
    }

    @Override public void slotsChanged(Container container) {
        if (container != inputs || owner.level().isClientSide || reconciling || !stillValid(owner)) return;
        reconciling = true;
        try {
            ItemStack seed = inputs.getItem(0);
            if (!seed.isEmpty() && (CropItems.isGeneticSeedStack(seed)
                    || CropGeneticsSeedRecognition.isUnmodifiedRegisteredSeed(seed))) {
                ItemStack analyzed = CropItems.analyzedSeedCopy(seed);
                if (!ItemStack.matches(seed, analyzed)) inputs.setItem(0, analyzed);
            }
            ItemStack analyzed = inputs.getItem(0);
            ExperimentalBookBatch.reconcile(index -> {
                ItemStack book = inputs.getItem(index);
                if (!book.is(CropItems.SEED_JOURNAL.get())) return false;
                boolean changed = false;
                if (CropItems.isAnalyzed(analyzed) && CropItems.hasGenome(analyzed))
                    changed = SeedJournalItem.recordDiscovery(book, analyzed.get(CropComponents.GENOME.get()).plantId());
                changed |= SeedJournalItem.refreshKnownMutations(book, CropGeneticsMod.plants().snapshot().mutations());
                return changed;
            });
        } finally {
            reconciling = false;
        }
    }

    // Disable shift-click in this first test UI to avoid ambiguous routing.
    @Override public ItemStack quickMoveStack(Player player, int index) { return ItemStack.EMPTY; }

    @Override public void removed(Player player) {
        super.removed(player);
        if (!player.level().isClientSide) clearContainer(player, inputs);
    }
}
