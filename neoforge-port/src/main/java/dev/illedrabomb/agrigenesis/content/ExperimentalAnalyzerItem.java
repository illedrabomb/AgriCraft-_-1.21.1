package dev.illedrabomb.agrigenesis.content;

import dev.illedrabomb.agrigenesis.config.CropBalanceConfig;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/** Portable creative-only test tool; no persistent internal inventory. */
public final class ExperimentalAnalyzerItem extends Item {
    public ExperimentalAnalyzerItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack held = player.getItemInHand(hand);
        if (!player.getAbilities().instabuild) return InteractionResultHolder.fail(held);
        if (!level.isClientSide) {
            if (!CropBalanceConfig.ENABLE_EXPERIMENTAL_ANALYZER.get()) {
                return InteractionResultHolder.fail(held);
            }
            player.openMenu(new SimpleMenuProvider(
                    (id, inventory, owner) -> new ExperimentalAnalyzerMenu(id, inventory),
                    Component.translatable("container.agrigenesis.experimental_analyzer")));
        }
        return InteractionResultHolder.sidedSuccess(held, level.isClientSide);
    }
}
