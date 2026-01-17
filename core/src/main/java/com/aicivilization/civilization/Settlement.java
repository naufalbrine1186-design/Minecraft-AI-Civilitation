package com.aicivilization.civilization;

import java.util.*;

/**
 * Settlement - representative dari AI civilization
 * Berisi populasi, resources, dan progress teknologi
 */
public class Settlement {
	private String name;
	private int populationCount;
	private double x, y, z; // Minecraft world coordinates
	private CivilizationEra currentEra;
	private Set<String> discoveredTechs;
	private Map<String, Float> resources; // Resource inventory
	private long createdTime;
	private float happiness; // 0-100, affects productivity

	public Settlement(String name, double x, double y, double z) {
		this.name = name;
		this.populationCount = 5; // Starting population
		this.x = x;
		this.y = y;
		this.z = z;
		this.currentEra = CivilizationEra.TRIBAL;
		this.discoveredTechs = new HashSet<>();
		this.resources = new HashMap<>();
		this.createdTime = System.currentTimeMillis();
		this.happiness = 50.0f;
		
		// Initialize basic resources
		resources.put("food", 100.0f);
		resources.put("wood", 50.0f);
		resources.put("stone", 30.0f);
	}

	/**
	 * Advance to next era - unlock new technologies
	 */
	public void advanceEra() {
		if (currentEra != CivilizationEra.FUTURE) {
			currentEra = currentEra.getNextEra();
		}
	}

	/**
	 * Discover new technology
	 */
	public void discoverTech(String techName) {
		discoveredTechs.add(techName);
	}

	/**
	 * Check if tech is already discovered
	 */
	public boolean hasTech(String techName) {
		return discoveredTechs.contains(techName);
	}

	public void addResource(String resourceName, float amount) {
		resources.put(resourceName, resources.getOrDefault(resourceName, 0.0f) + amount);
	}

	public void consumeResource(String resourceName, float amount) {
		float current = resources.getOrDefault(resourceName, 0.0f);
		resources.put(resourceName, Math.max(0, current - amount));
	}

	public float getResource(String resourceName) {
		return resources.getOrDefault(resourceName, 0.0f);
	}

	public void addPopulation(int count) {
		this.populationCount = Math.max(0, populationCount + count);
	}

	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	public int getPopulationCount() { return populationCount; }
	public double getX() { return x; }
	public double getY() { return y; }
	public double getZ() { return z; }
	public CivilizationEra getCurrentEra() { return currentEra; }
	public Set<String> getDiscoveredTechs() { return new HashSet<>(discoveredTechs); }
	public Map<String, Float> getResources() { return new HashMap<>(resources); }
	public float getHappiness() { return happiness; }
	public void setHappiness(float happiness) {
		this.happiness = Math.max(0, Math.min(100, happiness));
	}

	public long getAgeSeconds() {
		return (System.currentTimeMillis() - createdTime) / 1000;
	}

	@Override
	public String toString() {
		return String.format("Settlement{name='%s', pop=%d, era=%s, loc=(%.0f,%.0f,%.0f), happiness=%.1f}",
			name, populationCount, currentEra.getDisplayName(), x, y, z, happiness);
	}
}
