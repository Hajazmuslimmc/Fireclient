package com.hajaz.fireclient;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import com.hajaz.fireclient.mod.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;

public class FireClientMod implements ClientModInitializer {

    public static KeyBinding toggleHudKey;
    public static KeyBinding openModsKey;
    public static boolean hudVisible = true;

    @Override
    public void onInitializeClient() {
        toggleHudKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.fireclient.toggle_hud",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_H,
                "category.fireclient"
        ));

        // Register example mods
        ModManager.register(new CoordinatesMod());
        ModManager.register(new KeystrokesMod());

        HudRenderCallback.EVENT.register((matrixStack, tickDelta) -> {
            if (hudVisible) {
                HudRenderer.render(matrixStack);
                ModManager.renderAll(matrixStack, tickDelta);
            }
            while (toggleHudKey.wasPressed()) {
                hudVisible = !hudVisible;
            }
        });

        // Open mods menu with Ctrl+M
        openModsKey = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.fireclient.open_mods", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_M, "category.fireclient"));

        // Client tick to watch for the mod menu key press
        net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openModsKey.wasPressed()) {
                MinecraftClient.getInstance().setScreen(new com.hajaz.fireclient.mod.ModListScreen());
            }
        });
    }
}
