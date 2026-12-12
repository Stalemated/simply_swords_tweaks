package com.stalemated.simplytweaks.fixes;

import com.stalemated.simplytweaks.config.SSTConfig;
import com.stalemated.simplytweaks.config.SimplySwordsTweaksConfigRegistry;

public final class IcewhisperSlownessFixer {

    private IcewhisperSlownessFixer() {}

    public static int calculateAmplifier(int nextAmplifier, int fallback) {
        SSTConfig config = SimplySwordsTweaksConfigRegistry.CONFIG.get();
        if (config == null || config.icewhisper_slowness_cap < 0) {
            return Math.max(nextAmplifier, fallback);
        }

        return Math.min(nextAmplifier, config.icewhisper_slowness_cap);
    }
}

