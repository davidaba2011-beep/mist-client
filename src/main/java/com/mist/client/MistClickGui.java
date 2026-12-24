package com.mist.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public final class MistClickGui extends Screen {
    private static final int PANEL = 0xE8101010;
    private static final int WHITE = 0xFFFFFFFF;
    private static final int MUTED = 0xFFB8B8B8;
    private static final int LINE = 0xFF454545;

    public MistClickGui() {
        super(Text.literal("MIST CLIENT"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);

        int w = 330, h = 226;
        int x = (width - w) / 2;
        int y = (height - h) / 2;

        context.fill(x, y, x + w, y + h, PANEL);
        context.fill(x, y, x + w, y + 1, LINE);
        context.fill(x, y + h - 1, x + w, y + h, LINE);
        context.fill(x, y, x + 1, y + h, LINE);
        context.fill(x + w - 1, y, x + w, y + h, LINE);

        context.drawText(textRenderer, "MIST", x + 16, y + 14, WHITE, true);
        context.drawText(textRenderer, "CLIENT  /  1.0.0", x + 65, y + 15, MUTED, false);
        context.fill(x + 16, y + 35, x + w - 16, y + 36, LINE);

        drawSection(context, x + 16, y + 51, "COMBAT", "CPS counter  •  Hit indicators");
        drawSection(context, x + 16, y + 91, "HUD", "Keystrokes  •  FPS / Ping  •  Armor");
        drawSection(context, x + 16, y + 131, "VISUALS", "Crosshair editor  •  Particles");
        drawSection(context, x + 16, y + 171, "SETTINGS", "Profiles  •  Keybinds  •  Theme");

        context.drawText(textRenderer, "RIGHT SHIFT  /  CLOSE", x + 16, y + h - 18, MUTED, false);
        super.render(context, mouseX, mouseY, delta);
    }

    private void drawSection(DrawContext context, int x, int y, String title, String detail) {
        context.drawText(textRenderer, title, x, y, WHITE, true);
        context.drawText(textRenderer, detail, x, y + 13, MUTED, false);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == 256 || keyCode ==  GLFW_RIGHT_SHIFT) {
            close();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    private static final int GLFW_RIGHT_SHIFT = 344;
}
