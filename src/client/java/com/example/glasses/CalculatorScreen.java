package com.example.glasses;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class CalculatorScreen extends Screen {
    private String display = "0";
    private double acc = 0;
    private char op = 0;
    private boolean fresh = true;

    public CalculatorScreen() {
        super(Component.literal("Calculator"));
    }

    @Override
    protected void init() {
        String[][] keys = {
                {"7", "8", "9", "/"},
                {"4", "5", "6", "*"},
                {"1", "2", "3", "-"},
                {"C", "0", "=", "+"}
        };
        int size = 24, gap = 4;
        int left = this.width / 2 - (4 * size + 3 * gap) / 2;
        int top = this.height / 2 - 40;

        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                String k = keys[r][c];
                addRenderableWidget(Button.builder(Component.literal(k), b -> press(k.charAt(0)))
                        .bounds(left + c * (size + gap), top + r * (size + gap), size, size).build());
            }
        }
        addRenderableWidget(Button.builder(Component.literal("Back"),
                b -> this.minecraft.setScreen(new LauncherScreen()))
                .bounds(left, top + 4 * (size + gap), 4 * size + 3 * gap, 20).build());
    }

    private void press(char k) {
        if (k >= '0' && k <= '9') {
            display = fresh || display.equals("0") ? String.valueOf(k) : display + k;
            fresh = false;
        } else if (k == 'C') {
            display = "0"; acc = 0; op = 0; fresh = true;
        } else {
            apply();
            op = (k == '=') ? 0 : k;
            fresh = true;
        }
    }

    private void apply() {
        double cur = Double.parseDouble(display);
        if (op == 0) acc = cur;
        else switch (op) {
            case '+' -> acc += cur;
            case '-' -> acc -= cur;
            case '*' -> acc *= cur;
            case '/' -> acc = cur == 0 ? 0 : acc / cur;
        }
        display = (acc == Math.floor(acc) && Math.abs(acc) < 1e12)
                ? String.valueOf((long) acc) : String.valueOf(acc);
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        super.render(g, mouseX, mouseY, delta);
        int cx = this.width / 2;
        int top = this.height / 2 - 40;
        g.fill(cx - 55, top - 28, cx + 55, top - 6, 0xCC000000);
        g.drawString(this.font, display, cx + 50 - this.font.width(display), top - 21, 0xFF55FF55);
    }
}
