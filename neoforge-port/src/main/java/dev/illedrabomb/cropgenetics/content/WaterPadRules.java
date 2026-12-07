package dev.illedrabomb.cropgenetics.content;

/** Small shared rules for contained water, never fluid generation or soil reset. */
public final class WaterPadRules {
    public enum Action { FILL, DRAIN, NONE }
    private WaterPadRules() {}
    public static Action bucketAction(boolean filled, boolean waterBucket, boolean emptyBucket) {
        return !filled && waterBucket ? Action.FILL : filled && emptyBucket ? Action.DRAIN : Action.NONE;
    }
    public static SoilChemistryAccess.Sample afterTransfer(SoilChemistryAccess.Sample before,
                                                          SoilChemistryAccess.Sample targetProfile) {
        return new SoilChemistryAccess.Sample(targetProfile.humidity(), before.acidity(), before.nutrients());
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
