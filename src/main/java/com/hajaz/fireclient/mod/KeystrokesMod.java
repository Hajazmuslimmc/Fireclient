package com.hajaz.fireclient.mod;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.math.MatrixStack;

public class KeystrokesMod implements Mod {
    private boolean enabled = true;

    @Override
    public String getName() { return "Keystrokes"; }

    @Override
    public boolean isEnabled() { return enabled; }

    @Override
    public void setEnabled(boolean enabled) { this.enabled = enabled; }

    @Override
    public void onRender(MatrixStack matrices, float tickDelta) {
        MinecraftClient mc = MinecraftClient.getInstance();
        boolean w = InputUtil.isKeyPressed(mc.getWindow().getHandle(), 87); // W
        boolean a = InputUtil.isKeyPressed(mc.getWindow().getHandle(), 65); // A
        boolean s = InputUtil.isKeyPressed(mc.getWindow().getHandle(), 83); // S
        boolean d = InputUtil.isKeyPressed(mc.getWindow().getHandle(), 68); // D

        int x = mc.getWindow().getScaledWidth() - 70;
        int y = mc.getWindow().getScaledHeight() - 50;

        mc.textRenderer.draw(matrices, "W:" + (w?"On":"Off"), x, y, 0xFFFFFF);
        mc.textRenderer.draw(matrices, "A:" + (a?"On":"Off"), x, y + 10, 0xFFFFFF);
        mc.textRenderer.draw(matrices, "S:" + (s?"On":"Off"), x, y + 20, 0xFFFFFF);
        mc.textRenderer.draw(matrices, "D:" + (d?"On":"Off"), x, y + 30, 0xFFFFFF);
    }
}
