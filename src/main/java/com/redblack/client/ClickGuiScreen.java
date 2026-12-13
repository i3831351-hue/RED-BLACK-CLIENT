
package com.redblack.client;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.LiteralText;
import net.minecraft.text.Text;

public class ClickGuiScreen extends Screen {

    private boolean hud = true;
    private boolean coordinates = false;
    private boolean fps = true;

    public ClickGuiScreen() {
        super(new LiteralText("RED BLACK CLIENT"));
    }

    @Override
    public void render(MatrixStack matrices, int mouseX,
                       int mouseY, float delta) {

        renderBackground(matrices);

        int x = width / 2 - 115;
        int y = height / 2 - 100;

        // Main panel
        fill(matrices, x, y, x + 230, y + 200, 0xFF101010);

        // Red header
        fill(matrices, x, y, x + 230, y + 35, 0xFFB00000);

        drawCenteredText(
            matrices,
            textRenderer,
            new LiteralText("RED BLACK CLIENT"),
            width / 2,
            y + 12,
            0xFFFFFFFF
        );

        drawTextWithShadow(
            matrices, textRenderer,
            new LiteralText("VISUAL SETTINGS"),
            x + 15, y + 50, 0xFFFF3333
        );

        drawTextWithShadow(
            matrices, textRenderer,
            new LiteralText("HUD: " + (hud ? "ON" : "OFF")),
            x + 15, y + 80, 0xFFFFFFFF
        );

        drawTextWithShadow(
            matrices, textRenderer,
            new LiteralText("FPS: " + (fps ? "ON" : "OFF")),
            x + 15, y + 105, 0xFFFFFFFF
        );

        drawTextWithShadow(
            matrices, textRenderer,
            new LiteralText("Coordinates: " +
                (coordinates ? "ON" : "OFF")),
            x + 15, y + 130, 0xFFFFFFFF
        );

        drawCenteredText(
            matrices, textRenderer,
            new LiteralText("RED + BLACK"),
            width / 2, y + 175, 0xFFFF3333
        );

        super.render(matrices, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY,
                                int button) {

        int y = height / 2 - 100;
        int x = width / 2 - 115;

        if (mouseX >= x && mouseX <= x + 230) {
            if (mouseY >= y + 70 && mouseY <= y + 95) {
                hud = !hud;
            } else if (mouseY >= y + 95 && mouseY <= y + 120) {
                fps = !fps;
            } else if (mouseY >= y + 120 && mouseY <= y + 145) {
                coordinates = !coordinates;
            }
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
