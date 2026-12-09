package dev.illedrabomb.agrigenesis.content;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/** New independent Vanilla-rendered research book. */
public final class VanillaResearchBookItem extends ResearchBookItem {
    public VanillaResearchBookItem(Properties properties) { super(properties); }

    @Override public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack book = player.getItemInHand(hand);
        if (level.isClientSide)
            dev.illedrabomb.agrigenesis.client.VanillaResearchBookScreen.open(book);
        return InteractionResultHolder.sidedSuccess(book, level.isClientSide);
    }
}
