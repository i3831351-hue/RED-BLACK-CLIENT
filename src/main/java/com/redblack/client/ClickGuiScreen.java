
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

        // Main window
        fill(matrices, x, y, x + 260, y + 210, 0xFF101010);

        // Header
        fill(matrices, x, y, x + 260, y + 32, 0xFFB00000);

        drawCenteredText(matrices, textRenderer,
            new LiteralText("RED BLACK CLIENT"),
            width / 2, y + 11, 0xFFFFFFFF);

        // Sidebar
        fill(matrices, x, y + 32, x + 75, y + 210, 0xFF191919);

        drawTextWithShadow(matrices, textRenderer,
            new LiteralText("VISUAL"), x + 12, y + 55,
            category.equals("Visual") ? 0xFFFF3333 : 0xFFFFFFFF);

        drawTextWithShadow(matrices, textRenderer,
            new LiteralText("HUD"), x + 12, y + 85,
            category.equals("HUD") ? 0xFFFF3333 : 0xFFFFFFFF);

        drawTextWithShadow(matrices, textRenderer,
            new LiteralText("CLIENT"), x + 12, y + 115,
            category.equals("Client") ? 0xFFFF3333 : 0xFFFFFFFF);

        // Content
        drawTextWithShadow(matrices, textRenderer,
            new LiteralText(category.toUpperCase()),
            x + 95, y + 55, 0xFFFF3333);

        drawTextWithShadow(matrices, textRenderer,
            new LiteralText("RED BLACK SETTINGS"),
            x + 95, y + 85, 0xFFFFFFFF);

        super.render(matrices, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY,
                                int button) {

        int x = width / 2 - 130;
        int y = height / 2 - 100;

        if (mouseX >= x && mouseX <= x + 75) {
            if (mouseY >= y + 45 && mouseY <= y + 75) {
                category = "Visual";
            } else if (mouseY >= y + 75 && mouseY <= y + 105) {
                category = "HUD";
            } else if (mouseY >= y + 105 && mouseY <= y + 135) {
                category = "Client";
            }
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
