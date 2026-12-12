package com.stalemated.simplytweaks.config;

import com.stalemated.lib.config.InMemoryConfigManager;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SSTConfigTest {
    private final InMemoryConfigManager<SSTConfig> config = new InMemoryConfigManager<>(new SSTConfig(), SSTConfig::new, null);

    @Test
    void anIcewhisperSlownessCapOfMinusOneIsKeptToDisableTheFix() {
        config.modify(sst -> sst.icewhisper_slowness_cap = -1);

        assertEquals(-1, config.get().icewhisper_slowness_cap);
    }

    @Test
    void aHasteRadiusOfHalfABlockIsKept() {
        config.modify(sst -> {
            sst.galeforce_haste_radius = 0.5f;
            sst.abyssal_standard_haste_radius = 0.5f;
        });

        assertEquals(0.5f, config.get().galeforce_haste_radius);
        assertEquals(0.5f, config.get().abyssal_standard_haste_radius);
    }
}
