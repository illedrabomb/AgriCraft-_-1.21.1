package dev.illedrabomb.cropgenetics.content;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BoneMealItem;
import net.minecraft.world.item.DispensibleContainerItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TieredItem;
import net.minecraft.world.item.UseAnim;

/** Ordinary held items may harvest; active tools keep their own right-click. */
final class CropHarvestInteractionRules {
    private CropHarvestInteractionRules() {}

    // Datapacks can preserve specialized use on otherwise ordinary block/tool
    // items (e.g. an integration with its own crop-care action).
    static final TagKey<Item> PASSTHROUGH = TagKey.create(Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("cropgenetics", "harvest_interaction_passthrough"));

    static boolean allowsHarvest(ItemStack mainHand, ItemStack offhand) {
        return isOrdinary(mainHand) && isOrdinary(offhand);
    }

    private static boolean isOrdinary(ItemStack stack) {
        if (stack.isEmpty()) return true;
        if (stack.is(PASSTHROUGH)) return false;
        Item item = stack.getItem();
        if (item instanceof BoneMealItem || item instanceof DispensibleContainerItem) return false;
        UseAnim animation = stack.getUseAnimation();
        if (animation != UseAnim.NONE && animation != UseAnim.EAT) return false;
        // Unknown active mod items are deliberately not a generic catch-all.
        // Plain materials, plantable blocks, conventional tools and food are
        // ordinary here; sneaking still uses Minecraft's normal bypass path.
        return animation == UseAnim.EAT || item.getClass() == Item.class
                || item instanceof BlockItem || item instanceof TieredItem
                || item instanceof GeneticSeedItem;
    }
}
