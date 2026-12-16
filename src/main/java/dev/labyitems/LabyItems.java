package dev.labyitems;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class LabyItems implements ModInitializer {
    public static final String MOD_ID = "labyitems";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModItems.initialize();
        LOGGER.info("LabyItems loaded. Let the item-making begin!");
    }
}
