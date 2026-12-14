
package com.redblack.client;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.LiteralText;

public class HudRenderer implements HudRenderCallback {

    @Override
    public void onHudRender(MatrixStack matrices, float tickDelta) {

        MinecraftClient mc = MinecraftClient.getInstance();

        if (mc.player == null) return;

        if (!RedBlackClient.hudEnabled) return;

        int x = 8;
        int y = 8;

        mc.textRenderer.drawWithShadow(
            matrices,
            new LiteralText("RED BLACK CLIENT"),
            x, y, 0xFFFF3333
        );

        if (RedBlackClient.fpsEnabled) {
            mc.textRenderer.drawWithShadow(
                matrices,
                new LiteralText("FPS: " +
                    MinecraftClient.getCurrentFps()),
                x, y + 15, 0xFFFFFFFF
            );
        }

        if (RedBlackClient.coordsEnabled) {
            String coords = String.format(
                "XYZ: %.1f / %.1f / %.1f",
                mc.player.getX(),
                mc.player.getY(),
                mc.player.getZ()
            );

            mc.textRenderer.drawWithShadow(
                matrices,
                new LiteralText(coords),
                x, y + 30, 0xFFFF5555
            );
        }
    }
}
