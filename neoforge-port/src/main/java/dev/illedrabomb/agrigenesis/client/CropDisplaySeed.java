package dev.illedrabomb.agrigenesis.client;

import dev.illedrabomb.agrigenesis.content.CropItems;
import dev.illedrabomb.agrigenesis.content.CropSticksBlockEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/** Display-only stack: never copy genome or private source provenance. */
public final class CropDisplaySeed {
    private CropDisplaySeed() {}
    public static ItemStack icon(CropSticksBlockEntity crop) {
        var genome = crop.genome();
        if (genome == null) return ItemStack.EMPTY;
        var view = ClientPlantConditions.current().orElse(null);
        if (view != null) {
            for (var entry : view.plants()) {
                if (!entry.plantId().equals(genome.plantId())) continue;
                for (String id : entry.seedItems()) {
                    var key = ResourceLocation.tryParse(id);
                    if (key == null) continue;
                    var item = BuiltInRegistries.ITEM.getOptional(key).orElse(Items.AIR);
                    if (item != Items.AIR) return new ItemStack(item);
                }
            }
        }
        return new ItemStack(CropItems.GENETIC_SEED.get());
    }
}
