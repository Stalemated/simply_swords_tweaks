package com.stalemated.simplytweaks.mixin;

import com.stalemated.simplytweaks.battlestandard.BattleStandardCombatContext;
import com.stalemated.simplytweaks.battlestandard.BattleStandardDarkHandler;
import net.sweenus.simplyswords.entity.BattleStandardDarkEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BattleStandardDarkEntity.class)
public abstract class BattleStandardDarkEntityMixin {

    @Shadow
    public String standardType;

    @Inject(method = "baseTick", at = @At("HEAD"))
    private void simply_swords_tweaks$startCombatContext(CallbackInfo ci) {
        BattleStandardCombatContext.enter();
    }

    @Inject(method = "baseTick", at = @At("RETURN"))
    private void simply_swords_tweaks$endCombatContext(CallbackInfo ci) {
        BattleStandardCombatContext.exit();
    }

    @ModifyArg(
            method = "baseTick",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/sweenus/simplyswords/util/HelperMethods;incrementStatusEffect(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/effect/MobEffect;III)V"
            ),
            index = 4
    )
    private int simply_swords_tweaks$modifyHasteAmplifier(int originalValue) {
        return BattleStandardDarkHandler.getHasteAmplifier(this.standardType, originalValue);
    }

    @ModifyConstant(
            method = "baseTick",
            constant = @Constant(floatValue = 3.0f, ordinal = 0)
    )
    private float simply_swords_tweaks$modifyHasteRadius(float originalValue) {
        return BattleStandardDarkHandler.getHasteRadius(this.standardType, originalValue);
    }

    @ModifyConstant(
            method = "baseTick",
            constant = @Constant(intValue = 6, ordinal = 1)
    )
    private int simply_swords_tweaks$modifyAbyssalStandardAoeRadius(int originalValue) {
        return BattleStandardDarkHandler.getAbyssalAoeRadius(originalValue);
    }

    @ModifyConstant(
            method = "baseTick",
            constant = @Constant(intValue = 2, ordinal = 0)
    )
    private int simply_swords_tweaks$modifyGaleforceAoeRadius(int originalValue) {
        return BattleStandardDarkHandler.getGaleforceAoeRadius(originalValue);
    }

    @ModifyArg(
            method = "baseTick",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/sweenus/simplyswords/util/HelperMethods;incrementSimplySwordsStatusEffect(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/effect/MobEffect;III)Lnet/sweenus/simplyswords/effect/instance/SimplySwordsStatusEffectInstance;"
            ),
            index = 4
    )
    private int simply_swords_tweaks$modifyPainAmplifier(int originalValue) {
        return BattleStandardDarkHandler.getGaleforcePainAmplifier(originalValue);
    }

    @ModifyConstant(
            method = "baseTick",
            constant = @Constant(intValue = 2, ordinal = 0),
            slice = @Slice(
                    from = @At(value = "CONSTANT", args = "intValue=80")
            )
    )
    private int simply_swords_tweaks$modifyAbyssalStandardAoeHasteAmplifier(int originalValue) {
        return BattleStandardDarkHandler.getAbyssalAoeHasteAmplifier(originalValue);
    }

    @ModifyConstant(
            method = "baseTick",
            constant = @Constant(intValue = 0, ordinal = 0),
            slice = @Slice(
                    from = @At(value = "CONSTANT", args = "intValue=120")
            )
    )
    private int simply_swords_tweaks$modifyAbyssalStandardAoeSlownessAmplifier(int originalValue) {
        return BattleStandardDarkHandler.getAbyssalAoeSlownessAmplifier(originalValue);
    }
}
