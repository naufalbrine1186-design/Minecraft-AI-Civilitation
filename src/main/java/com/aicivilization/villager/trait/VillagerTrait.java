package com.aicivilization.villager.trait;

/**
 * Personality traits untuk villager AI
 * Range: 0-100
 */
public enum VillagerTrait {
	AGGRESSIVE(0, 100, "Aggressive"),           // Tendency untuk bertarung/kompetisi
	INNOVATIVE(0, 100, "Innovative"),           // Kemampuan untuk belajar dan bereksperimen
	RELIGIOUS(0, 100, "Religious"),             // Devoutness terhadap deity
	SOCIAL(0, 100, "Social"),                   // Kemampuan berinteraksi dengan villagers lain
	AMBITIOUS(0, 100, "Ambitious");             // Drive untuk berkembang dan maju

	private final int minValue;
	private final int maxValue;
	private final String displayName;

	VillagerTrait(int minValue, int maxValue, String displayName) {
		this.minValue = minValue;
		this.maxValue = maxValue;
		this.displayName = displayName;
	}

	public int getMinValue() {
		return minValue;
	}

	public int getMaxValue() {
		return maxValue;
	}

	public String getDisplayName() {
		return displayName;
	}

	public int clamp(int value) {
		return Math.max(minValue, Math.min(maxValue, value));
	}
}
