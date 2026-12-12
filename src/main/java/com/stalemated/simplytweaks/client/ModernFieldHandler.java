package com.stalemated.simplytweaks.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.stalemated.simplytweaks.battlestandard.BattleStandardHandler;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.world.entity.Entity;
import net.sweenus.simplyswords.client.renderer.ModernFieldRenderer;
import net.sweenus.simplyswords.entity.BattleStandardEntity;

public final class ModernFieldHandler {

    public static final double EXTRA_CULLING_RADIUS = 0.25;

    private static final ThreadLocal<Float> CURRENT_RADIUS = new ThreadLocal<>();

    // Same color as Styles.NETHERFUSED (0xDB5E71)
    private static final int NULLIFICATION_RED = 219;
    private static final int NULLIFICATION_GREEN = 94;
    private static final int NULLIFICATION_BLUE = 113;

    private ModernFieldHandler() {}

    public static void setCurrentRadius(float radius) {
        CURRENT_RADIUS.set(radius);
    }

    public static void resetCurrentRadius() {
        CURRENT_RADIUS.remove();
    }

    public static float getCurrentRadius(float fallback) {
        Float current = CURRENT_RADIUS.get();
        return current != null ? current : fallback;
    }

    public static void renderBattleStandard(BattleStandardEntity entity, PoseStack matrices, MultiBufferSource vertexConsumers) {
        if (!ModernFieldRenderer.isEnabled()) return;

        if ("nullification".equals(entity.getStandardType())) {
            renderNullification(matrices, vertexConsumers, ((Entity) entity).tickCount);
        }
    }

    public static void renderNullification(PoseStack matrices, MultiBufferSource vertexConsumers, int age) {
        if (!ModernFieldRenderer.isEnabled()) return;

        try {
            setCurrentRadius(BattleStandardHandler.getNullificationAoeRadius());
            ModernFieldRenderer.renderRing(matrices, vertexConsumers, age, NULLIFICATION_RED, NULLIFICATION_GREEN, NULLIFICATION_BLUE);
        } finally {
            resetCurrentRadius();
        }
    }

    public static boolean shouldRenderField(BattleStandardEntity entity, Frustum frustum) {
        if (!ModernFieldRenderer.isEnabled()) return false;

        if ("nullification".equals(entity.getStandardType())) {
            double cullingRadius = BattleStandardHandler.getNullificationAoeRadius() + EXTRA_CULLING_RADIUS;
            return frustum.isVisible(((Entity) entity).getBoundingBox().inflate(cullingRadius, 1.0, cullingRadius));
        }

        return false;
    }
}

