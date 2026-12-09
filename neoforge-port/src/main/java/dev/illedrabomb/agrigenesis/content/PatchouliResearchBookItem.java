package dev.illedrabomb.agrigenesis.content;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.network.chat.Component;
import net.neoforged.fml.ModList;

/** Persistent research carrier; Patchouli rendering bridge is a separate step. */
public final class PatchouliResearchBookItem extends ResearchBookItem {
    public PatchouliResearchBookItem(Properties properties) { super(properties); }

    @Override public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack book = player.getItemInHand(hand);
        if (!ModList.get().isLoaded("patchouli")) {
            if (!level.isClientSide)
                player.displayClientMessage(Component.translatable("message.agrigenesis.patchouli_missing"), true);
            return InteractionResultHolder.fail(book);
        }
        // Interim read-only view of the actual stack until the Patchouli bridge
        // can safely supply per-stack context to custom pages.
        if (level.isClientSide)
            dev.illedrabomb.agrigenesis.client.VanillaResearchBookScreen.open(book);
        return InteractionResultHolder.sidedSuccess(book, level.isClientSide);
    }
}
