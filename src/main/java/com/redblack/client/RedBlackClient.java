
package com.redblack.client;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.text.LiteralText;

public class RedBlackClient implements ClientModInitializer {

    public static final String NAME = "RED BLACK CLIENT";
    public static final String VERSION = "1.0.0";

    @Override
    public void onInitializeClient() {
        System.out.println("================================");
        System.out.println("   RED BLACK CLIENT LOADED");
        System.out.println("   Version: " + VERSION);
        System.out.println("================================");
    }
}
