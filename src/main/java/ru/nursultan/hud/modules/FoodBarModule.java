package ru.nursultan.hud.modules;

import net.minecraft.client.gui.DrawableHelper;
import net.minecraft.client.util.math.MatrixStack;
import ru.nursultan.hud.HudModule;
import ru.nursultan.hud.HudRenderer;
import ru.nursultan.ui.anim.Animator;
import ru.nursultan.ui.theme.Palette;

/** NUTRITION: сегментированная полоса голода (янтарный цвет). */
public class FoodBarModule extends HudModule {
    private static final int SEGS = 20, W = 4, GAP = 2, H = 6;
    private float smooth = 1.0F;

    @Override
    public void render(MatrixStack matrices, float delta) {
        if (mc.player == null || mc.options.hudHidden) return;

        float target = mc.player.getHungerManager().getFoodLevel() / 20.0F;
        smooth = Animator.approach(smooth, target, 0.15F, delta);

        int sh = mc.getWindow().getScaledHeight();
        int x = 10, y = sh - 30;

        HudRenderer.panel(matrices, x - 5, y - 4, x + SEGS * (W + GAP) + 3, y + H + 4,
                Palette.BG_DARK, 0x55FF4500);

        int color = 0xFFFFB020; // янтарь
        for (int i = 0; i < SEGS; i++) {
            float frac = MathHelper.clamp(smooth * SEGS - i, 0.0F, 1.0F);
            if (frac <= 0.0F) continue;
            DrawableHelper.fill(matrices, x + i * (W + GAP), y + (int) ((1 - frac) * H),
                    x + i * (W + GAP) + W, y + H, color);
        }
    }
}
