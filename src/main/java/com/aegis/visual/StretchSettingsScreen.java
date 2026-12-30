package com.aegis.visual;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class StretchSettingsScreen extends Screen {
    public StretchSettingsScreen() {
        super(Text.literal("Dedylka Display"));
    }

    @Override
    protected void init() {
        int cx = width / 2;
        int top = height / 2 - 70;

        addDrawableChild(ButtonWidget.builder(Text.literal("Формат окна: " +
                DedylkaVisualClient.aspectName()), b -> {
            DedylkaVisualClient.cycleAspectRatio();
            b.setMessage(Text.literal("Формат окна: " + DedylkaVisualClient.aspectName()));
        }).dimensions(cx - 125, top + 32, 250, 22).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Растянутый HUD: " +
                (DedylkaVisualClient.stretchHud ? "ВКЛ" : "ВЫКЛ")), b -> {
            DedylkaVisualClient.toggleStretch();
            b.setMessage(Text.literal("Растянутый HUD: " +
                    (DedylkaVisualClient.stretchHud ? "ВКЛ" : "ВЫКЛ")));
        }).dimensions(cx - 125, top + 60, 250, 22).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Назад"), b ->
                client.setScreen(new DedylkaMenuScreen()))
                .dimensions(cx - 125, top + 92, 250, 22).build());
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        renderBackground(ctx, mouseX, mouseY, delta);
        int cx = width / 2;
        int top = height / 2 - 70;
        ctx.fill(cx - 140, top, cx + 140, top + 130, 0xE6000000);
        ctx.fill(cx - 140, top, cx + 140, top + 2, 0xFFE6E6E6);
        ctx.drawCenteredTextWithShadow(textRenderer, "НАСТРОЙКИ ЭКРАНА", cx, top + 10, 0xFFFFFFFF);
        ctx.drawCenteredTextWithShadow(textRenderer,
                "16:9 • 4:3 • 16:10 • 5:4 • исходный", cx, top + 116, 0xFFE0E0E0);
        super.render(ctx, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() { return false; }
}
