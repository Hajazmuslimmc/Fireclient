package com.hajaz.fireclient.mod;

import net.minecraft.client.util.math.MatrixStack;

public interface Mod {
    String getName();
    boolean isEnabled();
    void setEnabled(boolean enabled);
    void onRender(MatrixStack matrices, float tickDelta);
}
