package io.github.andriyko69.extendedleaves;

import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;

@Mod(ExtendedLeaves.MOD_ID)
public final class ExtendedLeaves {
    public static final String MOD_ID = "extendedleaves";

    public ExtendedLeaves(ModContainer container) {
        container.registerConfig(ModConfig.Type.STARTUP, ExtendedLeavesConfig.SPEC);
        ExtendedLeavesConfig.bake();
    }
}