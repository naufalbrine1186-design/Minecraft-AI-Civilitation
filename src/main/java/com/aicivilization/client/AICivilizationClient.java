package com.aicivilization.client;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AICivilizationClient implements ClientModInitializer {
	public static final Logger LOGGER = LoggerFactory.getLogger("aicivilization");

	@Override
	public void onInitializeClient() {
		LOGGER.info("Initializing AI Civilization Client!");
	}
}
