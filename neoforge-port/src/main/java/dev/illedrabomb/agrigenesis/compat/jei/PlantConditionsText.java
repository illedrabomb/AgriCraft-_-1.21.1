package dev.illedrabomb.agrigenesis.compat.jei;

import dev.illedrabomb.agrigenesis.data.PlantConditionsView;
import dev.illedrabomb.agrigenesis.data.SoilChemistryRule;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

/** Text is derived from the latest server rules, never from default species. */
public final class PlantConditionsText {
    private PlantConditionsText() {}

    public static List<Component> lines(PlantConditionsView.Entry plant) {
        var rules = plant.requirements();
        List<Component> lines = new ArrayList<>();
        lines.add(Component.translatable("jei.agrigenesis.conditions.plant", plant.plantId()));
        if (rules.soilBlock().isPresent()) {
            String blockId = rules.soilBlock().orElseThrow();
            ResourceLocation key = ResourceLocation.tryParse(blockId);
            String name = key == null ? blockId : BuiltInRegistries.BLOCK.getOptional(key)
                    .map(block -> block.getName().getString()).orElse(blockId);
            lines.add(Component.translatable("jei.agrigenesis.conditions.soil_block", name, blockId));
        } else {
            lines.add(Component.translatable("jei.agrigenesis.conditions.soil_tag",
                    Component.translatableWithFallback("tag.block." + rules.soilTag().orElse("?").replace(':','.'),
                            "#" + rules.soilTag().orElse("?"))));
        }
        lines.add(Component.translatable("jei.agrigenesis.conditions.light",
                rules.minLight(), rules.maxLight()));
        if (rules.lightTolerance() > 0)
            lines.add(Component.translatable("jei.agrigenesis.conditions.tolerance", rules.lightTolerance()));

        switch (plant.siteRule()) {
            case SUGAR_CANE_ADJACENT_WATER -> lines.add(Component.translatable("jei.agrigenesis.conditions.sugar_cane"));
            case CACTUS_CLEAR_SIDES -> lines.add(Component.translatable("jei.agrigenesis.conditions.cactus"));
            case MUSHROOM_DARKNESS_EXEMPTION -> lines.add(Component.translatable("jei.agrigenesis.conditions.mushroom"));
            case NONE -> { }
        }

        lines.addAll(extraLines(rules));
        return List.copyOf(lines);
    }

    /** Extra breeding restrictions have no separate soil/light rule. */
    public static List<Component> extraLines(dev.illedrabomb.agrigenesis.data.PlantRequirements rules) {
        return extraLines(rules.allowedBiomes(), rules.blockedBiomes(), rules.allowedDimensions(),
                rules.blockedDimensions(), rules.environment(), rules.seasonRule(), rules.soilChemistry());
    }

    public static List<Component> extraLines(dev.illedrabomb.agrigenesis.data.MutationDefinition rules) {
        return extraLines(rules.allowedBiomes(), rules.blockedBiomes(), rules.allowedDimensions(),
                rules.blockedDimensions(), rules.environment(), rules.seasonRule(), rules.soilChemistry());
    }

    private static List<Component> extraLines(List<String> allowedBiomes, List<String> blockedBiomes,
            List<String> allowedDimensions, List<String> blockedDimensions,
            dev.illedrabomb.agrigenesis.data.EnvironmentFilter env,
            dev.illedrabomb.agrigenesis.data.SeasonRule seasons, SoilChemistryRule chemistry) {
        List<Component> lines = new ArrayList<>();
        addIds(lines, "biomes_allowed", allowedBiomes);
        addIds(lines, "biomes_blocked", blockedBiomes);
        addIds(lines, "dimensions_allowed", allowedDimensions);
        addIds(lines, "dimensions_blocked", blockedDimensions);
        env.minY().ifPresent(y -> lines.add(Component.translatable("jei.agrigenesis.conditions.min_y", y)));
        env.maxY().ifPresent(y -> lines.add(Component.translatable("jei.agrigenesis.conditions.max_y", y)));
        env.fluidId().ifPresent(id -> lines.add(Component.translatable("jei.agrigenesis.conditions.fluid", id)));
        addIds(lines, "seasons", seasons.allowedSeasons());
        addChemistry(lines, "humidity", chemistry.humidity());
        addChemistry(lines, "acidity", chemistry.acidity());
        addChemistry(lines, "nutrients", chemistry.nutrients());
        lines.add(Component.translatable("jei.agrigenesis.conditions.server_note"));
        return List.copyOf(lines);
    }

    private static void addIds(List<Component> lines, String key, List<String> ids) {
        if (!ids.isEmpty()) lines.add(Component.translatable("jei.agrigenesis.conditions." + key,
                String.join(", ", ids)));
    }

    private static void addChemistry(List<Component> lines, String key,
                                     java.util.Optional<SoilChemistryRule.Condition> condition) {
        condition.ifPresent(rule -> lines.add(Component.translatable("jei.agrigenesis.conditions." + key,
                rule.category(), rule.comparison().name(), rule.toleranceFactor())));
    }
}
