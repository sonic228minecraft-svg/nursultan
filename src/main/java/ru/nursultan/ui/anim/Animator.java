package ru.nursultan.ui.anim;

/** Простые интерполяции для плавного HUD. FPS-независимы через delta. */
public final class Animator {
    private Animator() {}

    /** Плавное приближение current к target. speed ~ 0.1..0.3 */
    public static float approach(float current, float target, float speed, float delta) {
        float k = Math.min(1.0F, speed * delta * 60.0F);
        return current + (target - current) * k;
    }
}
