package dev.illedrabomb.agrigenesis.content;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.network.chat.Component;
import java.util.List;

/** Base item for independent research book presentations. */
public abstract class ResearchBookItem extends Item {
    protected ResearchBookItem(Properties properties) { super(properties.stacksTo(1)); }

    @Override public void appendHoverText(ItemStack stack, TooltipContext context,
                                          List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);
        tooltip.add(Component.translatable("tooltip.agrigenesis.journal_discovered",
                ResearchBookData.discovered(stack).size()));
    }
}
