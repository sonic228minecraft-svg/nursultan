package ru.nursultan.hud.modules;

import net.minecraft.client.gui.DrawableHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import ru.nursultan.hud.HudModule;
import ru.nursultan.hud.HudRenderer;
import ru.nursultan.ui.theme.Palette;

/** Полупрозрачная тёмная панель хотбара; выбранный слот — оранжевый контур + glow. */
public class HotbarModule extends HudModule {
    private static final int SLOT = 22, PAD = 4;

    @Override
    public void render(MatrixStack matrices, float delta) {
        if (mc.player == null || mc.options.hudHidden) return;

        int sw = mc.getWindow().getScaledWidth();
        int sh = mc.getWindow().getScaledHeight();
        int w = 9 * SLOT + PAD * 2;
        int x0 = sw / 2 - w / 2;
        int y0 = sh - 26;

        HudRenderer.panel(matrices, x0, y0, x0 + w, y0 + SLOT + PAD,
                Palette.BG_DARK, 0x66FFFFFF);

        for (int i = 0; i < 9; i++) {
            int sx = x0 + PAD + i * SLOT + 1;
            int sy = y0 + PAD;

            ItemStack stack = mc.player.inventory.getStack(i);
            boolean selected = (mc.player.inventory.selectedSlot == i);

            if (selected) {
                // glow: три расширяющихся слоя с падающей альфой
                int[] glow = {0x28FF4500, 0x48FF4500, 0x70FF4500};
                for (int g = glow.length; g > 0; g--) {
                    HudRenderer.panel(matrices, sx - g, sy - g, sx + SLOT - 3 + g, sy + SLOT - 3 + g,
                            0x00000000, glow[g - 1]);
                }
                HudRenderer.panel(matrices, sx - 1, sy - 1, sx + SLOT - 2, sy + SLOT - 2,
                        0x00000000, Palette.ACCENT);
            } else {
                HudRenderer.panel(matrices, sx, sy, sx + SLOT - 3, sy + SLOT - 3,
                        0x662A2A2A, 0x33FFFFFF);
            }

            if (!stack.isEmpty()) {
                mc.getItemRenderer().renderGuiItem(stack, sx + 2, sy + 2);
                if (stack.getCount() > 1) {
                    String n = String.valueOf(stack.getCount());
                    mc.textRenderer.drawWithShadow(matrices, n,
                            sx + SLOT - 4 - mc.textRenderer.getWidth(n), sy + SLOT - 6,
                            Palette.WHITE);
                }
            }
        }
    }
}
