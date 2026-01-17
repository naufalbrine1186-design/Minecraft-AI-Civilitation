package com.aicivilization.civilization;

/**
 * Eras dalam technology progression
 */
public enum CivilizationEra {
	PREHISTORIC("Prehistoric", 0, "Hunian primitif, tools dasar"),
	TRIBAL("Tribal", 1, "Komunitas kecil, pertanian awal"),
	CLASSICAL("Classical", 2, "Struktur sosial kompleks, arsitektur"),
	MEDIEVAL("Medieval", 3, "Feodal, pertanian lanjut, militer"),
	RENAISSANCE("Renaissance", 4, "Seni, pengetahuan, eksplorasi"),
	INDUSTRIAL("Industrial", 5, "Mesin, manufaktur, perluasan besar"),
	MODERN("Modern", 6, "Teknologi canggih, sistem kompleks"),
	FUTURE("Future", 7, "Teknologi eksperimental, futuristik");

	private final String displayName;
	private final int level;
	private final String description;

	CivilizationEra(String displayName, int level, String description) {
		this.displayName = displayName;
		this.level = level;
		this.description = description;
	}

	public String getDisplayName() {
		return displayName;
	}

	public int getLevel() {
		return level;
	}

	public String getDescription() {
		return description;
	}

	public CivilizationEra getNextEra() {
		if (level < FUTURE.level) {
			return values()[level + 1];
		}
		return FUTURE;
	}

	public static CivilizationEra fromLevel(int level) {
		for (CivilizationEra era : values()) {
			if (era.level == level) {
				return era;
			}
		}
		return PREHISTORIC;
	}
}
