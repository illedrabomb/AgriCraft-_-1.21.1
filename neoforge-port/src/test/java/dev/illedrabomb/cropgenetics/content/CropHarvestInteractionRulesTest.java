package dev.illedrabomb.cropgenetics.content;

import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CropHarvestInteractionRulesTest {
    @Test
    void materialsBuildingBlocksConventionalToolsAndFoodCanHarvest() {
        for (Item item : new Item[]{Items.STICK, Items.STONE, Items.TORCH,
                Items.WHEAT_SEEDS, Items.CARROT, Items.APPLE,
                Items.NETHERITE_HOE, Items.IRON_PICKAXE, Items.DIAMOND_SWORD,
                CropItems.GENETIC_SEED.get(), CropItems.CROP_STICKS.get()}) {
            ItemStack held = new ItemStack(item);
            assertTrue(CropHarvestInteractionRules.allowsHarvest(held, ItemStack.EMPTY), item.toString());
            assertTrue(CropHarvestInteractionRules.allowsHarvest(ItemStack.EMPTY, held), item.toString());
        }
        assertTrue(CropHarvestInteractionRules.allowsHarvest(ItemStack.EMPTY, ItemStack.EMPTY));
        assertTrue(CropHarvestInteractionRules.allowsHarvest(
                new ItemStack(Items.STONE), new ItemStack(Items.TORCH)));
    }

    @Test
    void activeItemsInEitherHandKeepTheirOwnUseAction() {
        for (Item item : new Item[]{Items.BONE_MEAL, Items.WATER_BUCKET, Items.LAVA_BUCKET,
                Items.BUCKET, Items.POWDER_SNOW_BUCKET, Items.MILK_BUCKET,
                Items.BOW, Items.CROSSBOW, Items.SHIELD, Items.TRIDENT,
                Items.FISHING_ROD, Items.SPYGLASS, Items.BRUSH, Items.GOAT_HORN,
                Items.POTION, Items.SPLASH_POTION, Items.SNOWBALL,
                Items.ENDER_PEARL, Items.FLINT_AND_STEEL,
                CropItems.SEED_JOURNAL.get(), CropItems.SOIL_PROBE.get()}) {
            ItemStack active = new ItemStack(item);
            assertFalse(CropHarvestInteractionRules.allowsHarvest(active, ItemStack.EMPTY), item.toString());
            assertFalse(CropHarvestInteractionRules.allowsHarvest(ItemStack.EMPTY, active), item.toString());
            assertFalse(CropHarvestInteractionRules.allowsHarvest(new ItemStack(Items.STONE), active), item.toString());
        }
    }

    @Test
    void specializedItemsWithoutLongUseAnimationArePreserved() {
        // Registered examples exercise the conservative subclass boundary
        // without attempting to add an item to an already frozen registry.
        for (Item item : new Item[]{Items.SHEARS, Items.WRITTEN_BOOK,
                CropItems.SEED_JOURNAL.get()}) {
            ItemStack stack = new ItemStack(item);
            assertEquals(net.minecraft.world.item.UseAnim.NONE, stack.getUseAnimation());
            assertFalse(CropHarvestInteractionRules.allowsHarvest(stack, ItemStack.EMPTY));
        }
    }

    @Test
    void classificationNeverChangesHeldAmountsNamesOrToolDamage() {
        ItemStack tool = new ItemStack(Items.IRON_HOE);
        tool.setDamageValue(7);
        tool.set(DataComponents.CUSTOM_NAME, Component.literal("keep my hoe"));
        ItemStack before = tool.copy();
        ItemStack food = new ItemStack(Items.CARROT, 12);
        ItemStack foodBefore = food.copy();
        assertTrue(CropHarvestInteractionRules.allowsHarvest(tool, food));
        assertTrue(ItemStack.isSameItemSameComponents(before, tool));
        assertEquals(before.getCount(), tool.getCount());
        assertTrue(ItemStack.isSameItemSameComponents(foodBefore, food));
        assertEquals(12, food.getCount());
    }
}
