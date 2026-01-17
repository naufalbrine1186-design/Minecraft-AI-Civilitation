package com.aicivilization.forge;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafxmod.FXModLanguageProvider;
import net.minecraftforge.fml.loading.FMLLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Forge mod entry point for AI Civilization
 */
@Mod("aicivilization")
public class AICivilizationForge {
	public static final String MOD_ID = "aicivilization";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public AICivilizationForge(IEventBus modEventBus) {
		LOGGER.info("Initializing AI Civilization Mod (Forge)!");

		// Register mod event listeners
		modEventBus.addListener(this::commonSetup);

		if (FMLLoader.getDist().isClient()) {
			modEventBus.addListener(this::clientSetup);
		}
	}

	private void commonSetup(FMLCommonSetupEvent event) {
		LOGGER.info("Common setup for AI Civilization Mod");
		// Register content handlers
	}

	private void clientSetup(FMLClientSetupEvent event) {
		LOGGER.info("Client setup for AI Civilization Mod");
		// Register client-side handlers
	}
}
