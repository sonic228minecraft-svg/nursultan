package ru.nursultan.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;

public abstract class HudModule {
    protected final MinecraftClient mc = MinecraftClient.getInstance();

    /** Вызывается каждый кадр перед рендером. */
    public void tick(float delta) {}

    /** Отрисовка модуля. */
    public abstract void render(MatrixStack matrices, float delta);
}
