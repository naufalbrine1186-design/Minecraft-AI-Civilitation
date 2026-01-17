package com.aicivilization.villager.ai;

/**
 * Possible behavioral states untuk villager
 */
public enum VillagerState {
	IDLE("Idle", "Tidak melakukan apa-apa, menunggu keputusan"),
	EATING("Eating", "Memenuhi kebutuhan hunger"),
	DRINKING("Drinking", "Memenuhi kebutuhan thirst"),
	WORKING("Working", "Bekerja pada task produksi"),
	RESTING("Resting", "Mencari keamanan dan memulihkan diri"),
	SOCIALIZING("Socializing", "Berinteraksi dengan villager lain"),
	PRAYING("Praying", "Beribadah ke dewa"),
	RESEARCHING("Researching", "Melakukan riset teknologi"),
	FLEEING("Fleeing", "Kabur dari bahaya");

	private final String displayName;
	private final String description;

	VillagerState(String displayName, String description) {
		this.displayName = displayName;
		this.description = description;
	}

	public String getDisplayName() {
		return displayName;
	}

	public String getDescription() {
		return description;
	}
}
