package com.stalemated.simplytweaks.netherfused;

import com.stalemated.simplytweaks.config.SSTConfig;
import com.stalemated.simplytweaks.config.SimplySwordsTweaksConfigRegistry;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@SuppressWarnings("resource")
public final class NullificationCooldownManager {

    private static final Map<UUID, Long> COOLDOWN_MAP = new ConcurrentHashMap<>();
    private static final int TICKS_PER_SECOND = 20;

    private NullificationCooldownManager() {}

    public static boolean isCoolingDown(LivingEntity attacker, MobEffect originalEffect) {
        SSTConfig config = SimplySwordsTweaksConfigRegistry.CONFIG.get();
        if (config == null || !config.nullification_prevent_battle_fatigue) {
            return attacker.hasEffect(originalEffect);
        }

        long currentTime = attacker.level().getGameTime();
        Long lastCast = COOLDOWN_MAP.get(attacker.getUUID());
        if (lastCast == null) {
            return false;
        }

        long elapsed = currentTime - lastCast;
        float cooldown = config.nullification_cooldown * TICKS_PER_SECOND;
        if (elapsed >= 0 && elapsed < cooldown) {
            return true;
        }

        COOLDOWN_MAP.remove(attacker.getUUID());
        return false;
    }

    public static boolean applyCooldown(LivingEntity attacker, MobEffectInstance effectInstance, Entity source) {
        SSTConfig config = SimplySwordsTweaksConfigRegistry.CONFIG.get();
        if (config == null || !config.nullification_prevent_battle_fatigue) {
            return attacker.addEffect(effectInstance, source);
        }

        COOLDOWN_MAP.put(attacker.getUUID(), attacker.level().getGameTime());
        return true;
    }
}
