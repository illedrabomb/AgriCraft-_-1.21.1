package dev.illedrabomb.agrigenesis.content;

import dev.illedrabomb.agrigenesis.data.SoilChemistryRule;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional server-side soil probe boundary. No vanilla farmland chemistry is
 * invented, and no world state is stored in the core until a provider exists.
 */
public final class SoilChemistryAccess {
    private SoilChemistryAccess() {}

    public record Sample(SoilChemistryRule.Humidity humidity,
                         SoilChemistryRule.Acidity acidity,
                         SoilChemistryRule.Nutrients nutrients) {
        public Sample {
            Objects.requireNonNull(humidity);
            Objects.requireNonNull(acidity);
            Objects.requireNonNull(nutrients);
        }
    }

    @FunctionalInterface
    public interface Provider {
        /** The supplied position is the supporting soil block, not the crop. */
        Optional<Sample> sample(ServerLevel level, BlockPos soilPos);
    }

    private static volatile Provider provider;

    public static void install(Provider implementation) {
        provider = Objects.requireNonNull(implementation);
    }

    public static void uninstall() {
        provider = null;
    }

    /** Read the same authoritative sample as growth checks, without changing it. */
    public static Optional<Sample> sample(ServerLevel level, BlockPos soilPos) {
        if (!level.isInWorldBounds(soilPos) || !level.hasChunkAt(soilPos)) return Optional.empty();
        Provider active = provider;
        if (active == null) return Optional.empty();
        Optional<Sample> result = active.sample(level, soilPos);
        return result == null ? Optional.empty() : result.map(value -> {
            var soil = level.getBlockState(soilPos);
            var normalized = SoilMoistureRules.normalize(soil,
                    level.getBlockState(soilPos.above()).is(CropBlocks.CROP_STICKS.get()), value);
            return WaterPadIrrigation.apply(level, soilPos, soil, normalized);
        });
    }

    public static boolean matches(ServerLevel level, BlockPos soilPos,
                                  SoilChemistryRule rule, int strength) {
        if (!rule.configured()) return true;
        Optional<Sample> result = sample(level, soilPos);
        if (result.isEmpty()) return false; // Unknown chemistry is NOT success.
        Sample sample = result.get();
        return rule.humidity().map(c -> SoilChemistryRule.matches(
                    SoilChemistryRule.Humidity.class, sample.humidity(), c, strength)).orElse(true)
                && rule.acidity().map(c -> SoilChemistryRule.matches(
                    SoilChemistryRule.Acidity.class, sample.acidity(), c, strength)).orElse(true)
                && rule.nutrients().map(c -> SoilChemistryRule.matches(
                    SoilChemistryRule.Nutrients.class, sample.nutrients(), c, strength)).orElse(true);
    }
}
