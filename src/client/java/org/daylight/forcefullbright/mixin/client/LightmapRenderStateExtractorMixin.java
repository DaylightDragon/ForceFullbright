package org.daylight.forcefullbright.mixin.client;

import net.minecraft.client.renderer.LightmapRenderStateExtractor;
import net.minecraft.client.renderer.state.LightmapRenderState;
import org.daylight.forcefullbright.BrightnessState;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LightmapRenderStateExtractor.class)
public class LightmapRenderStateExtractorMixin {
//    @Inject(
//            method = "extract",
//            at = @At(
//                    value = "FIELD",
//                    target = "Lnet/minecraft/client/renderer/state/LightmapRenderState;needsUpdate:Z",
//                    opcode = org.objectweb.asm.Opcodes.PUTFIELD
//            )
//    )
//    private void applyMaxStandardLighting(LightmapRenderState renderState, float partialTicks, CallbackInfo ci) {
//        if (!renderState.needsUpdate) {
//            return;
//        }
//
//        // 1. Стандартные нейтральные цвета (белый 0xFFFFFF -> 1.0f по каждому каналу)
//        renderState.blockLightTint = new Vector3f(1.0F, 1.0F, 1.0F);
//        renderState.skyLightColor = new Vector3f(1.0F, 1.0F, 1.0F);
//        renderState.ambientColor = new Vector3f(1.0F, 1.0F, 1.0F);
//        renderState.nightVisionColor = new Vector3f(1.0F, 1.0F, 1.0F);
//
//        // 2. Максимальные множители света блока и неба
//        // В оригинале blockFactor = blockLightFlicker + 1.4F (обычно ~1.4–1.5)
//        renderState.blockFactor = 1.5F;
//        renderState.skyFactor = 1.0F;
//
//        // 3. Максимальная яркость и отключение затемнений (Darkness / Boss fog)
//        // Обычно gamma в настройках от 0.0 до 1.0; для максимума ставят 1.0F или выше (например 1.5F–15.0F в зависимости от шейдера/лайтмапа)
//        renderState.brightness = 1.0F;
//        renderState.darknessEffectScale = 0.0F;
//        renderState.bossOverlayWorldDarkening = 0.0F;
//
//        // 4. Ночное зрение: 0.0F для обычного состояния без эффекта, либо 1.0F для принудительного полного засвета
//        renderState.nightVisionEffectIntensity = 0.0F;
//    }

    @Inject(
            method = "extract",
            at = @At("TAIL")
    )
    public void extractAaaaaa(LightmapRenderState renderState, float partialTicks, CallbackInfo ci) {
        if(!BrightnessState.isEnabled()) return;

        //        // 1. Стандартные нейтральные цвета (белый 0xFFFFFF -> 1.0f по каждому каналу)
        renderState.blockLightTint = new Vector3f(1.0F, 1.0F, 1.0F);
        renderState.skyLightColor = new Vector3f(1.0F, 1.0F, 1.0F);
        renderState.ambientColor = new Vector3f(1.0F, 1.0F, 1.0F);
        renderState.nightVisionColor = new Vector3f(1.0F, 1.0F, 1.0F);

        // 2. Максимальные множители света блока и неба
        // В оригинале blockFactor = blockLightFlicker + 1.4F (обычно ~1.4–1.5)
        renderState.blockFactor = 1.5F;
        renderState.skyFactor = 1.0F;

        // 3. Максимальная яркость и отключение затемнений (Darkness / Boss fog)
        // Обычно gamma в настройках от 0.0 до 1.0; для максимума ставят 1.0F или выше (например 1.5F–15.0F в зависимости от шейдера/лайтмапа)
        renderState.brightness = 1.0F;
        renderState.darknessEffectScale = 0.0F;
        renderState.bossOverlayWorldDarkening = 0.0F;

        // 4. Ночное зрение: 0.0F для обычного состояния без эффекта, либо 1.0F для принудительного полного засвета
        renderState.nightVisionEffectIntensity = 0.0F;
    }
}
