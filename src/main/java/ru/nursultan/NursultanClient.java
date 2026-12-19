package ru.nursultan;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import ru.nursultan.hud.HudRenderer;

public class NursultanClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HudRenderCallback.EVENT.register((context, tickCounter) -> HudRenderer.render(context));
        Nursultan.LOGGER.info("Nursultan Client: HUD registered");
    }
}
