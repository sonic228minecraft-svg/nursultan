package ru.nursultan.hud.modules;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class ExpModule {

    private static final int MARGIN = 8;
    private static final int WIDTH = 110;
    private static final int BG = 0xC0101018;
    private static final int BORDER = 0xFF3A3A3A;
    private static final int XP = 0xFF00FF66;
    private static final int TEXT = 0xFFFFD700;

    public static void init() {
        HudRenderCallback.EVENT.register((context, tickCounter) ->
                render(context, MinecraftClient.getInstance()));
    }

    private static void render(DrawContext context, MinecraftClient client) {
        if (client.player == null) {
            return;
        }

        int level = client.player.experienceLevel;
        float progress = client.player.experienceProgress;
        progress = Math.max(0.0F, Math.min(1.0F, progress));
        int scaledH = client.getWindow().getScaledHeight();

        int x = MARGIN;
        int y = scaledH - 56;

        context.fill(x, y, x + WIDTH, y + 6, BG);
        int filled = (int) (WIDTH * progress);
        if (filled > 0) {
            context.fill(x + 1, y + 1, x + 1 + filled, y + 5, XP);
        }
        context.fill(x, y, x + WIDTH, y + 1, BORDER);
        context.fill(x, y + 5, x + WIDTH, y + 6, BORDER);
        context.fill(x, y, x + 1, y + 6, BORDER);
        context.fill(x + WIDTH - 1, y, x + WIDTH, y + 6, BORDER);

        context.drawText(client.textRenderer, "LVL " + level, x, y - 11, TEXT, true);
    }
}
