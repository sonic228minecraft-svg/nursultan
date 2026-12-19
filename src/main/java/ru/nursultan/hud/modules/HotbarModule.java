package ru.nursultan.hud.modules;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;

public class HotbarModule {

    private static final int MARGIN = 8;
    private static final int SLOT = 18;
    private static final int BG = 0xC0101018;
    private static final int BORDER = 0xFF3A3A3A;

    public static void init() {
        HudRenderCallback.EVENT.register((context, tickCounter) ->
                render(context, MinecraftClient.getInstance()));
    }

    private static void render(DrawContext context, MinecraftClient client) {
        if (client.player == null) {
            return;
        }

        int scaledH = client.getWindow().getScaledHeight();
        int x = MARGIN;
        int y = scaledH - 84;

        for (int i = 0; i < 9; i++) {
            ItemStack stack = client.player.getInventory().getStack(i);
            int sx = x + i * SLOT;

            context.fill(sx, y, sx + SLOT - 1, y + SLOT - 1, BG);
            context.fill(sx, y, sx + SLOT - 1, y + 1, BORDER);
            context.fill(sx, y + SLOT - 2, sx + SLOT - 1, y + SLOT - 1, BORDER);
            context.fill(sx, y, sx + 1, y + SLOT - 1, BORDER);
            context.fill(sx + SLOT - 2, y, sx + SLOT - 1, y + SLOT - 1, BORDER);

            if (!stack.isEmpty()) {
                context.drawItem(stack, sx + 1, y + 1);
                context.drawItemInSlot(client.textRenderer, stack, sx + 1, y + 1);
            }
        }
    }
}
