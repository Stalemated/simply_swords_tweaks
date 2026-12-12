package com.stalemated.simplytweaks.config;

import com.stalemated.lib.config.SLibConfig;
import com.stalemated.lib.config.SyncedConfigManager;
import com.stalemated.lib.util.io.PathUtils;
import com.stalemated.simplytweaks.SimplySwordsTweaks;

public final class SimplySwordsTweaksConfigRegistry {
    public static final SyncedConfigManager<SSTConfig> CONFIG = SLibConfig.synced(SimplySwordsTweaks.MOD_ID, SSTConfig.class)
            .configPath(PathUtils.buildPath("simply_tweaks", "config.json5"))
            .logger(SimplySwordsTweaks.LOGGER)
            .build();

    private SimplySwordsTweaksConfigRegistry() {
    }

    public static void register() {
        CONFIG.register();
    }
}
