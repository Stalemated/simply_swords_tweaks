package com.stalemated.simplytweaks.gui.screen;

import com.stalemated.lib.config.permissions.ClientConfigPermissions;
import com.stalemated.simplytweaks.config.ConfigManager;
import com.stalemated.simplytweaks.config.SSTConfig;
import dev.isxander.yacl3.api.*;
import dev.isxander.yacl3.api.controller.FloatSliderControllerBuilder;
import dev.isxander.yacl3.api.controller.IntegerSliderControllerBuilder;
import dev.isxander.yacl3.api.controller.TickBoxControllerBuilder;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.function.Function;

public class SSTConfigScreen {

    public static Screen create(Screen parent) {
        boolean canEdit = ClientConfigPermissions.OP_OR_SP.get();

        return YetAnotherConfigLib.createBuilder()
                .title(Component.translatable("sst.config_screen.title"))
                .category(createBattleStandardsCategory(canEdit))
                .category(createBugFixesCategory(canEdit))
                .category(createCompatibilityCategory(canEdit))
                .build()
                .generateScreen(parent);
    }

    private static ConfigCategory createBattleStandardsCategory(boolean canEdit) {
        return ConfigCategory.createBuilder()
                .name(Component.translatable("sst.category.battle_standards"))
                .tooltip(Component.translatable("sst.category.battle_standards.desc"))
                .group(getGeneralGroup(canEdit))
                .group(getGaleforceGroup(canEdit))
                .group(getAbyssalStandardGroup(canEdit))
                .group(getSunfireGroup(canEdit))
                .group(getNullificationGroup(canEdit))
                .build();
    }

    private static OptionGroup getGeneralGroup(boolean canEdit) {
        return OptionGroup.createBuilder()
                .name(Component.translatable("sst.group.banner_general"))
                .option(createBooleanOption(
                        "banner_healing_allowed",
                        canEdit,
                        cfg -> cfg.banner_healing_allowed,
                        true
                ))
                .build();
    }

    private static OptionGroup getGaleforceGroup(boolean canEdit) {
        return OptionGroup.createBuilder()
                .name(Component.translatable("sst.group.galeforce"))
                .option(createIntOption(
                        "galeforce_haste_amplifier",
                        canEdit, 0, 15, 1,
                        cfg -> cfg.galeforce_haste_amplifier,
                        7
                ))
                .option(createFloatOption(
                        "galeforce_haste_radius",
                        canEdit, 0.5f, 32.0f, 0.5f,
                        cfg -> cfg.galeforce_haste_radius,
                        3.0f
                ))
                .option(createIntOption(
                        "galeforce_aoe_radius",
                        canEdit, 1, 32, 1,
                        cfg -> cfg.galeforce_aoe_radius,
                        2
                ))
                .option(createIntOption(
                        "galeforce_pain_amplifier",
                        canEdit, 0, 64, 1,
                        cfg -> cfg.galeforce_pain_amplifier,
                        49
                ))
                .build();
    }

    private static OptionGroup getAbyssalStandardGroup(boolean canEdit) {
        return OptionGroup.createBuilder()
                .name(Component.translatable("sst.group.abyssal_standard"))
                .option(createIntOption(
                        "abyssal_standard_haste_amplifier",
                        canEdit, 0, 15, 1,
                        cfg -> cfg.abyssal_standard_haste_amplifier,
                        7
                ))
                .option(createFloatOption(
                        "abyssal_standard_haste_radius",
                        canEdit, 0.5f, 32.0f, 0.5f,
                        cfg -> cfg.abyssal_standard_haste_radius,
                        3.0f
                ))
                .option(createIntOption(
                        "abyssal_standard_aoe_radius",
                        canEdit, 1, 32, 1,
                        cfg -> cfg.abyssal_standard_aoe_radius,
                        6
                ))
                .option(createIntOption(
                        "abyssal_standard_aoe_haste_amplifier",
                        canEdit, 0, 15, 1,
                        cfg -> cfg.abyssal_standard_aoe_haste_amplifier,
                        2
                ))
                .option(createIntOption(
                        "abyssal_standard_aoe_slowness_amplifier",
                        canEdit, 0, 15, 1,
                        cfg -> cfg.abyssal_standard_aoe_slowness_amplifier,
                        0
                ))
                .build();
    }

    private static OptionGroup getSunfireGroup(boolean canEdit) {
        return OptionGroup.createBuilder()
                .name(Component.translatable("sst.group.sunfire"))
                .option(createIntOption(
                        "sunfire_aoe_radius",
                        canEdit, 1, 32, 1,
                        cfg -> cfg.sunfire_aoe_radius,
                        6
                ))
                .option(createIntOption(
                        "sunfire_strength_amplifier",
                        canEdit, 0, 15, 1,
                        cfg -> cfg.sunfire_strength_amplifier,
                        1
                ))
                .build();
    }

