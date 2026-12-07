package dev.illedrabomb.cropgenetics.client;

import dev.illedrabomb.cropgenetics.content.CropComponents;
import dev.illedrabomb.cropgenetics.content.CropItems;
import dev.illedrabomb.cropgenetics.content.SeedBrowserCatalog;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.client.model.BakedModelWrapper;

/** Use the active addon's real seed item model in hand, GUI and dropped form. */
final class GeneticSeedSourceModel extends BakedModelWrapper<BakedModel> {
    GeneticSeedSourceModel(BakedModel original) { super(original); }

    private final ItemOverrides sourceOverrides = new ItemOverrides() {
        @Override public BakedModel resolve(BakedModel base, ItemStack stack, ClientLevel level,
                                             LivingEntity entity, int seed) {
            var genome = stack.get(CropComponents.GENOME.get());
            String source = genome == null ? null : SeedBrowserCatalog.visualSource(
                    genome.plantId(), stack.get(CropComponents.ORIGINAL_SEED.get()));
            if (source != null) {
                var key = ResourceLocation.tryParse(source);
                var item = key == null ? Items.AIR : BuiltInRegistries.ITEM.getOptional(key).orElse(Items.AIR);
                if (item != Items.AIR && item != CropItems.GENETIC_SEED.get()) {
                    return Minecraft.getInstance().getItemRenderer().getModel(new ItemStack(item), level, entity, seed);
                }
            }
            return originalModel.getOverrides().resolve(originalModel, stack, level, entity, seed);
        }
    };

    @Override public ItemOverrides getOverrides() { return sourceOverrides; }
}
