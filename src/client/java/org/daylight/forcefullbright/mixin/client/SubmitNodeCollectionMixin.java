package org.daylight.forcefullbright.mixin.client;

import net.minecraft.client.renderer.SubmitNodeCollection;
import org.daylight.forcefullbright.BrightnessState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(SubmitNodeCollection.class)
public class SubmitNodeCollectionMixin {
    private static final int FULLBRIGHT = 15728880;

    @ModifyVariable(
            method = "submitNameTag",
            at = @At("HEAD"),
            ordinal = 1,
            argsOnly = true
    )
    private int forceLightOnNameTag(int lightCoords) {
        return BrightnessState.isEnabled() ? FULLBRIGHT : lightCoords;
    }

    @ModifyVariable(
            method = "submitText",
            at = @At("HEAD"),
            ordinal = 0,
            argsOnly = true
    )
    private int forceLightOnText(int lightCoords) {
        return BrightnessState.isEnabled() ? FULLBRIGHT : lightCoords;
    }

    @ModifyVariable(
            method = "submitModel",
            at = @At("HEAD"),
            ordinal = 0,
            argsOnly = true
    )
    private int forceLightOnModel(int lightCoords) {
        return BrightnessState.isEnabled() ? FULLBRIGHT : lightCoords;
    }

    @ModifyVariable(
            method = "submitBlockModel",
            at = @At("HEAD"),
            ordinal = 0,
            argsOnly = true
    )
    private int forceLightOnBlockModel(int lightCoords) {
        return BrightnessState.isEnabled() ? FULLBRIGHT : lightCoords;
    }

    @ModifyVariable(
            method = "submitItem",
            at = @At("HEAD"),
            ordinal = 0,
            argsOnly = true
    )
    private int forceLightOnItem(int lightCoords) {
        return BrightnessState.isEnabled() ? FULLBRIGHT : lightCoords;
    }
}
