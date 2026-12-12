package com.stalemated.simplytweaks.mixin;

import com.stalemated.simplytweaks.fixes.StackingStatusEffectFixer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.LivingEntity;
import net.sweenus.simplyswords.effect.instance.SimplySwordsStatusEffectInstance;
import net.sweenus.simplyswords.util.HelperMethods;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(HelperMethods.class)
public abstract class HelperMethodsMixin {

    @Inject(
            method = "incrementStatusEffect",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;addEffect(Lnet/minecraft/world/effect/MobEffectInstance;)Z",
                    ordinal = 0
            ),
            cancellable = true
    )
    private static void simply_swords_tweaks$fixHigherEffects(LivingEntity livingEntity, MobEffect statusEffect, int duration, int amplifier, int amplifierMax, CallbackInfo ci) {
        if (StackingStatusEffectFixer.handleIncrementStatusEffect(livingEntity, statusEffect, duration, amplifierMax)) {
            ci.cancel();
        }
    }

    @Inject(
            method = "incrementSimplySwordsStatusEffect",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;addEffect(Lnet/minecraft/world/effect/MobEffectInstance;)Z",
                    ordinal = 0
            ),
            cancellable = true
    )
    private static void simply_swords_tweaks$fixHigherSimplySwordsEffects(LivingEntity livingEntity, MobEffect statusEffect, int duration, int amplifier, int amplifierMax, CallbackInfoReturnable<SimplySwordsStatusEffectInstance> cir) {
        SimplySwordsStatusEffectInstance status = StackingStatusEffectFixer.handleIncrementSimplySwordsStatusEffect(livingEntity, statusEffect, duration, amplifierMax);
        if (status != null) {
            cir.setReturnValue(status);
        }
    }
}
