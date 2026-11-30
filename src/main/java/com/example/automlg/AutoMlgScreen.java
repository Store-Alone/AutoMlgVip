package com.example.automlg;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.text.Text;

public class AutoMlgScreen extends Screen {
    private final AutoMlg mod;

    public AutoMlgScreen(AutoMlg mod) {
        super(Text.literal("Auto MLG"));
        this.mod = mod;
    }

    @Override
    protected void init() {
        int x = width / 2 - 75;
        int y = height / 2 - 22;

        addDrawableChild(ButtonWidget.builder(label(), button -> {
            mod.enabled = !mod.enabled;
            button.setMessage(label());
        }).dimensions(x, y, 150, 20).build());

        addDrawableChild(new SpeedSlider(x, y + 24));

        addDrawableChild(ButtonWidget.builder(Text.literal("Tutup"), button -> close())
                .dimensions(x, y + 48, 150, 20).build());
    }

    private Text label() {
        return Text.literal("Auto MLG: " + (mod.enabled ? "§aON" : "§cOFF"));
    }

    private class SpeedSlider extends SliderWidget {
        SpeedSlider(int x, int y) {
            super(x, y, 150, 20, Text.empty(), (mod.speed - 1) / 9.0);
            updateMessage();
        }

        @Override
        protected void updateMessage() {
            setMessage(Text.literal("Kecepatan kamera: " + mod.speed));
        }

        @Override
        protected void applyValue() {
            mod.speed = 1 + (int) Math.round(value * 9);
            value = (mod.speed - 1) / 9.0; // pas di angka bulat
        }
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, height / 2 - 42, 0xFFFFFFFF);
    }
}
