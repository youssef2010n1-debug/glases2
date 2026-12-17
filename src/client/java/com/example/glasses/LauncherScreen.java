package com.example.glasses;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/** The "glasses" home menu. Add one button per app. */
public class LauncherScreen extends Screen {
    public LauncherScreen() {
        super(Component.literal("Glasses"));
    }

    @Override
    protected void init() {
        int cx = this.width / 2;
        int y = this.height / 2 - 40;

        addRenderableWidget(Button.builder(Component.literal("Calculator"),
                b -> this.minecraft.setScreen(new CalculatorScreen()))
                .bounds(cx - 60, y, 120, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Chess (soon)"),
                b -> { /* TODO: ChessScreen */ })
                .bounds(cx - 60, y + 28, 120, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Close"),
                b -> this.onClose())
                .bounds(cx - 60, y + 56, 120, 20).build());
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        super.render(g, mouseX, mouseY, delta);
        g.drawCenteredString(this.font, this.title, this.width / 2, this.height / 2 - 62, 0xFFFFFFFF);
    }
}
