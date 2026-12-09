package dev.illedrabomb.agrigenesis.content;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.network.chat.Component;
import net.neoforged.fml.ModList;

/** Persistent research carrier with optional native Patchouli client view. */
public final class PatchouliResearchBookItem extends ResearchBookItem {
    public PatchouliResearchBookItem(Properties properties) { super(properties); }

    @Override public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack book = player.getItemInHand(hand);
        if (!ModList.get().isLoaded("patchouli")) {
            if (!level.isClientSide)
                player.displayClientMessage(Component.translatable("message.agrigenesis.patchouli_missing"), true);
            return InteractionResultHolder.fail(book);
        }
        // The optional client bridge captures this stack's research snapshot.
        if (level.isClientSide)
            dev.illedrabomb.agrigenesis.client.PatchouliResearchBridge.open(book);
        return InteractionResultHolder.sidedSuccess(book, level.isClientSide);
    }
}
