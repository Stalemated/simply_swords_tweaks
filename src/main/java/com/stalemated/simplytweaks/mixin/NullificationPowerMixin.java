package com.stalemated.simplytweaks.mixin;

import com.stalemated.simplytweaks.netherfused.NullificationCooldownManager;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.sweenus.simplyswords.power.powers.NullificationPower;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(NullificationPower.class)
public abstract class NullificationPowerMixin {

    @Redirect(
            method = "postHit",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;hasEffect(Lnet/minecraft/world/effect/MobEffect;)Z"
            )
    )
    private boolean simply_swords_tweaks$redirectHasStatusEffect(LivingEntity attacker, MobEffect mobEffect) {
        return NullificationCooldownManager.isCoolingDown(attacker, mobEffect);
    }

    @Redirect(
            method = "postHit",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;addEffect(Lnet/minecraft/world/effect/MobEffectInstance;Lnet/minecraft/world/entity/Entity;)Z"
            )
    )
    private boolean simply_swords_tweaks$redirectAddStatusEffect(LivingEntity attacker, MobEffectInstance mobEffectInstance, Entity entity) {
        return NullificationCooldownManager.applyCooldown(attacker, mobEffectInstance, entity);
    }
}
