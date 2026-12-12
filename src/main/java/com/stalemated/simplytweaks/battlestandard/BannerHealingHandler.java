package com.stalemated.simplytweaks.battlestandard;

import com.stalemated.simplytweaks.config.SSTConfig;
import com.stalemated.simplytweaks.config.SimplySwordsTweaksConfigRegistry;
import net.minecraft.world.entity.LivingEntity;
import net.sweenus.simplyswords.entity.BattleStandardDarkEntity;
import net.sweenus.simplyswords.entity.BattleStandardEntity;

public final class BannerHealingHandler {

    private BannerHealingHandler() {}

    public static boolean shouldPreventHealing(LivingEntity entity) {
        if (entity == null) return false;

        SSTConfig config = SimplySwordsTweaksConfigRegistry.CONFIG.get();
        if (config != null && config.banner_healing_allowed) {
            return false;
        }

        return entity instanceof BattleStandardEntity || entity instanceof BattleStandardDarkEntity;
    }
}
