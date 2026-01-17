package com.aicivilization;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Core mod initialization - pure Java, no framework dependencies
 * This module contains all game logic shared across platforms
 */
public class AICivilizationCore {
	public static final String MOD_ID = "aicivilization";
	public static final String MOD_VERSION = "1.0";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	/**
	 * Initialize core systems (called by platform-specific entry points)
	 */
	public static void initialize() {
		LOGGER.info("Initializing AI Civilization Core Systems!");
		LOGGER.info("Version: " + MOD_VERSION);
		
		// Core systems are stateless - they'll be instantiated by platform modules
		// This just confirms initialization
		LOGGER.info("Core systems ready: Villager AI, Religion, Civilization, Technology Tree");
	}
}
