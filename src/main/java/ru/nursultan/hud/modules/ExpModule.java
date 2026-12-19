package ru.nursultan.hud.modules;

import net.minecraft.client.gui.DrawableHelper;
import net.minecraft.client.util.math.MatrixStack;
import ru.nursultan.hud.HudModule;
import ru.nursultan.hud.HudRenderer;
import ru.nursultan.ui.theme.Palette;

/** Опыт: тонкая золотая полоса над хотбаром + цифровое значение LV. */
public class ExpModule extends HudModule {

    @Override
    public void render(MatrixStack matrices, float delta) {
        if (mc.player == null || mc.options.hudHidden) return;
        if (mc.player.experienceLevel <= 0 && mc.player.experienceProgress <= 0.0F) return;

        int sw = mc.getWindow().getScaledWidth();
        int sh = mc.getWindow().getScaledHeight();
        int w = 9 * 22 + 8;
        int x0 = sw / 2 - w / 2;
        int y0 = sh - 32;

        HudRenderer.panel(matrices, x0, y0, x0 + w, y0 + 4, 0x552A2A2A, 0x00000000);
        float p = Math.min(1.0F, mc.player.experienceProgress);
        if (p > 0.0F) {
            DrawableHelper.fill(matrices, x0 + 1, y0 + 1,
                    x0 + 1 + (int) ((w - 2) * p), y0 + 3, Palette.GOLD);
        }

        String lv = "LV." + mc.player.experienceLevel;
        mc.textRenderer.drawWithShadow(matrices, lv, x0 + w + 6, sh - 34, Palette.GOLD);
    }
}
