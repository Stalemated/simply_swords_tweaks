package com.stalemated.simplytweaks.config;

import com.stalemated.lib.compat.yacl.builder.YaclScreenBuilder;
import com.stalemated.lib.config.ConfigManager;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class SimplySwordsTweaksConfigScreen {
    private static final String TRANSLATION_PREFIX = "sst";

    private SimplySwordsTweaksConfigScreen() {
    }

    public static Screen create(Screen parent) {
        return builder(parent, SimplySwordsTweaksConfigRegistry.CONFIG).generateScreen();
    }

    static YaclScreenBuilder builder(Screen parent, ConfigManager<SSTConfig> config) {
        return YaclScreenBuilder.create(parent, Component.translatable("sst.config_screen.title"), TRANSLATION_PREFIX)
                .category(config, "battle_standards", category -> category
                        .group("banner_general", group -> group.include("banner_healing_allowed"))
                        .group("galeforce", group -> group.include(
                                "galeforce_haste_amplifier",
                                "galeforce_haste_radius",
                                "galeforce_aoe_radius",
                                "galeforce_pain_amplifier"))
                        .group("abyssal_standard", group -> group.include(
                                "abyssal_standard_haste_amplifier",
                                "abyssal_standard_haste_radius",
                                "abyssal_standard_aoe_radius",
                                "abyssal_standard_aoe_haste_amplifier",
                                "abyssal_standard_aoe_slowness_amplifier"))
                        .group("sunfire", group -> group.include(
                                "sunfire_aoe_radius",
                                "sunfire_strength_amplifier"))
                        .group("nullification", group -> group.include(
                                "nullification_aoe_radius",
                                "nullification_prevent_battle_fatigue",
                                "nullification_cooldown")))
                .category(config, "bug_fixes", category -> category
                        .group("bug_fixes", group -> group.name(Component.empty()).include(
                                "fix_status_effect_stacking",
                                "fix_elemental_vortex_leak",
                                "icewhisper_slowness_cap")))
                .category(config, "compatibility", category -> category
                        .group("compatibility", group -> group.name(Component.empty()).include("rebalance_compat_enabled")));
    }
}
