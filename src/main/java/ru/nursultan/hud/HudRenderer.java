package ru.nursultan.hud;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.client.gui.DrawableHelper;
import net.minecraft.client.util.math.MatrixStack;

/** Реестр HUD-модулей. Один проход рендера на кадр. */
public final class HudRenderer {
    private static final List<HudModule> MODULES = new ArrayList<>();

    private HudRenderer() {}

    public static void register(HudModule m) {
        MODULES.add(m);
    }

    public static int count() {
        return MODULES.size();
    }

    /** Вызывается из InGameHudMixin вместо ванильных полос статуса. */
    public static void renderAll(MatrixStack matrices, float delta) {
        for (HudModule m : MODULES) {
            m.tick(delta);
            m.render(matrices, delta);
        }
    }

    /** Панель: тёмная заливка + тонкая 1px рамка. Стиль — острые углы. */
    public static void panel(MatrixStack ms, int x1, int y1, int x2, int y2, int fill, int border) {
        DrawableHelper.fill(ms, x1, y1, x2, y2, fill);
        DrawableHelper.fill(ms, x1, y1, x2, y1 + 1, border);
        DrawableHelper.fill(ms, x1, y2 - 1, x2, y2, border);
        DrawableHelper.fill(ms, x1, y1, x1 + 1, y2, border);
        DrawableHelper.fill(ms, x2 - 1, y1, x2, y2, border);
    }
}
