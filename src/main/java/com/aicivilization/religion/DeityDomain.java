package com.aicivilization.religion;

/**
 * Domains untuk deity yang dipilih player
 */
public enum DeityDomain {
	NATURE("Nature", "Kontrol alam, pertanian, cuaca"),
	WAR("War", "Kekuatan, kompetisi, penaklukan"),
	KNOWLEDGE("Knowledge", "Pengetahuan, inovasi, penelitian"),
	HEALING("Healing", "Kesehatan, regenerasi, pemberkatan"),
	COMMERCE("Commerce", "Perdagangan, kekayaan, kesuksesan"),
	CRAFT("Craft", "Kreativitas, konstruksi, seni"),
	TRICKERY("Trickery", "Keberuntungan, perubahan, kebohongan"),
	JUSTICE("Justice", "Keadilan, hukum, ketertiban"),
	CHAOS("Chaos", "Destruksi, perubahan ekstrem, kekacauan"),
	MYSTERY("Mystery", "Misteri, sembunyikan, pemahaman mendalam");

	private final String name;
	private final String description;

	DeityDomain(String name, String description) {
		this.name = name;
		this.description = description;
	}

	public String getName() {
		return name;
	}

	public String getDescription() {
		return description;
	}
}
