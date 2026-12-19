package ru.nursultan;

import net.fabricmc.api.ClientModInitializer;
import ru.nursultan.hud.modules.ExpModule;
import ru.nursultan.hud.modules.FoodBarModule;
import ru.nursultan.hud.modules.HealthBarModule;
import ru.nursultan.hud.modules.HotbarModule;
import ru.nursultan.hud.modules.MinimapModule;

public class NursultanClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        MinimapModule.init();
        HealthBarModule.init();
        FoodBarModule.init();
        HotbarModule.init();
        ExpModule.init();
    }
}
