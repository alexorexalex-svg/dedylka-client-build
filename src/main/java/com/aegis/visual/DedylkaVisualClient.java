package com.aegis.visual;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;

public final class DedylkaVisualClient implements ClientModInitializer {
    public static boolean stretchHud = false;
    public static boolean autoShift = false;
    public static boolean blackHitboxes = false;
    public static boolean springSwing = false;
    public static boolean diagonalItem = false;
    public static int aspectPreset = 0; // 0 = original, 1 = 16:9, 2 = 4:3, 3 = 16:10, 4 = 5:4
    private static KeyBinding openMenuKey;

    @Override
    public void onInitializeClient() {
        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.dedylka.menu", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_G,
                "category.dedylka"));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.wasPressed()) {
                if (client.player != null) client.setScreen(new DedylkaMenuScreen());
            }

            if (client.player != null && client.options != null) {
                // Convenience option: hold sneak while the attack key is held.
                if (autoShift) {
                    boolean attackHeld = client.options.attackKey.isPressed();
                    client.options.sneakKey.setPressed(attackHeld);
                }
            }
        });

        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> AegisHud.render(drawContext));
    }

    public static String aspectName() {
        return switch (aspectPreset) {
            case 1 -> "16:9";
            case 2 -> "4:3";
            case 3 -> "16:10";
            case 4 -> "5:4";
            default -> "Исходный";
        };
    }

    public static void cycleAspectRatio() {
        aspectPreset = (aspectPreset + 1) % 5;
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.getWindow() != null && !client.getWindow().isFullscreen()) {
            int height = client.getWindow().getHeight();
            int width = switch (aspectPreset) {
                case 1 -> height * 16 / 9;
                case 2 -> height * 4 / 3;
                case 3 -> height * 16 / 10;
                case 4 -> height * 5 / 4;
                default -> Math.round(height * (client.getWindow().getWidth() / (float) Math.max(1, height)));
            };
            if (aspectPreset == 0) {
                width = Math.round(height * 16.0f / 9.0f);
            }
            client.getWindow().setWindowedSize(width, height);
        } else if (client.player != null) {
            client.player.sendMessage(Text.literal("Dedylka: формат окна выбран — " + aspectName()
                    + ". Для применения выйдите из полноэкранного режима."), true);
        }
        if (client.player != null && !client.getWindow().isFullscreen()) {
            client.player.sendMessage(Text.literal("Dedylka: формат окна " + aspectName()), true);
        }
    }

    public static void toggleStretch() {
        stretchHud = !stretchHud;
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null) {
            client.player.sendMessage(Text.literal("Dedylka: растянутый HUD " +
                    (stretchHud ? "включён" : "выключен")), true);
        }
    }
}
