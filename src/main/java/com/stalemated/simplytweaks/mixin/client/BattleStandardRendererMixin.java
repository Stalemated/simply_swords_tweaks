package com.stalemated.simplytweaks.mixin.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.stalemated.simplytweaks.client.ModernFieldHandler;
import com.stalemated.simplytweaks.battlestandard.BattleStandardHandler;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.sweenus.simplyswords.client.renderer.BattleStandardRenderer;
import net.sweenus.simplyswords.entity.BattleStandardEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import static com.stalemated.simplytweaks.client.ModernFieldHandler.EXTRA_CULLING_RADIUS;

@Mixin(BattleStandardRenderer.class)
public abstract class BattleStandardRendererMixin {

    @ModifyConstant(
            method = "shouldRender(Lnet/sweenus/simplyswords/entity/BattleStandardEntity;Lnet/minecraft/client/renderer/culling/Frustum;DDD)Z",
            constant = @Constant(doubleValue = 6.25)
    )
    private double simply_swords_tweaks$modifySunfireCullingRadius(double originalValue) {
        return BattleStandardHandler.getSunfireAoeRadius() + EXTRA_CULLING_RADIUS;
    }

    @Inject(
            method = "shouldRender(Lnet/sweenus/simplyswords/entity/BattleStandardEntity;Lnet/minecraft/client/renderer/culling/Frustum;DDD)Z",
            at = @At("RETURN"),
            cancellable = true
    )
    private void simply_swords_tweaks$shouldRenderField(BattleStandardEntity entity, Frustum frustum, double x, double y, double z, CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValueZ() && ModernFieldHandler.shouldRenderField(entity, frustum)) {
            cir.setReturnValue(true);
        }
    }

    @Inject(
            method = "render(Lnet/sweenus/simplyswords/entity/BattleStandardEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V",
            at = @At("TAIL")
    )
    private void simply_swords_tweaks$renderField(BattleStandardEntity entity, float yaw, float tickDelta, PoseStack matrices, MultiBufferSource vertexConsumers, int light, CallbackInfo ci) {
        ModernFieldHandler.renderBattleStandard(entity, matrices, vertexConsumers);
    }
}

