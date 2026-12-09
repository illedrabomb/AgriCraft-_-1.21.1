package dev.illedrabomb.agrigenesis.client;

import dev.illedrabomb.agrigenesis.content.CropSpeciesNames;
import dev.illedrabomb.agrigenesis.content.SeedSpeciesCatalog;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/** Resolve only known display mappings; never guess unrelated mod items. */
final class ResearchBookIcons {
    private ResearchBookIcons() {}

    static ItemStack produce(String species) {
        String id = SeedSpeciesCatalog.vanillaProduceForSpecies(species);
        if (id == null) id = CropSpeciesNames.preferredProduceItem(species);
        ResourceLocation key = id == null ? null : ResourceLocation.tryParse(id);
        if (key == null) return new ItemStack(Items.BOOK);
        return BuiltInRegistries.ITEM.getOptional(key)
                .filter(item -> item != Items.AIR)
                .map(ItemStack::new).orElseGet(() -> new ItemStack(Items.BOOK));
    }
}
