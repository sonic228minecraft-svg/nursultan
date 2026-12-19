package ru.nursultan.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public final class HudRenderer {
    private HudRenderer() {
    }

    public static void render(DrawContext ctx) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null) return;

        int w = ctx.getScaledWindowWidth();
        int h = ctx.getScaledWindowHeight();

        int barW = 140;
        int x = w / 2 - 91;
        int y = h - 36;

        float hp = mc.player.getHealth();
        float maxHp = Math.max(1.0F, mc.player.getMaxHealth());
        drawBar(ctx, x, y, barW, hp / maxHp, 0xFFB02E26, "HP " + (int) hp);

        int food = mc.player.getHungerManager().getFoodLevel();
        drawBar(ctx, x, y + 9, barW, food / 20.0F, 0xFFD87F33, "FOOD " + food);

        float progress = mc.player.experienceProgress;
        drawBar(ctx, x, y + 18, barW, progress, 0xFF80FF20, "LVL " + mc.player.experienceLevel);

        drawMinimapPanel(ctx, w, h, mc);
    }

    private static void drawBar(DrawContext ctx, int x, int y, int width, float fraction, int color, String label) {
        fraction = Math.max(0.0F, Math.min(1.0F, fraction));
        ctx.fill(x, y, x + width, y + 7, 0x80000000);
        ctx.fill(x, y, x + (int) (width * fraction), y + 7, color);
        ctx.drawText(ctx.getTextRenderer(), label, x + 3, y, 0xFFFFFFFF, false);
    }

    private static void drawMinimapPanel(DrawContext ctx, int w, int h, MinecraftClient mc) {
        int size = 70;
        int mx = w - size - 6;
        int my = 6;

        ctx.fill(mx, my, mx + size, my + size, 0xA0000000);
        ctx.fill(mx, my, mx + size, my + 1, 0xFF4A4A4A);
        ctx.fill(mx, my + size - 1, mx + size, my + size, 0xFF4A4A4A);
        ctx.fill(mx, my, mx + 1, my + size, 0xFF4A4A4A);
        ctx.fill(mx + size - 1, my, mx + size, my + size, 0xFF4A4A4A);

        String dir = mc.player.getHorizontalFacing().asString();
        ctx.drawText(ctx.getTextRenderer(), "NURSULTAN MAP", mx + 4, my + 4, 0xFF50FA7B, false);
        ctx.drawText(ctx.getTextRenderer(), dir, mx + 4, my + 16, 0xFFF1FA8C, false);

        String coords = String.format("XYZ %.0f %.0f %.0f",
                mc.player.getX(), mc.player.getY(), mc.player.getZ());
        ctx.drawText(ctx.getTextRenderer(), coords, mx + 4, my + size - 12, 0xFFFFFFFF, false);
    }
}
