package io.github.andriyko69.extendedleaves;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class ExtendedLeavesConfig {
    public static final int PROPERTY_MAX_DISTANCE = 32;

    public static final ModConfigSpec SPEC;
    public static final ModConfigSpec.IntValue DECAY_DISTANCE;

    private static int decayDistance;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

        DECAY_DISTANCE = builder
                .comment("Maximum leaf decay distance. Vanilla is 7.")
                .worldRestart()
                .defineInRange("decayDistance", 8, 7, PROPERTY_MAX_DISTANCE);

        SPEC = builder.build();
        decayDistance = 8;
    }

    private ExtendedLeavesConfig() {
    }

    public static void bake() {
        decayDistance = DECAY_DISTANCE.get();
    }

    public static int getDecayDistance() {
        return decayDistance;
    }
}