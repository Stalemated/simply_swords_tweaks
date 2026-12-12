package com.stalemated.simplytweaks.mixin;

import com.stalemated.simplytweaks.fixes.ElementalVortexFixer;
import net.minecraft.world.entity.LivingEntity;
import net.sweenus.simplyswords.effect.ElementalVortexEffect;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ElementalVortexEffect.class)
public abstract class ElementalVortexEffectMixin {

    @Inject(method = "applyEffectTick", at = @At("HEAD"))
    private void simply_swords_tweaks$resetSourceEntityData(LivingEntity livingEntity, int amplifier, CallbackInfo ci) {
        ElementalVortexFixer.onApplyUpdateEffect((ElementalVortexEffect) (Object) this);
    }
}
