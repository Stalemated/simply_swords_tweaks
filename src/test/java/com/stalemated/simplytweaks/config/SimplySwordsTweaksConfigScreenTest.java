package com.stalemated.simplytweaks.config;

import com.stalemated.lib.compat.yacl.SLibTesting;
import com.stalemated.lib.config.InMemoryConfigManager;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;

class SimplySwordsTweaksConfigScreenTest {
    @Test
    void theConfigScreenBuilds() throws Exception {
        SLibTesting.assertScreenBuilds(
                SimplySwordsTweaksConfigScreen.builder(null, new InMemoryConfigManager<>(new SSTConfig(), SSTConfig::new, null)),
                Path.of(SimplySwordsTweaksConfigScreenTest.class.getResource("/assets/simply_swords_tweaks/lang/en_us.json").toURI())
        );
    }
}
