package com.hajaz.fireclient;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawableHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.LiteralText;

public class HudRenderer extends DrawableHelper {

    public static void render(MatrixStack matrices) {
        MinecraftClient mc = MinecraftClient.getInstance();
        int width = mc.getWindow().getScaledWidth();
        int height = mc.getWindow().getScaledHeight();

        String text = "Fireclient v0.1.0";
        int x = 5;
        int y = 5;

        mc.textRenderer.draw(matrices, text, x, y, 0xFFFFFF);
    }
}
