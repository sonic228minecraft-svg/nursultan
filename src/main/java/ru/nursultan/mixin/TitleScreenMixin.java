package ru.nursultan.mixin;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawableHelper;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.nursultan.ui.screens.NeonButton;
import ru.nursultan.ui.theme.Palette;

/**
 * Главное меню nursultan: тёмный фон + процедурные частицы,
 * неон-кнопки вместо ванильных.
 */
@Mixin(TitleScreen.class)
public class TitleScreenMixin {
    private static final List<float[]> PARTICLES = new ArrayList<>();
    private static boolean seeded = false;

    @Inject(method = "init(Lnet/minecraft/client/MinecraftClient;II)V", at = @At("TAIL"))
    private void nursultan$buttons(int width, int height, CallbackInfo ci) {
        Screen self = (Screen) (Object) this;
        self.clearChildren();

        int bw = 200, bh = 20;
        int cx = width / 2 - bw / 2;
        int y = height / 2 - 20;

        self.addButton(new NeonButton(cx, y, bw, bh, "SINGLEPLAYER",
                b -> MinecraftClient.getInstance().setScreen(new SelectWorldScreen(self))));
        self.addButton(new NeonButton(cx, y + 26, bw, bh, "MULTIPLAYER",
                b -> MinecraftClient.getInstance().setScreen(new MultiplayerScreen(self))));
        self.addButton(new NeonButton(cx, y + 52, bw, bh, "OPTIONS...",
                b -> MinecraftClient.getInstance().setScreen(
                        new net.minecraft.client.gui.screen.options.OptionsScreen(
                                self, MinecraftClient.getInstance().options))));
        self.addButton(new NeonButton(cx, y + 78, bw, bh, "QUIT GAME",
                b -> MinecraftClient.getInstance().scheduleStop()));
    }

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void nursultan$bg(MatrixStack matrices, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        ci.cancel();

        int sw = MinecraftClient.getInstance().getWindow().getScaledWidth();
        int sh = MinecraftClient.getInstance().getWindow().getScaledHeight();
        DrawableHelper.fill(matrices, 0, 0, sw, sh, 0xF0121212);

        if (!seeded) {
            Random r = new Random(1337L);
            for (int i = 0; i < 70; i++)
                PARTICLES.add(new float[]{ r.nextFloat(), r.nextFloat(), r.nextFloat() * 0.6F + 0.4F });
            seeded = true;
        }

        long t = System.currentTimeMillis();
        int size = Math.max(sw, sh);
        for (int i = 0; i < PARTICLES.size(); i++) {
            float[] p = PARTICLES.get(i);
            float px = (p[0] * size + t * (0.004F + p[1] * 0.01F)) % sw;
            float py = (p[1] * size + t * 0.01F * p[2]) % sh;
            // пульс по времени; биндинг к музыке меню (FFT) — шаг 2
            float pulse = 0.5F + 0.5F * (float) Math.sin((t + i * 173) / 400.0);
            int alpha = (int) (40 + 90 * pulse * p[2]);
            DrawableHelper.fill(matrices, (int) px, (int) py, (int) px + 2, (int) py + 2,
                    (alpha << 24) | 0xFF4500);
        }

        MinecraftClient.getInstance().textRenderer.draw(matrices, "NURSULTAN", sw / 2.0F - 52, sh / 2.0F - 40, Palette.WHITE);
        MinecraftClient.getInstance().textRenderer.draw(matrices, "BETA 1.16.5", sw / 2.0F - 52, sh / 2.0F - 30, Palette.ACCENT);
        MinecraftClient.getInstance().textRenderer.draw(matrices, "[nursultan client 0.1.3]", 4, sh - 12, 0x88FFFFFF);
    }
}
