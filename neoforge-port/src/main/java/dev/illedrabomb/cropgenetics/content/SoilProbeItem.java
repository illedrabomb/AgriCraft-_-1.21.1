package dev.illedrabomb.cropgenetics.content;

import dev.illedrabomb.cropgenetics.CropGeneticsMod;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import java.util.List;

/** Player-readable soil inspection; no treatment, harvest, consumption or durability. */
public final class SoilProbeItem extends Item {
    public SoilProbeItem(Properties properties) { super(properties.stacksTo(1)); }

    @Override public InteractionResult useOn(UseOnContext context) {
        inspect(context.getLevel(), context.getClickedPos(), context.getPlayer());
        return InteractionResult.sidedSuccess(context.getLevel().isClientSide);
    }

    static void inspect(Level level, BlockPos clicked, Player player) {
        if (!(level instanceof ServerLevel server) || player == null || !server.hasChunkAt(clicked)) return;
        boolean sticks = server.getBlockState(clicked).is(CropBlocks.CROP_STICKS.get());
        BlockPos soil = sticks ? clicked.below() : clicked;
        var sample = SoilChemistryAccess.sample(server, soil);
        player.displayClientMessage(Component.translatable("soil.cropgenetics.probe.position", soil.getX(), soil.getY(), soil.getZ()), false);
        for (Component line : SoilProbeText.actual(sample)) player.displayClientMessage(line, false);

        String species = null;
        if (sticks && server.getBlockEntity(clicked) instanceof CropSticksBlockEntity crop && crop.genome() != null)
            species = crop.genome().plantId();
        if (species == null) {
            // Hold the probe in the main hand and the seed in the offhand to
            // compare an unplanted plot. Only the species is read, never genes.
            for (ItemStack held : List.of(player.getMainHandItem(), player.getOffhandItem())) {
                var genome = held.get(CropComponents.GENOME.get());
                if (genome != null && CropItems.isGeneticSeedStack(held)) species = genome.plantId();
                else {
                    var plant = CropGeneticsMod.plants().plantForSeed(BuiltInRegistries.ITEM.getKey(held.getItem()).toString());
                    if (plant.isPresent()) species = plant.get().id();
                }
                if (species != null) break;
            }
        }
        var plant = species == null ? null : CropGeneticsMod.plants().plants().get(species);
        if (plant != null) {
            player.displayClientMessage(Component.translatable("soil.cropgenetics.probe.requirements", CropSpeciesNames.label(species)), false);
            for (Component line : SoilProbeText.required(plant.requirements().soilChemistry()))
                player.displayClientMessage(line, false);
        }
    }

    @Override public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> lines, TooltipFlag flags) {
        super.appendHoverText(stack, context, lines, flags);
        lines.add(Component.translatable("tooltip.cropgenetics.soil_probe"));
        lines.add(Component.translatable("tooltip.cropgenetics.soil_probe_compare"));
    }
}
