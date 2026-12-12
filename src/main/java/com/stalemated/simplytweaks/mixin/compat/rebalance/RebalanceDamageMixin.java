package com.stalemated.simplytweaks.mixin.compat.rebalance;

import com.stalemated.lib.mixin.RequiresMod;
import com.stalemated.simplytweaks.compat.rebalance.RebalanceCompat;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@RequiresMod("rebalance")
@Mixin(value = LivingEntity.class, priority = 2000)
public abstract class RebalanceDamageMixin {

    @Inject(method = "getDamageAfterMagicAbsorb", at = @At("RETURN"), cancellable = true)
    private void simply_swords_tweaks$applyRebalanceDamage(DamageSource damageSource, float amount, CallbackInfoReturnable<Float> cir) {

        float modified = RebalanceCompat.modifyDamage((LivingEntity) (Object) this, amount, cir.getReturnValue());
        cir.setReturnValue(modified);
    }
}
