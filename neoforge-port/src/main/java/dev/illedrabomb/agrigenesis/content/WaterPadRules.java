package dev.illedrabomb.agrigenesis.content;

/** Small shared rules for contained water, never fluid generation or soil reset. */
public final class WaterPadRules {
    public enum Action { FILL, DRAIN, NONE }
    private WaterPadRules() {}
    public static Action bucketAction(boolean filled, boolean waterBucket, boolean emptyBucket) {
        return !filled && waterBucket ? Action.FILL : filled && emptyBucket ? Action.DRAIN : Action.NONE;
    }
    /** Unspecified humidity means an ordinary crop, not permission for dry or flooded basins. */
    public static boolean allowsHumidity(dev.illedrabomb.agrigenesis.data.SoilChemistryRule.Humidity actual,
            java.util.Optional<dev.illedrabomb.agrigenesis.data.SoilChemistryRule.Condition> requirement, int strength) {
        if (requirement.isPresent()) return dev.illedrabomb.agrigenesis.data.SoilChemistryRule.matches(
                dev.illedrabomb.agrigenesis.data.SoilChemistryRule.Humidity.class, actual, requirement.get(), strength);
        return actual == dev.illedrabomb.agrigenesis.data.SoilChemistryRule.Humidity.DAMP
                || actual == dev.illedrabomb.agrigenesis.data.SoilChemistryRule.Humidity.WET;
    }
    public static dev.illedrabomb.agrigenesis.data.SoilChemistryRule.Humidity basinHumidity(
            net.minecraft.world.level.block.state.BlockState state) {
        return WaterPadBlock.isFilled(state) ? dev.illedrabomb.agrigenesis.data.SoilChemistryRule.Humidity.WATERY
                : WaterPadBlock.isStraw(state) ? dev.illedrabomb.agrigenesis.data.SoilChemistryRule.Humidity.DAMP
                : dev.illedrabomb.agrigenesis.data.SoilChemistryRule.Humidity.DRY;
    }
    public static SoilChemistryAccess.Sample afterTransfer(SoilChemistryAccess.Sample before,
                                                          SoilChemistryAccess.Sample targetProfile) {
        return new SoilChemistryAccess.Sample(targetProfile.humidity(), before.acidity(), before.nutrients());
    }

    /** Roll back a verified replacement if persistence rejects it. Never pay on failure. */
    public static boolean commitTransfer(java.util.function.BooleanSupplier replace,
                                         java.util.function.BooleanSupplier verify,
                                         java.util.function.BooleanSupplier persist,
                                         Runnable exchange,
                                         java.util.function.BooleanSupplier rollback) {
        if (!replace.getAsBoolean() || !verify.getAsBoolean()) return false;
        if (!persist.getAsBoolean()) {
            if (!rollback.getAsBoolean())
                throw new IllegalStateException("Water pad rollback failed; manual review required");
            return false;
        }
        exchange.run();
        return true;
    }

    public static boolean commitTransfer(java.util.function.BooleanSupplier replace,
                                         java.util.function.BooleanSupplier verify,
                                         java.util.function.BooleanSupplier persist,
                                         Runnable exchangeBucket) {
        if (!replace.getAsBoolean() || !verify.getAsBoolean()) return false;
        if (!persist.getAsBoolean())
            throw new IllegalStateException("Water pad changed but soil persistence failed; manual review required");
        exchangeBucket.run();
        return true;
    }
}
