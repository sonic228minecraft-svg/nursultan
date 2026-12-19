package ru.nursultan.ui.theme;

import net.minecraft.util.math.MathHelper;

public final class Palette {
    private Palette() {}

    public static final int ACCENT      = 0xFFFF4500;
    public static final int ACCENT_DEEP = 0xFF8B0000;
    public static final int BG_DARK     = 0xD0121212; // с альфой для панелей
    public static final int BG_PANEL    = 0xFF2A2A2A;
    public static final int GOLD        = 0xFFFFD700;
    public static final int WHITE       = 0xFFFFFFFF;

    /** Цвет здоровья: зелёный -> жёлтый -> красный */
    public static int healthColor(float frac) {
        f = MathHelper.clamp(f, 0.0F, 1.0F);
        int r, g;
        if (f < 0.5F) { r = 255; g = (int) (255 * f * 2); }
        else          { g = 255; r = (int) (255 * (1 - (f - 0.5F) * 2)); }
        return 0xFF000000 | (r << 16) | (g << 8);
    }
}
