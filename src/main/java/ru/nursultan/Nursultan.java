package ru.nursultan;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Nursultan implements ModInitializer {
    public static final String MOD_ID = "nursultan";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Nursultan Client initialized for Minecraft 1.21.4");
    }
}
