package ru.nursultan.hud.modules;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class MinimapModule {

    private static final int SIZE = 100;
    private static final int MARGIN = 8;
    private static final int RANGE = 32;
    private static final int BG_COLOR = 0xC0101018;
    private static final int BORDER_COLOR = 0xFFB8860B;
    private static final int PLAYER_COLOR = 0xFF00FFAA;
    private static final int BLIP_COLOR = 0xFFFF4444;
    private static final int TEXT_COLOR = 0xFFFFD700;

    private static final MinimapModule INSTANCE = new MinimapModule();

    public static MinimapModule get() {
        return INSTANCE;
    }

    public static void init() {
        HudRenderCallback.EVENT.register((context, tickCounter) ->
                INSTANCE.render(context, MinecraftClient.getInstance()));
    }

    public void render(DrawContext context, MinecraftClient client) {
        if (client.player == null || client.world == null) {
            return;
        }

        int screenW = client.getWindow().getScaledWidth();
        int x0 = screenW - SIZE - MARGIN;
        int y0 = MARGIN;

        context.fill(x0, y0, x0 + SIZE, y0 + SIZE, BG_COLOR);

        context.fill(x0, y0, x0 + SIZE, y0 + 1, BORDER_COLOR);
        context.fill(x0, y0 + SIZE - 1, x0 + SIZE, y0 + SIZE, BORDER_COLOR);
        context.fill(x0, y0, x0 + 1, y0 + SIZE, BORDER_COLOR);
        context.fill(x0 + SIZE - 1, y0, x0 + SIZE, y0 + SIZE, BORDER_COLOR);

        double px = client.player.getX();
        double pz = client.player.getZ();
        float yaw = client.player.getYaw();
        int py = (int) Math.floor(client.player.getY());

        double scale = SIZE / (RANGE * 2.0);

        // Точки окружения: загруженные чанки вокруг игрока (сетка 16 блоков)
        int cx = (int) Math.floor(px / 16.0);
        int cz = (int) Math.floor(pz / 16.0);

        for (int dx = -2; dx <= 2; dx++) {
            for (int dz = -2; dz <= 2; dz++) {
                int chX = cx + dx;
                int chZ = cz + dz;

                if (!client.world.isChunkLoaded(chX, chZ)) {
                    continue;
                }

                int mapX = x0 + SIZE / 2 + (int) Math.round((chX * 16.0 + 8.0 - px) * scale);
                int mapY = y0 + SIZE / 2 + (int) Math.round((chZ * 16.0 + 8.0 - pz) * scale);

                if (mapX < x0 + 2 || mapX > x0 + SIZE - 3 || mapY < y0 + 2 || mapY > y0 + SIZE - 3) {
                    continue;
                }

                context.fill(mapX - 1, mapY - 1, mapX + 1, mapY + 1, BLIP_COLOR);
            }
        }

        // Игрок в центре — указатель по направлению взгляда
        int cxp = x0 + SIZE / 2;
        int cyp = y0 + SIZE / 2;

        double rad = Math.toRadians(yaw);
        double nx = -Math.sin(rad);
        double nz = Math.cos(rad);

        int tipX = cxp + (int) Math.round(nx * 5.0);
        int tipY = cyp + (int) Math.round(nz * 5.0);
        int leftX = cxp + (int) Math.round(Math.cos(rad) * 3.0);
        int leftY = cyp + (int) Math.round(Math.sin(rad) * 3.0);
        int rightX = cxp - (int) Math.round(Math.cos(rad) * 3.0);
        int rightY = cyp - (int) Math.round(Math.sin(rad) * 3.0);

        context.fill(tipX - 1, tipY - 1, tipX + 1, tipY + 1, PLAYER_COLOR);
        context.fill(leftX, leftY, leftX + 1, leftY + 1, PLAYER_COLOR);
        context.fill(rightX, rightY, rightX + 1, rightY + 1, PLAYER_COLOR);

        String coords = String.format("XYZ: %d / %d / %d",
                (int) Math.floor(px), py, (int) Math.floor(pz));
        context.drawText(client.textRenderer, coords, x0, y0 + SIZE + 3, TEXT_COLOR, true);
    }
}
