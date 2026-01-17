package com.aicivilization.civilization;

import java.util.*;

/**
 * Global civilization manager - handles semua settlements dan era progression
 */
public class CivilizationManager {
	private final Map<String, Settlement> settlements;
	private final Set<String> globalDiscoveredTechs;
	private CivilizationEra globalEra;
	private int totalPopulation;
	private long createdTime;

	public CivilizationManager() {
		this.settlements = new HashMap<>();
		this.globalDiscoveredTechs = new HashSet<>();
		this.globalEra = CivilizationEra.TRIBAL;
		this.totalPopulation = 0;
		this.createdTime = System.currentTimeMillis();
	}

	/**
	 * Create settlement baru
	 */
	public Settlement createSettlement(String name, double x, double y, double z) {
		Settlement settlement = new Settlement(name, x, y, z);
		settlements.put(name, settlement);
		totalPopulation += settlement.getPopulationCount();
		return settlement;
	}

	/**
	 * Get settlement by name
	 */
	public Optional<Settlement> getSettlement(String name) {
		return Optional.ofNullable(settlements.get(name));
	}

	/**
	 * Remove settlement (destroyed/abandoned)
	 */
	public void removeSettlement(String name) {
		Settlement removed = settlements.remove(name);
		if (removed != null) {
			totalPopulation -= removed.getPopulationCount();
		}
	}

	/**
	 * Discover technology - spread ke semua settlements
	 */
	public void discoverTech(String techName) {
		globalDiscoveredTechs.add(techName);
		for (Settlement settlement : settlements.values()) {
			settlement.discoverTech(techName);
		}
	}

	/**
	 * Check if tech is globally discovered
	 */
	public boolean hasTech(String techName) {
		return globalDiscoveredTechs.contains(techName);
	}

	/**
	 * Attempt era advancement - requires certain conditions
	 */
	public boolean advanceGlobalEra() {
		if (globalEra == CivilizationEra.FUTURE) {
			return false;
		}

		// Check advancement conditions
		if (settlements.isEmpty()) {
			return false; // Need at least one settlement
		}

		// Require tech discoveries based on era
		int requiredTechs = (globalEra.getLevel() + 1) * 3;
		if (globalDiscoveredTechs.size() >= requiredTechs) {
			globalEra = globalEra.getNextEra();
			// Advance all settlements
			for (Settlement settlement : settlements.values()) {
				settlement.advanceEra();
			}
			return true;
		}

		return false;
	}

	/**
	 * Calculate total population across all settlements
	 */
	public void updateTotalPopulation() {
		totalPopulation = settlements.values().stream()
			.mapToInt(Settlement::getPopulationCount)
			.sum();
	}

	/**
	 * Get all settlements
	 */
	public Collection<Settlement> getAllSettlements() {
		return new ArrayList<>(settlements.values());
	}

	public CivilizationEra getGlobalEra() { return globalEra; }
	public int getTotalPopulation() {
		updateTotalPopulation();
		return totalPopulation;
	}
	public int getSettlementCount() { return settlements.size(); }
	public Set<String> getGlobalTechs() { return new HashSet<>(globalDiscoveredTechs); }
	public long getAgeSeconds() {
		return (System.currentTimeMillis() - createdTime) / 1000;
	}

	@Override
	public String toString() {
		return String.format("CivilizationManager{era=%s, settlements=%d, population=%d, techs=%d, age=%ds}",
			globalEra.getDisplayName(),
			settlements.size(),
			getTotalPopulation(),
			globalDiscoveredTechs.size(),
			getAgeSeconds()
		);
	}
}
