
package com.redblack.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.options.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;

public class RedBlackClient implements ClientModInitializer {

    public static final String NAME = "RED BLACK CLIENT";
    public static final String VERSION = "1.0.0";
    public static boolean hudEnabled = true;
    public static boolean fpsEnabled = true;
    public static boolean coordsEnabled = false;
    
    private static KeyBinding openMenu;

    @Override
    public void onInitializeClient() {

        openMenu = KeyBindingHelper.registerKeyBinding(
            new KeyBinding(
                "key.redblackclient.menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.redblackclient"
            )
        );
        
HudRenderCallback.EVENT.register(new HudRenderer());

        
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenu.wasPressed()) {
                if (client.currentScreen == null) {
                    client.openScreen(new ClickGuiScreen());
                }
            }
        });

        System.out.println("RED BLACK CLIENT LOADED!");
    }
}
