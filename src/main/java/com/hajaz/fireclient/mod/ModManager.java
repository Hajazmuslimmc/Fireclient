package com.hajaz.fireclient.mod;

import net.minecraft.client.util.math.MatrixStack;
import java.util.ArrayList;
import java.util.List;

public class ModManager {
    private static final List<Mod> mods = new ArrayList<>();

    public static void register(Mod mod) { mods.add(mod); }

    public static List<Mod> getMods() { return mods; }

    public static void renderAll(MatrixStack matrices, float tickDelta) {
        for (Mod m : mods) if (m.isEnabled()) m.onRender(matrices, tickDelta);
    }
}
