package ru.nursultan.hud.modules;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.util.math.MathHelper;

public class MinimapModule {

	private static final int SIZE = 96;
	private static final int MARGIN = 6;
	private static final int BG = 0xC0101018;
	private static final int BORDER = 0xFF3A3A3A;
	private static final int GRID = 0x20203040;
	private static final int PLAYER = 0xFF00FF66;
	private static final int TEXT = 0xFFFFD700;

	public static void init() {
		HudRenderCallback.EVENT.register((context, tickCounter) ->
				render(context, MinecraftClient.getInstance()));
	}

	private static void render(DrawContext context, MinecraftClient client) {
		if (client.player == null || client.world == null) {
			return;
		}

		int scaledW = client.getWindow().getScaledWidth();
		int x = scaledW - SIZE - MARGIN;
		int y = MARGIN;

		context.fill(x, y, x + SIZE, y + SIZE, BG);

		for (int gx = x; gx <= x + SIZE; gx += 16) {
			context.fill(gx, y, gx + 1, y + SIZE, GRID);
		}
		for (int gy = y; gy <= y + SIZE; gy += 16) {
			context.fill(x, gy, x + SIZE, gy + 1, GRID);
		}

		context.fill(x, y, x + SIZE, y + 1, BORDER);
		context.fill(x, y + SIZE - 1, x + SIZE, y + SIZE, BORDER);
		context.fill(x, y, x + 1, y + SIZE, BORDER);
		context.fill(x + SIZE - 1, y, x + SIZE, y + SIZE, BORDER);

		int px = x + SIZE / 2;
		int py = y + SIZE / 2;
		context.fill(px - 2, py - 2, px + 2, py + 2, PLAYER);

		String coords = MathHelper.floor(client.player.getX()) + " "
				+ MathHelper.floor(client.player.getY()) + " "
				+ MathHelper.floor(client.player.getZ());
		context.drawTextWithShadow(client.textRenderer, coords, x + 4, y + SIZE + 3, TEXT);
	}
}
