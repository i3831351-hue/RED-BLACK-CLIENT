
package com.redblack.client;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.LiteralText;

public class ClickGuiScreen extends Screen {

    private String category = "Visual";

    public ClickGuiScreen() {
        super(new LiteralText("RED BLACK CLIENT"));
    }

    @Override
    public void render(MatrixStack matrices, int mouseX,
                       int mouseY, float delta) {

        renderBackground(matrices);

        int x = width / 2 - 130;
        int y = height / 2 - 100;

        fill(matrices, x, y, x + 260, y + 210, 0xFF101010);
        fill(matrices, x, y, x + 260, y + 32, 0xFFB00000);
        fill(matrices, x, y + 32, x + 75, y + 210, 0xFF191919);

        drawCenteredText(matrices, textRenderer,
            new LiteralText("RED BLACK CLIENT"),
            width / 2, y + 11, 0xFFFFFFFF);

        drawTextWithShadow(matrices, textRenderer,
            new LiteralText("VISUAL"), x + 12, y + 55,
            category.equals("Visual") ? 0xFFFF3333 : 0xFFFFFFFF);

        drawTextWithShadow(matrices, textRenderer,
            new LiteralText("HUD"), x + 12, y + 85,
            category.equals("HUD") ? 0xFFFF3333 : 0xFFFFFFFF);

        drawTextWithShadow(matrices, textRenderer,
            new LiteralText("CLIENT"), x + 12, y + 115,
            category.equals("Client") ? 0xFFFF3333 : 0xFFFFFFFF);

        drawTextWithShadow(matrices, textRenderer,
            new LiteralText(category.toUpperCase()),
            x + 95, y + 48, 0xFFFF3333);

        if (category.equals("HUD")) {
            drawToggle(matrices, x + 95, y + 75,
                "HUD", RedBlackClient.hudEnabled);

            drawToggle(matrices, x + 95, y + 105,
                "FPS", RedBlackClient.fpsEnabled);

            drawToggle(matrices, x + 95, y + 135,
                "Coordinates", RedBlackClient.coordsEnabled);
        }

        if (category.equals("Visual")) {
            drawTextWithShadow(matrices, textRenderer,
                new LiteralText("Visual settings coming soon"),
                x + 95, y + 85, 0xFFFFFFFF);
        }

        if (category.equals("Client")) {
            drawTextWithShadow(matrices, textRenderer,
                new LiteralText("RED BLACK CLIENT v1.0"),
                x + 95, y + 85, 0xFFFFFFFF);
        }

        super.render(matrices, mouseX, mouseY, delta);
    }

    private void drawToggle(MatrixStack matrices, int x, int y,
                            String name, boolean enabled) {

        drawTextWithShadow(matrices, textRenderer,
            new LiteralText(name), x, y, 0xFFFFFFFF);

        fill(matrices, x + 105, y - 3,
            x + 155, y + 13,
            enabled ? 0xFFB00000 : 0xFF333333);

        drawCenteredText(matrices, textRenderer,
            new LiteralText(enabled ? "ON" : "OFF"),
            x + 130, y, 0xFFFFFFFF);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY,
                                int button) {

        int x = width / 2 - 130;
        int y = height / 2 - 100;

        if (mouseX >= x && mouseX <= x + 75) {
            if (mouseY >= y + 45 && mouseY <= y + 75) {
                category = "Visual";
                return true;
            }

            if (mouseY >= y + 75 && mouseY <= y + 105) {
                category = "HUD";
                return true;
            }

            if (mouseY >= y + 105 && mouseY <= y + 135) {
                category = "Client";
                return true;
            }
        }

        if (category.equals("HUD") &&
            mouseX >= x + 195 && mouseX <= x + 250) {

            if (mouseY >= y + 70 && mouseY <= y + 98) {
                RedBlackClient.hudEnabled =
                    !RedBlackClient.hudEnabled;
                return true;
            }

            if (mouseY >= y + 100 && mouseY <= y + 128) {
                RedBlackClient.fpsEnabled =
                    !RedBlackClient.fpsEnabled;
                return true;
            }

            if (mouseY >= y + 130 && mouseY <= y + 158) {
                RedBlackClient.coordsEnabled =
                    !RedBlackClient.coordsEnabled;
                return true;
            }
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
