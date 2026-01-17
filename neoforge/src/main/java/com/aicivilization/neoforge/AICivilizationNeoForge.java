package com.aicivilization.neoforge;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.loading.FMLLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * NeoForge mod entry point for AI Civilization
 */
@Mod("aicivilization")
public class AICivilizationNeoForge {
	public static final String MOD_ID = "aicivilization";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public AICivilizationNeoForge(IEventBus modEventBus, ModContainer modContainer) {
		LOGGER.info("Initializing AI Civilization Mod (NeoForge)!");

		// Register mod event listeners
		modEventBus.addListener(this::commonSetup);

		if (FMLLoader.getDist().isClient()) {
			modEventBus.addListener(this::clientSetup);
		}
	}

	private void commonSetup(FMLCommonSetupEvent event) {
		LOGGER.info("Common setup for AI Civilization Mod (NeoForge)");
		// Register content handlers
	}

	private void clientSetup(FMLClientSetupEvent event) {
		LOGGER.info("Client setup for AI Civilization Mod (NeoForge)");
		// Register client-side handlers
	}
}
