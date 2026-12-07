package dev.illedrabomb.cropgenetics.content;

import dev.illedrabomb.cropgenetics.data.SoilChemistryRule;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import net.minecraft.network.chat.Component;

/** Localized public soil values. Does not inspect or reveal a plant's genes. */
public final class SoilProbeText {
    private SoilProbeText() {}
    public static List<Component> actual(Optional<SoilChemistryAccess.Sample> sample) {
        if (sample.isEmpty()) return List.of(Component.translatable("soil.cropgenetics.probe.unknown"));
        var value = sample.get();
        return List.of(line("humidity",value.humidity().name()), line("acidity",value.acidity().name()),
                line("nutrients",value.nutrients().name()));
    }
    private static Component value(String dimension, String category) {
        String normalized = switch (dimension) {
            case "humidity" -> SoilChemistryRule.parse(SoilChemistryRule.Humidity.class, category).name();
            case "acidity" -> SoilChemistryRule.parse(SoilChemistryRule.Acidity.class, category).name();
            case "nutrients" -> SoilChemistryRule.parse(SoilChemistryRule.Nutrients.class, category).name();
            default -> throw new IllegalArgumentException("Unknown soil dimension");
        };
        return Component.translatable("soil.cropgenetics.value." + dimension + "." + normalized.toLowerCase(Locale.ROOT));
    }
    private static Component line(String dimension, String category) {
        return Component.translatable("soil.cropgenetics.probe."+dimension, value(dimension,category));
    }
    public static List<Component> required(SoilChemistryRule rules) {
        var lines = new ArrayList<Component>();
        requirement(lines,"humidity",rules.humidity());
        requirement(lines,"acidity",rules.acidity());
        requirement(lines,"nutrients",rules.nutrients());
        if (lines.isEmpty()) lines.add(Component.translatable("soil.cropgenetics.probe.no_requirements"));
        else lines.add(Component.translatable("soil.cropgenetics.probe.tolerance"));
        return List.copyOf(lines);
    }
    private static void requirement(List<Component> lines, String dimension, Optional<SoilChemistryRule.Condition> rule) {
        rule.ifPresent(condition -> lines.add(Component.translatable("soil.cropgenetics.probe."+dimension,
                Component.translatable("soil.cropgenetics.comparison."+condition.comparison().name().toLowerCase(Locale.ROOT),
                        value(dimension,condition.category())))));
    }
}
