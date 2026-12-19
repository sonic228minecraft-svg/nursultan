package ru.nursultan.ui.screens;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawableHelper;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.LiteralText;
import ru.nursultan.ui.anim.Animator;
import ru.nursultan.ui.theme.Palette;

/**
 * Неон-кнопка главного меню: заливка оранжевым слева направо при наведении.
 */
public class NeonButton extends ButtonWidget {
    private float fillAnim = 0.0F;

    public NeonButton(int x, int y, int w, int h, String label, PressAction action) {
        super(x, y, w, h, new LiteralText(label), action);
    }

    @Override
    public void renderButton(MatrixStack matrices, int mouseX, int mouseY, float delta) {
        boolean hovered = mouseX >= this.x && mouseY >= this.y
                && mouseX < this.x + this.width && mouseY < this.y + this.height;

        fillAnim = Animator.approach(fillAnim, hovered ? 1.0F : 0.0F, 0.25F, delta);

        int border = hovered ? 0xFFFF4500 : 0x55FFFFFF;
        frame(matrices, border);

        int fillW = (int) ((this.width - 4) * fillAnim);
        if (fillW > 0) {
            DrawableHelper.fill(matrices, this.x + 2, this.y + 2,
                    this.x + 2 + fillW, this.y + this.height - 2, 0x66FF4500);
        }

        int color = hovered ? Palette.ACCENT : Palette.WHITE;
        MinecraftClient.getInstance().textRenderer.drawWithShadow(matrices, this.getMessage().asString(),
                this.x + 8, this.y + (this.height - 8) / 2.0F, color);
    }

    private void frame(MatrixStack m, int border) {
        DrawableHelper.fill(m, this.x, this.y, this.x + this.width, this.y + 1, border);
        DrawableHelper.fill(m, this.x, this.y + this.height - 1, this.x + this.width, this.y + this.height, border);
        DrawableHelper.fill(m, this.x, this.y, this.x + 1, this.y + this.height, border);
        DrawableHelper.fill(m, this.x + this.width - 1, this.y, this.x + this.width, this.y + this.height, border);
    }
}
