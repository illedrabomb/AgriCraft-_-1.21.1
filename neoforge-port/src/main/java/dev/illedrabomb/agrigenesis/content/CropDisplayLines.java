package dev.illedrabomb.agrigenesis.content;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.chat.Component;

/** Shared look-at presentation; never disclose genes before analysis. */
public final class CropDisplayLines {
    private CropDisplayLines() {}
    public static List<Component> lines(CropSticksBlockEntity crop) {
        var genome = crop.genome();
        if (genome == null) return List.of();
        int total = crop.totalGrowthStages() > 0 ? crop.totalGrowthStages() : 8;
        int stage = Math.max(0, Math.min(crop.growthStage(), total - 1));
        List<Component> lines = new ArrayList<>();
        lines.add(Component.translatable("overlay.agrigenesis.crop",
                CropSpeciesNames.label(genome.plantId()), stage, total - 1));
        if (GeneticDisclosure.mayShowGenes(genome, crop.seedAnalyzed())) {
            lines.add(Component.translatable("tooltip.agrigenesis.growth", genome.growth()));
            lines.add(Component.translatable("tooltip.agrigenesis.gain", genome.gain()));
            lines.add(Component.translatable("tooltip.agrigenesis.strength", genome.strength()));
        } else {
            lines.add(Component.translatable("tooltip.agrigenesis.unanalyzed"));
        }
        return List.copyOf(lines);
    }
}
