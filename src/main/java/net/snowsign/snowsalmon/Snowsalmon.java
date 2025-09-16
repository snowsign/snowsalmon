package net.snowsign.snowsalmon;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Snowsalmon implements ModInitializer {
    public static Logger LOGGER = LoggerFactory.getLogger("snowsalmon");

    @Override
    public void onInitialize() {
        Snowsalmon.LOGGER.info("Loaded");
    }
}
