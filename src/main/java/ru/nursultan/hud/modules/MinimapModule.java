package ru.nursultan.hud.modules;

import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderLayer;
import org.joml.Matrix4f;

public class MinimapModule {

    private static final int SIZE = 100;          // размер мини-карты в пикселях
    private static final int MARGIN = 8;          // отступ от угла экрана
    private static final int RANGE = 32;          // радиус обзора в блоках
    private static final int BG_COLOR = 0xC0101018;
    private static final int BORDER_COLOR = 0xFFB8860B;   // золотая рамка
    private static final int PLAYER_COLOR = 0xFF00FFAA;
    private static final int BLIP_COLOR = 0xFFFF4444;
    private static final int TEXT_COLOR = 0xFFFFD700;

    private static final MinimapModule INSTANCE = new MinimapModule();

    public static MinimapModule get() {
        return INSTANCE;
    }

    public static void init() {
        HudRenderCallback.EVENT.register((context, tickDelta) ->
                INSTANCE.render(context, MinecraftClient.getInstance()));
    }

    public void render(DrawContext context, MinecraftClient client) {
        if (client.player == null || client.world == null) {
            return;
        }

        int screenW = context.getScaledWindowWidth();
        int x0 = screenW - SIZE - MARGIN;
        int y0 = MARGIN;

        // Фон карты
        context.fill(x0, y0, x0 + SIZE, y0 + SIZE, BG_COLOR);

        // Рамка
        context.drawBorder(x0, y0, SIZE, SIZE, BORDER_COLOR);

        double px = client.player.getX();
        double pz = client.player.getZ();
        float yaw = client.player.getYaw();
        int py = client.player.getBlockY();

        double scale = (double) SIZE / (RANGE * 2.0);

        // Точки окружения: мобы и игроки рядом, по сетке чанков
        int cx = (int) Math.floor(px / 8.0);
        int cz = (int) Math.floor(pz / 8.0);

        RenderSystem.enableBlend();
        Matrix4f mat = context.getMatrices().peek().getPositionMatrix();

        for (int dx = -4; dx <= 4; dx++) {
            for (int dz = -4; dz <= 4; dz++) {
                int chX = cx + dx;
                int chZ = cz + dz;

                client.world.getChunkManager().isChunkLoaded(chX, chZ);
                if (!client.world.getChunkManager().isChunkLoaded(chX, chZ)) {
                    continue;
                }

                // центр чанка на карте
                int mapX = x0 + SIZE / 2 + (int) Math.round((chX * 8.0 + 4.0 - px) * scale);
                int mapY = y0 + SIZE / 2 + (int) Math.round((chZ * 8.0 + 4.0 - pz) * scale);

                if (mapX < x0 + 2 || mapX > x0 + SIZE - 3 || mapY < y0 + 2 || mapY > y0 + SIZE - 3) {
                    continue;
                }

                context.fill(mapX - 1, mapY - 1, mapX + 1, mapY + 1, BLIP_COLOR);
            }
        }

        // Игрок в центре — треугольник-указатель по направлению взгляда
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

        RenderSystem.disableBlend();

        // Координаты под картой
        String coords = String.format("XYZ: %d / %d / %d",
                (int) Math.floor(px), py, (int) Math.floor(pz));
        context.drawTextWithShadow(client.textRenderer, coords,
                x0, y0 + SIZE + 3, TEXT_COLOR);
    }
}
