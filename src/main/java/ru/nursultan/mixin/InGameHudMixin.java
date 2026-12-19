package ru.nursultan.mixin;

import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import ru.nursultan.hud.HudRenderer;

/**
 * Заменяет ванильные полосы статуса и хотбар на модули nursultan.
 * Чат, кроссхейр, боссбары остаются ванильными (шаг 2, см. README).
 *
 * ВАЖНО: целевые методы зависят от yarn-маппингов 1.16.5.
 * Проверить точные сигнатуры: ./gradlew genSources
 */
@Mixin(InGameHud.class)
public class InGameHudMixin {

    @Redirect(method = "render",
              at = @At(value = "INVOKE",
                       target = "Lnet/minecraft/client/gui/hud/InGameHud;renderStatusBars(Lnet/minecraft/client/util/math/MatrixStack;)V"))
    private void nursultan$statusBars(InGameHud self, MatrixStack matrices) {
        // ванильные сердца/еда/броня/воздух пропускаем — вместо них наш HUD
        HudRenderer.renderAll(matrices, 1.0F);
    }

    @Redirect(method = "render",
              at = @At(value = "INVOKE",
                       target = "Lnet/minecraft/client/gui/hud/InGameHud;renderHotbar(FLnet/minecraft/client/util/math/MatrixStack;)V"))
    private void nursultan$hotbar(InGameHud self, float tickDelta, MatrixStack matrices) {
        // ванильный хотбар пропускаем — рисует HotbarModule из renderAll
    }
}
