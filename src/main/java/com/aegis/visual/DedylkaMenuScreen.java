package com.aegis.visual;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class DedylkaMenuScreen extends Screen {
    public DedylkaMenuScreen() {
        super(Text.literal("Dedylka Client"));
    }

    @Override
    protected void init() {
        int cx = width / 2;
        int top = height / 2 - 92;
        int panelW = 270;
        int left = cx - panelW / 2;

        addDrawableChild(ButtonWidget.builder(Text.literal("Растянутый HUD: " +
                (DedylkaVisualClient.stretchHud ? "ВКЛ" : "ВЫКЛ")), b -> {
            DedylkaVisualClient.toggleStretch();
            b.setMessage(Text.literal("Растянутый HUD: " +
                    (DedylkaVisualClient.stretchHud ? "ВКЛ" : "ВЫКЛ")));
        }).dimensions(left + 15, top + 44, panelW - 30, 22).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Auto-Shift при атаке: " +
                (DedylkaVisualClient.autoShift ? "ВКЛ" : "ВЫКЛ")), b -> {
            DedylkaVisualClient.autoShift = !DedylkaVisualClient.autoShift;
            b.setMessage(Text.literal("Auto-Shift при атаке: " +
                    (DedylkaVisualClient.autoShift ? "ВКЛ" : "ВЫКЛ")));
        }).dimensions(left + 15, top + 72, panelW - 30, 22).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Настройки растяжения"),
                b -> client.setScreen(new StretchSettingsScreen()))
                .dimensions(left + 15, top + 100, panelW - 30, 22).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Настройки экрана: " +
                DedylkaVisualClient.aspectName()), b -> client.setScreen(new StretchSettingsScreen()))
                .dimensions(left + 15, top + 132, panelW - 30, 22).build());


        addDrawableChild(ButtonWidget.builder(Text.literal("Чёрные хитбоксы: " +
                (DedylkaVisualClient.blackHitboxes ? "ВКЛ" : "ВЫКЛ")), b -> {
            DedylkaVisualClient.blackHitboxes = !DedylkaVisualClient.blackHitboxes;
            b.setMessage(Text.literal("Чёрные хитбоксы: " +
                    (DedylkaVisualClient.blackHitboxes ? "ВКЛ" : "ВЫКЛ")));
        }).dimensions(left + 15, top + 160, panelW - 30, 22).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Анимация удара: " +
                (DedylkaVisualClient.springSwing ? "ПЛАВНАЯ ПРУЖИНА" : "ОБЫЧНАЯ")), b -> {
            DedylkaVisualClient.springSwing = !DedylkaVisualClient.springSwing;
            b.setMessage(Text.literal("Анимация удара: " +
                    (DedylkaVisualClient.springSwing ? "ПЛАВНАЯ ПРУЖИНА" : "ОБЫЧНАЯ")));
        }).dimensions(left + 15, top + 188, panelW - 30, 22).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Предмет наискосок: " +
                (DedylkaVisualClient.diagonalItem ? "ВКЛ" : "ВЫКЛ")), b -> {
            DedylkaVisualClient.diagonalItem = !DedylkaVisualClient.diagonalItem;
            b.setMessage(Text.literal("Предмет наискосок: " +
                    (DedylkaVisualClient.diagonalItem ? "ВКЛ" : "ВЫКЛ")));
        }).dimensions(left + 15, top + 216, panelW - 30, 22).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Закрыть"), b -> close())
                .dimensions(left + 15, top + 244, panelW - 30, 22).build());
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        renderBackground(ctx, mouseX, mouseY, delta);
        int cx = width / 2;
        int top = height / 2 - 92;
        ctx.fill(cx - 145, top, cx + 145, top + 276, 0xE6000000);
        ctx.fill(cx - 145, top, cx + 145, top + 2, 0xFFE6E6E6);
        ctx.drawCenteredTextWithShadow(textRenderer, "◆ DEDYLKA CLIENT ◆", cx, top + 13, 0xFFFFFFFF);
        ctx.drawCenteredTextWithShadow(textRenderer, "Чёрно-белая тема • Minecraft 1.21.4", cx, top + 29, 0xFFEDEDED);
        super.render(ctx, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() { return false; }
}
