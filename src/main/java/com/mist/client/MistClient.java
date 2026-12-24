package com.mist.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public final class MistClient implements ClientModInitializer {
    public static final String MOD_ID = "mistclient";
    private static KeyBinding openMenuKey;

    @Override
    public void onInitializeClient() {
        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.mistclient.open_menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                KeyBinding.Category.MISC
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new MistClickGui());
                }
            }
        });

        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> {
            if (clientReady()) {
                var client = net.minecraft.client.MinecraftClient.getInstance();
                String fps = "FPS " + client.getCurrentFps();
                String ping = "PING " + MistStats.getPing(client);
                drawContext.drawText(client.textRenderer, "MIST CLIENT", 8, 8, 0xFFFFFFFF, true);
                drawContext.drawText(client.textRenderer, fps, 8, 21, 0xFFBDBDBD, true);
                drawContext.drawText(client.textRenderer, ping, 8, 34, 0xFFBDBDBD, true);
            }
        });
    }

    private static boolean clientReady() {
        return net.minecraft.client.MinecraftClient.getInstance().player != null;
    }
}
