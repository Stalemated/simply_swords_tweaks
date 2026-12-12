package com.stalemated.simplytweaks.fixes;

import com.stalemated.simplytweaks.config.SSTConfig;
import com.stalemated.simplytweaks.config.SimplySwordsTweaksConfigRegistry;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.sweenus.simplyswords.effect.instance.SimplySwordsStatusEffectInstance;

public final class StackingStatusEffectFixer {

    private StackingStatusEffectFixer() {}

    public static boolean handleIncrementStatusEffect(LivingEntity livingEntity, MobEffect statusEffect, int duration, int amplifierMax) {
        SSTConfig config = SimplySwordsTweaksConfigRegistry.CONFIG.get();
        if (config != null && !config.fix_status_effect_stacking) {
            return false;
        }

        MobEffectInstance current = livingEntity.getEffect(statusEffect);
        if (current == null) return false;

        int currentDuration = current.getDuration();
        livingEntity.addEffect(new MobEffectInstance(
                statusEffect, Math.max(currentDuration, duration), amplifierMax, false, false, true
        ));

        return true;
    }

    public static SimplySwordsStatusEffectInstance handleIncrementSimplySwordsStatusEffect(LivingEntity livingEntity, MobEffect statusEffect, int duration, int amplifierMax) {
        SSTConfig config = SimplySwordsTweaksConfigRegistry.CONFIG.get();
        if (config != null && !config.fix_status_effect_stacking) {
            return null;
        }

        MobEffectInstance current = livingEntity.getEffect(statusEffect);
        if (current == null) return null;

        int currentDuration = current.getDuration();
        SimplySwordsStatusEffectInstance statusReturn = new SimplySwordsStatusEffectInstance(
                statusEffect, Math.max(currentDuration, duration), amplifierMax, false, false, true
        );

        livingEntity.addEffect(statusReturn);
        return statusReturn;
    }
}
