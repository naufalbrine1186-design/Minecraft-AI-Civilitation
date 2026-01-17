package com.aicivilization.villager.need;

/**
 * Kebutuhan dasar villager AI yang mempengaruhi decision making
 */
public enum VillagerNeed {
	HUNGER(90, 2.0f, "Hunger"),              // Priority: 90, decay per hour: 2.0
	THIRST(85, 3.0f, "Thirst"),              // Priority: 85, decay per hour: 3.0
	SAFETY(80, 0.0f, "Safety"),              // Priority: 80, situational (tidak decay)
	SOCIAL(70, 1.0f, "Social"),              // Priority: 70, decay per hour: 1.0
	WORSHIP(60, 0.5f, "Worship");            // Priority: 60, decay per hour: 0.5

	private final int basePriority;
	private final float decayPerHour;
	private final String displayName;

	VillagerNeed(int basePriority, float decayPerHour, String displayName) {
		this.basePriority = basePriority;
		this.decayPerHour = decayPerHour;
		this.displayName = displayName;
	}

	public int getBasePriority() {
		return basePriority;
	}

	public float getDecayPerHour() {
		return decayPerHour;
	}

	public String getDisplayName() {
		return displayName;
	}
}
