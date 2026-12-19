package ru.nursultan.hud.modules;

import net.minecraft.client.gui.DrawableHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;
import ru.nursultan.hud.HudModule;
import ru.nursultan.hud.HudRenderer;
import ru.nursultan.ui.anim.Animator;
import ru.nursultan.ui.theme.Palette;

/** BIO-CORE: сегментированная полоса здоровья в стиле био-скафандра. */
public class HealthBarModule extends HudModule {
    private static final int SEGS = 20, W = 4, GAP = 2, H = 9;
    private float smooth = 1.0F;

    @Override
    public void render(MatrixStack matrices, float delta) {
        if (mc.player == null || mc.options.hudHidden) return;

        float target = mc.player.getHealth() / MathHelper.clamp(mc.player.getMaxHealth(), 1.0F, 1024.0F);
        smooth = Animator.approach(smooth, target, 0.12F, delta);

        int sh = mc.getWindow().getScaledHeight();
        int x = 10, y = sh - 46;

        HudRenderer.panel(matrices, x - 5, y - 5, x + SEGS * (W + GAP) + 3, y + H + 5,
                Palette.BG_DARK, 0x88FF4500);

        int color = Palette.healthColor(smooth);
        for (int i = 0; i < SEGS; i++) {
            float frac = MathHelper.clamp(smooth * SEGS - i, 0.0F, 1.0F);
            if (frac <= 0.0F) continue;
            // сегмент заполняется снизу вверх
            DrawableHelper.fill(matrices, x + i * (W + GAP), y + (int) ((1 - frac) * H),
                    x + i * (W + GAP) + W, y + H, color);
        }

        String label = String.format("BIO-CORE %d/20", Math.round(mc.player.getHealth()));
        mc.textRenderer.drawWithShadow(matrices, label, x, y - 15, Palette.WHITE);
    }
}
