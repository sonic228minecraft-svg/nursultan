package ru.nursultan;

import net.fabricmc.api.ClientModInitializer;
import ru.nursultan.hud.HudRenderer;
import ru.nursultan.hud.modules.ExpModule;
import ru.nursultan.hud.modules.FoodBarModule;
import ru.nursultan.hud.modules.HealthBarModule;
import ru.nursultan.hud.modules.HotbarModule;
import ru.nursultan.hud.modules.MinimapModule;

public class NursultanClient implements ClientModInitializer {
    public static final String VERSION = "0.1.3";

    @Override
    public void onInitializeClient() {
        HudRenderer.register(new HotbarModule());
        HudRenderer.register(new ExpModule());
        HudRenderer.register(new HealthBarModule());
        HudRenderer.register(new FoodBarModule());
        HudRenderer.register(new MinimapModule());
        System.out.println("[nursultan] HUD modules registered: " + HudRenderer.count());
    }
}
