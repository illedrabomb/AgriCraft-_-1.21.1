package dev.illedrabomb.agrigenesis.compat.jei;

import dev.illedrabomb.agrigenesis.data.*;
import java.util.List;
import java.util.Optional;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MutationConditionsTextTest {
    @Test
    void unconditionalBreedingDoesNotInventSoilOrLightRequirements() {
        var m = new MutationDefinition("minecraft:carrot_plant", "minecraft:wheat_plant",
                "minecraft:potato_plant", 0.75);
        assertEquals(List.of("jei.agrigenesis.conditions.server_note"), keys(PlantConditionsText.extraLines(m)));
    }

    @Test
    void extraBreedingConditionsAreDisplayedWithoutConstructingAPlantRule() {
        var m = new MutationDefinition("minecraft:carrot_plant", "minecraft:wheat_plant",
                "minecraft:potato_plant", 0.75,
                List.of("minecraft:plains"), List.of(), List.of(), List.of("minecraft:the_nether"),
                new EnvironmentFilter(Optional.of(10), Optional.of(90), Optional.of("minecraft:water")),
                new SeasonRule(List.of("spring")),
                new SoilChemistryRule(Optional.empty(), Optional.empty(), Optional.of(
                        new SoilChemistryRule.Condition("high", SoilChemistryRule.Comparison.EQUAL_OR_HIGHER, 0.1))));
        var keys = keys(PlantConditionsText.extraLines(m));
        assertEquals(List.of("biomes_allowed", "dimensions_blocked", "min_y", "max_y",
                "fluid", "seasons", "nutrients", "server_note").stream()
                .map(k -> "jei.agrigenesis.conditions." + k).toList(), keys);
    }

    private static List<String> keys(List<Component> lines) {
        return lines.stream().map(c -> ((TranslatableContents)c.getContents()).getKey()).toList();
    }
}
