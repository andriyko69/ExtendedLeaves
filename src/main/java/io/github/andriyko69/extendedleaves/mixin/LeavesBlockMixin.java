package io.github.andriyko69.extendedleaves.mixin;

import io.github.andriyko69.extendedleaves.ExtendedLeavesConfig;
import net.minecraft.world.level.block.LeavesBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(LeavesBlock.class)
public abstract class LeavesBlockMixin {
    @ModifyConstant(method = "updateDistance", constant = @Constant(intValue = 7))
    private static int extendedleaves$updateDistanceMax(int original) {
        return ExtendedLeavesConfig.getDecayDistance();
    }

    @ModifyConstant(method = "getDistanceAt", constant = @Constant(intValue = 7))
    private static int extendedleaves$getDistanceAtMax(int original) {
        return ExtendedLeavesConfig.getDecayDistance();
    }

    @ModifyConstant(method = "isRandomlyTicking", constant = @Constant(intValue = 7))
    private int extendedleaves$isRandomlyTickingMax(int original) {
        return ExtendedLeavesConfig.getDecayDistance();
    }

    @ModifyConstant(method = "decaying", constant = @Constant(intValue = 7))
    private static int extendedleaves$decayingMax(int original) {
        return ExtendedLeavesConfig.getDecayDistance();
    }
}