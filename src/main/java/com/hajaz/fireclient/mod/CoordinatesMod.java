package com.hajaz.fireclient.mod;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;

public class CoordinatesMod implements Mod {
    private boolean enabled = true;

    @Override
    public String getName() { return "Coordinates"; }

    @Override
    public boolean isEnabled() { return enabled; }

    @Override
    public void setEnabled(boolean enabled) { this.enabled = enabled; }

    @Override
    public void onRender(MatrixStack matrices, float tickDelta) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;
        int x = (int) mc.player.getX();
        int y = (int) mc.player.getY();
        int z = (int) mc.player.getZ();
        mc.textRenderer.draw(matrices, "XYZ: " + x + ", " + y + ", " + z, 5, 25, 0xFFFFFF);
    }
}
