package ru.nursultan.hud.modules;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class FoodBarModule {

    private static final int MARGIN = 8;
    private static final int WIDTH = 110;
    private static final int BG = 0xC0101018;
    private static final int BORDER = 0xFF3A3A3A;
    private static final int FOOD = 0xFFE0A030;
    private static final int TEXT = 0xFFFFA500;

    public static void init() {
        HudRenderCallback.EVENT.register((context, tickCounter) ->
                render(context, MinecraftClient.getInstance()));
    }

    private static void render(DrawContext context, MinecraftClient client) {
        if (client.player == null) {
            return;
        }

        float food = client.player.getHungerManager().getFoodLevel();
        int scaledH = client.getWindow().getScaledHeight();

        int x = MARGIN;
        int y = scaledH - 28;

        context.fill(x, y, x + WIDTH, y + 9, BG);
        int filled = (int) (WIDTH * food / 20.0F);
        if (filled > 0) {
            context.fill(x + 1, y + 1, x + 1 + filled, y + 8, FOOD);
        }
        context.fill(x, y, x + WIDTH, y + 1, BORDER);
        context.fill(x, y + 8, x + WIDTH, y + 9, BORDER);
        context.fill(x, y, x + 1, y + 9, BORDER);
        context.fill(x + WIDTH - 1, y, x + WIDTH, y + 9, BORDER);

        context.drawText(client.textRenderer, (int) food + "/20", x, y - 11, TEXT, true);
    }
}