    private static OptionGroup getNullificationGroup(boolean canEdit) {
        return OptionGroup.createBuilder()
                .name(Component.translatable("sst.group.nullification"))
                .option(createIntOption(
                        "nullification_aoe_radius",
                        canEdit, 1, 32, 1,
                        cfg -> cfg.nullification_aoe_radius,
                        6
                ))
                .option(createBooleanOption(
                        "nullification_prevent_battle_fatigue",
                        canEdit,
                        cfg -> cfg.nullification_prevent_battle_fatigue,
                        true
                ))
                .option(createFloatOption(
                        "nullification_cooldown",
                        canEdit, 1.0f, 60.0f, 0.5f,
                        cfg -> cfg.nullification_cooldown,
                        40.0f
                ))
                .build();
    }

    private static ConfigCategory createBugFixesCategory(boolean canEdit) {
        return ConfigCategory.createBuilder()
                .name(Component.translatable("sst.category.bug_fixes"))
                .tooltip(Component.translatable("sst.category.bug_fixes.desc"))
                .option(createBooleanOption(
                        "fix_status_effect_stacking",
                        canEdit,
                        cfg -> cfg.fix_status_effect_stacking,
                        true
                ))
                .option(createBooleanOption(
                        "fix_elemental_vortex_leak",
                        canEdit,
                        cfg -> cfg.fix_elemental_vortex_leak,
                        true
                ))
                .option(createIntOption(
                        "icewhisper_slowness_cap",
                        canEdit, -1, 15, 1,
                        cfg -> cfg.icewhisper_slowness_cap,
                        3
                ))
                .build();
    }

    private static ConfigCategory createCompatibilityCategory(boolean canEdit) {
        return ConfigCategory.createBuilder()
                .name(Component.translatable("sst.category.compatibility"))
                .tooltip(Component.translatable("sst.category.compatibility.desc"))
                .option(createBooleanOption(
                        "rebalance_compat_enabled",
                        canEdit,
                        cfg -> cfg.rebalance_compat_enabled,
                        true
                ))
                .build();
    }
    
    private static Option<Integer> createIntOption(String configKey, boolean canEdit, int min, int max, int step, Function<SSTConfig, Integer> getter, int defaultValue) {
        String langKey = "sst.option." + configKey.replace('.', '_');
        return Option.<Integer>createBuilder()
                .name(Component.translatable(langKey))
                .description(OptionDescription.of(
                        Component.translatable(langKey + ".desc"),
                        canEdit ? Component.empty() : Component.translatable("sst.config_screen.op_required")
                ))
                .binding(
                        defaultValue,
                        () -> getter.apply(ConfigManager.getActiveConfig()),
                        val -> ConfigManager.MANAGER.updateOption(configKey, val)
                )
                .controller(opt -> IntegerSliderControllerBuilder.create(opt).range(min, max).step(step))
                .available(canEdit)
                .build();
    }

    private static Option<Float> createFloatOption(String configKey, boolean canEdit, float min, float max, float step, Function<SSTConfig, Float> getter, float defaultValue) {
        String langKey = "sst.option." + configKey.replace('.', '_');
        return Option.<Float>createBuilder()
                .name(Component.translatable(langKey))
                .description(OptionDescription.of(
                        Component.translatable(langKey + ".desc"),
                        canEdit ? Component.empty() : Component.translatable("sst.config_screen.op_required")
                ))
                .binding(
                        defaultValue,
                        () -> getter.apply(ConfigManager.getActiveConfig()),
                        val -> ConfigManager.MANAGER.updateOption(configKey, val)
                )
                .controller(opt -> FloatSliderControllerBuilder.create(opt).range(min, max).step(step))
                .available(canEdit)
                .build();
    }

    private static Option<Boolean> createBooleanOption(String configKey, boolean canEdit, Function<SSTConfig, Boolean> getter, boolean defaultValue) {
        String langKey = "sst.option." + configKey.replace('.', '_');
        return Option.<Boolean>createBuilder()
                .name(Component.translatable(langKey))
                .description(OptionDescription.of(
                        Component.translatable(langKey + ".desc"),
                        canEdit ? Component.empty() : Component.translatable("sst.config_screen.op_required")
                ))
                .binding(
                        defaultValue,
                        () -> getter.apply(ConfigManager.getActiveConfig()),
                        val -> ConfigManager.MANAGER.updateOption(configKey, val)
                )
                .controller(TickBoxControllerBuilder::create)
                .available(canEdit)
                .build();
    }
}
