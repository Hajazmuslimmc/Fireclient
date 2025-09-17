package com.hajaz.fireclient.mod;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;

public class ModListScreen extends Screen {
    protected ModListScreen() { super(Text.literal("Fireclient Mods")); }

    @Override
    public void render(MatrixStack matrices, int mouseX, int mouseY, float delta) {
        this.renderBackground(matrices);
        drawCenteredText(matrices, this.textRenderer, Text.literal("Mods"), this.width / 2, 10, 0xFFFFFF);

        int y = 30;
        for (Mod m : ModManager.getMods()) {
            String label = m.getName() + " : " + (m.isEnabled() ? "Enabled" : "Disabled");
            drawCenteredText(matrices, this.textRenderer, Text.literal(label), this.width / 2, y, 0xFFFFFF);
            y += 12;
        }

        super.render(matrices, mouseX, mouseY, delta);
    }
}
