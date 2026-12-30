package com.dedylka.client.mixin;

import com.aegis.visual.DedylkaVisualClient;
import net.minecraft.client.render.item.HeldItemRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/**
 * Applies a smooth spring-like easing curve to the vanilla first-person swing.
 * The curve is bounded to [0,1] and only changes presentation; it does not
 * alter attack timing, reach, hit detection, or server-side combat.
 */
@Mixin(HeldItemRenderer.class)
public abstract class HeldItemRendererMixin {
    @ModifyVariable(
        method = "renderFirstPersonItem",
        at = @At("HEAD"),
        argsOnly = true,
        ordinal = 2,
        require = 0
    )
    private float dedylka$smoothSpringSwing(float swingProgress) {
        if (!DedylkaVisualClient.springSwing) {
            return swingProgress;
        }

        float t = Math.max(0.0f, Math.min(1.0f, swingProgress));
        // Smooth damped overshoot with a subtle spring feel, clamped for stable render values.
        float eased = 1.0f - (float) (Math.exp(-6.0 * t) *
                (Math.cos(8.0 * t) + 0.75 * Math.sin(8.0 * t)));
        return Math.max(0.0f, Math.min(1.0f, eased));
    }
}
