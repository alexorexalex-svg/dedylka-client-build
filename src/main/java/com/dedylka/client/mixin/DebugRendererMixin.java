package com.dedylka.client.mixin;

import com.aegis.visual.DedylkaVisualClient;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.debug.DebugRenderer;
import net.minecraft.util.math.Box;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

/**
 * Changes vanilla debug hitbox line colors to monochrome black while our
 * toggle is enabled. Vanilla hitbox visibility is still controlled by F3+B.
 */
@Mixin(DebugRenderer.class)
public abstract class DebugRendererMixin {
    @ModifyArgs(
        method = "drawBox(Lnet/minecraft/client/render/VertexConsumer;Lnet/minecraft/util/math/Box;FFFF)V",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/VertexConsumer;vertex(FFFFFFFFF)V"),
        require = 0
    )
    private static void dedylka$blackHitboxLines(Args args) {
        if (DedylkaVisualClient.blackHitboxes) {
            // Vertex color parameters are the 4th-7th float args in this vertex call.
            // Keep alpha, replace RGB with black.
            args.set(3, 0.0f);
            args.set(4, 0.0f);
            args.set(5, 0.0f);
        }
    }
}
