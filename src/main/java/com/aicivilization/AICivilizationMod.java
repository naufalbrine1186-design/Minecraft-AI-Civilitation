package com.aicivilization;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AICivilizationMod implements ModInitializer {
	public static final String MOD_ID = "aicivilization";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Initializing AI Civilization Mod!");
		
		// Register content handlers, event listeners, etc.
	}
}
