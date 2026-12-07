package dev.illedrabomb.cropgenetics.content;

import dev.illedrabomb.cropgenetics.data.SoilChemistryRule;
import java.util.Optional;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SoilProbeTextTest {
    private String key(Component text) { return ((TranslatableContents) text.getContents()).getKey(); }
    private Component argument(Component text) { return (Component) ((TranslatableContents) text.getContents()).getArgs()[0]; }

    @Test void showsActualSampleRatherThanPlantRequirementsOrAnInventedDefault() {
        var soil = new SoilChemistryAccess.Sample(SoilChemistryRule.Humidity.WET,
                SoilChemistryRule.Acidity.SLIGHTLY_ACIDIC,SoilChemistryRule.Nutrients.HIGH);
        var lines=SoilProbeText.actual(Optional.of(soil));
        assertEquals(3,lines.size());
        assertEquals("soil.cropgenetics.value.humidity.wet",key(argument(lines.get(0))));
        assertEquals("soil.cropgenetics.value.acidity.slightly_acidic",key(argument(lines.get(1))));
        assertEquals("soil.cropgenetics.value.nutrients.high",key(argument(lines.get(2))));
        assertEquals("soil.cropgenetics.probe.unknown",key(SoilProbeText.actual(Optional.empty()).getFirst()));
    }

    @Test void riceTargetShowsWateryMinimumSeparatelyFromActualWetSample() {
        var requirement = new SoilChemistryRule(Optional.of(new SoilChemistryRule.Condition("watery",
                SoilChemistryRule.Comparison.EQUAL_OR_HIGHER,.15)),Optional.empty(),Optional.empty());
        var lines=SoilProbeText.required(requirement);
        assertEquals("soil.cropgenetics.probe.humidity",key(lines.getFirst()));
        var comparison=argument(lines.getFirst());
        assertEquals("soil.cropgenetics.comparison.equal_or_higher",key(comparison));
        assertEquals("soil.cropgenetics.value.humidity.watery",key(argument(comparison)));
        assertEquals(2,lines.size(),"Requirement plus general tolerance note, no private genes");
        assertEquals("soil.cropgenetics.probe.no_requirements",key(SoilProbeText.required(SoilChemistryRule.UNRESTRICTED).getFirst()));
    }

    @Test void legacyCategoryAliasesStillHaveReadableTranslations() {
        var requirement = new SoilChemistryRule(Optional.of(new SoilChemistryRule.Condition("moist",
                SoilChemistryRule.Comparison.EQUAL,.15)),Optional.empty(),Optional.empty());
        assertEquals("soil.cropgenetics.value.humidity.damp",key(argument(argument(SoilProbeText.required(requirement).getFirst()))));
    }
}
