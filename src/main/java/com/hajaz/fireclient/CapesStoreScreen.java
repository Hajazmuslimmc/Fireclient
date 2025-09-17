package com.hajaz.fireclient;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;

public class CapesStoreScreen extends Screen {

    public CapesStoreScreen() {
        super(Text.literal("Capes Store"));
    }

    @Override
    public void render(MatrixStack matrices, int mouseX, int mouseY, float delta) {
        this.renderBackground(matrices);
    drawCenteredText(matrices, this.textRenderer, Text.literal("Capes Store (placeholder)"), this.width / 2, 20, 0xFFFFFF);
        super.render(matrices, mouseX, mouseY, delta);
    }
}
