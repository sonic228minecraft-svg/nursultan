package ru.nursultan.hud.modules;

import net.minecraft.client.render.RenderSystem;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.Matrix4f;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.MathHelper;
import ru.nursultan.hud.HudModule;
import ru.nursultan.ui.theme.Palette;

/**
 * Шестиугольная мини-карта (радар): сущности вокруг игрока, компас-подпись.
 * Terra-текстура чанков через FBO — шаг 2 (см. README).
 */
public class MinimapModule extends HudModule {
    private static final float R = 44.0F;
    private static final float SCALE = 2.0F; // пикселей на блок

    @Override
    public void render(MatrixStack matrices, float delta) {
        if (mc.player == null || mc.world == null || mc.options.hudHidden) return;

        int sw = mc.getWindow().getScaledWidth();
        float cx = sw - R - 24;
        float cy = R + 24;

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableTexture();

        drawHex(matrices, cx, cy, R, 0xE6121212);
        drawHexBorder(matrices, cx, cy, R, Palette.ACCENT);

        // сущности в радиусе 32 блоков (карта ориентирована north-up)
        for (Entity e : mc.world.getEntities()) {
            if (e == mc.player) continue;
            double dx = e.getX() - mc.player.getX();
            double dz = e.getZ() - mc.player.getZ();
            if (dx * dx + dz * dz > 32.0 * 32.0) continue;

            int color;
            if (e instanceof PlayerEntity)      color = Palette.GOLD;
            else if (e instanceof Monster)      color = 0xFFFF2222;
            else if (e instanceof LivingEntity) color = 0xFF88FF66;
            else                                color = 0xFF888888;

            float ox = (float) dx * SCALE, oy = (float) dz * SCALE;
            float len = MathHelper.sqrt(ox * ox + oy * oy);
            if (len > R - 6) { ox *= (R - 6) / len; oy *= (R - 6) / len; }
            dot(matrices, cx + ox, cy + oy, 2, color);
        }

        // маркер игрока в центре (TODO: направленный треугольник по player.yaw)
        dot(matrices, cx, cy, 2, Palette.WHITE);

        RenderSystem.enableTexture();
        RenderSystem.disableBlend();

        mc.textRenderer.drawWithShadow(matrices, "N", cx - 3, cy - R - 12, Palette.ACCENT);
    }

    private static int comp(int rgba, int shift) { return (rgba >> shift) & 0xFF; }

    private void drawHex(MatrixStack m, float cx, float cy, float r, int color) {
        Tessellator ts = Tessellator.getInstance();
        BufferBuilder bb = ts.getBuffer();
        bb.begin(VertexFormat.DrawMode.TRIANGLE_FAN, VertexFormats.POSITION_COLOR);
        Matrix4f mat = m.peek().getModel();
        bb.vertex(mat, cx, cy, 0).color(comp(color, 16), comp(color, 8), comp(color, 0), comp(color, 24)).next();
        for (int i = 0; i <= 6; i++) {
            double ang = Math.toRadians(60.0 * i - 90.0);
            bb.vertex(mat, cx + (float) (Math.cos(ang) * r), cy + (float) (Math.sin(ang) * r), 0)
              .color(comp(color, 16), comp(color, 8), comp(color, 0), comp(color, 24)).next();
        }
        ts.draw();
    }

    private void drawHexBorder(MatrixStack m, float cx, float cy, float r, int color) {
        for (int i = 0; i < 6; i++) {
            double a1 = Math.toRadians(60.0 * i - 90.0);
            double a2 = Math.toRadians(60.0 * (i + 1) - 90.0);
            float x1 = cx + (float) (Math.cos(a1) * r), y1 = cy + (float) (Math.sin(a1) * r);
            float x2 = cx + (float) (Math.cos(a2) * r), y2 = cy + (float) (Math.sin(a2) * r);
            float dx = x2 - x1, dy = y2 - y1;
            float len = MathHelper.sqrt(dx * dx + dy * dy);
            float nx = -dy / len, ny = dx / len;
            Tessellator ts = Tessellator.getInstance();
            BufferBuilder bb = ts.getBuffer();
            bb.begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_COLOR);
            Matrix4f mat = m.peek().getModel();
            int rr = comp(color, 16), gg = comp(color, 8), bcol = comp(color, 0), aa = comp(color, 24);
            bb.vertex(mat, x1 - nx, y1 - ny, 0).color(rr, gg, bcol, aa).next();
            bb.vertex(mat, x2 - nx, y2 - ny, 0).color(rr, gg, bcol, aa).next();
            bb.vertex(mat, x2 + nx, y2 + ny, 0).color(rr, gg, bcol, aa).next();
            bb.vertex(mat, x1 + nx, y1 + ny, 0).color(rr, gg, bcol, aa).next();
            ts.draw();
        }
    }

    private void dot(MatrixStack m, float x, float y, int size, int color) {
        Tessellator ts = Tessellator.getInstance();
        BufferBuilder bb = ts.getBuffer();
        bb.begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        Matrix4f mat = m.peek().getModel();
        int rr = comp(color, 16), gg = comp(color, 8), bcol = comp(color, 0), aa = comp(color, 24);
        bb.vertex(mat, x - size, y - size, 0).color(rr, gg, bcol, aa).next();
        bb.vertex(mat, x + size, y - size, 0).color(rr, gg, bcol, aa).next();
        bb.vertex(mat, x + size, y + size, 0).color(rr, gg, bcol, aa).next();
        bb.vertex(mat, x - size, y + size, 0).color(rr, gg, bcol, aa).next();
        ts.draw();
    }
}
