package com.aicivilization.technology;

import com.aicivilization.civilization.CivilizationEra;
import java.util.*;

/**
 * Dynamic technology tree - manages all available technologies
 */
public class TechnologyTree {
	private final Map<String, Technology> technologies;

	public TechnologyTree() {
		this.technologies = new HashMap<>();
		initializeDefaultTechs();
	}

	/**
	 * Initialize default technology tree dengan eras
	 */
	private void initializeDefaultTechs() {
		// PREHISTORIC Technologies
		addTech(new Technology("fire_mastery", "Fire Mastery", 
			"Master pencahayaan dan pemanasan dengan api", CivilizationEra.PREHISTORIC, 10));
		
		addTech(new Technology("stone_tools", "Stone Tools", 
			"Craft tools dari batu untuk pekerjaan yang lebih baik", CivilizationEra.PREHISTORIC, 8));

		// TRIBAL Technologies
		Technology agriculture = new Technology("agriculture", "Agriculture",
			"Mendomestikasi tanaman untuk pangan yang konsisten", CivilizationEra.TRIBAL, 20);
		agriculture.addPrerequisite("stone_tools");
		agriculture.setResourceCost("wood", 50);
		addTech(agriculture);

		Technology animal_domestication = new Technology("animal_domestication", "Animal Domestication",
			"Mendomestikasi hewan liar untuk sumber daya", CivilizationEra.TRIBAL, 25);
		animal_domestication.setResourceCost("food", 100);
		addTech(animal_domestication);

		// CLASSICAL Technologies
		Technology writing = new Technology("writing", "Writing",
			"Develop sistem menulis untuk mencatat pengetahuan", CivilizationEra.CLASSICAL, 30);
		writing.addPrerequisite("agriculture");
		addTech(writing);

		Technology mathematics = new Technology("mathematics", "Mathematics",
			"Formalkan sistem numerik untuk perhitungan", CivilizationEra.CLASSICAL, 35);
		mathematics.addPrerequisite("writing");
		addTech(mathematics);

		Technology architecture = new Technology("architecture", "Architecture",
			"Bangun struktur yang lebih kompleks dan kokoh", CivilizationEra.CLASSICAL, 40);
		architecture.addPrerequisite("mathematics");
		architecture.setResourceCost("stone", 200);
		addTech(architecture);

		// MEDIEVAL Technologies
		Technology metallurgy = new Technology("metallurgy", "Metallurgy",
			"Smelt dan craft dengan logam untuk tools yang lebih baik", CivilizationEra.MEDIEVAL, 50);
		metallurgy.addPrerequisite("fire_mastery");
		metallurgy.setResourceCost("stone", 150);
		addTech(metallurgy);

		Technology feudalism = new Technology("feudalism", "Feudalism",
			"Develop sistem hirarki sosial untuk organisasi yang lebih baik", CivilizationEra.MEDIEVAL, 45);
		feudalism.addPrerequisite("writing");
		feudalism.addPrerequisite("architecture");
		addTech(feudalism);

		// RENAISSANCE Technologies
		Technology printing_press = new Technology("printing_press", "Printing Press",
			"Invent mesin untuk mencetak dan menyebarkan pengetahuan", CivilizationEra.RENAISSANCE, 60);
		printing_press.addPrerequisite("writing");
		printing_press.addPrerequisite("metallurgy");
		addTech(printing_press);

		Technology scientific_method = new Technology("scientific_method", "Scientific Method",
			"Formalize proses untuk menemukan pengetahuan baru", CivilizationEra.RENAISSANCE, 70);
		scientific_method.addPrerequisite("mathematics");
		scientific_method.addPrerequisite("writing");
		addTech(scientific_method);

		// INDUSTRIAL Technologies
		Technology steam_power = new Technology("steam_power", "Steam Power",
			"Harness tenaga uap untuk mesin otomatis", CivilizationEra.INDUSTRIAL, 80);
		steam_power.addPrerequisite("scientific_method");
		steam_power.addPrerequisite("metallurgy");
		steam_power.setResourceCost("wood", 500);
		addTech(steam_power);

		Technology mechanization = new Technology("mechanization", "Mechanization",
			"Otomatisasi proses manufaktur dengan mesin", CivilizationEra.INDUSTRIAL, 90);
		mechanization.addPrerequisite("steam_power");
		mechanization.setResourceCost("stone", 400);
		addTech(mechanization);

		// MODERN Technologies
		Technology electricity = new Technology("electricity", "Electricity",
			"Generate dan harness tenaga listrik", CivilizationEra.MODERN, 100);
		electricity.addPrerequisite("steam_power");
		electricity.addPrerequisite("scientific_method");
		addTech(electricity);

		Technology industrial_chemistry = new Technology("industrial_chemistry", "Industrial Chemistry",
			"Apply chemistry untuk produksi skala besar", CivilizationEra.MODERN, 110);
		industrial_chemistry.addPrerequisite("scientific_method");
		industrial_chemistry.addPrerequisite("mechanization");
		addTech(industrial_chemistry);

		// FUTURE Technologies
		Technology nuclear_power = new Technology("nuclear_power", "Nuclear Power",
			"Harness energi nuklir untuk power tercanggih", CivilizationEra.FUTURE, 150);
		nuclear_power.addPrerequisite("electricity");
		nuclear_power.addPrerequisite("industrial_chemistry");
		addTech(nuclear_power);

		Technology genetic_engineering = new Technology("genetic_engineering", "Genetic Engineering",
			"Modify organisme di level genetik", CivilizationEra.FUTURE, 160);
		genetic_engineering.addPrerequisite("scientific_method");
		genetic_engineering.addPrerequisite("industrial_chemistry");
		addTech(genetic_engineering);
	}

	public void addTech(Technology tech) {
		technologies.put(tech.getId(), tech);
	}

	public Optional<Technology> getTech(String id) {
		return Optional.ofNullable(technologies.get(id));
	}

	/**
	 * Get teknologi yang tersedia untuk era tertentu
	 */
	public List<Technology> getTechsByEra(CivilizationEra era) {
		return technologies.values().stream()
			.filter(t -> t.getRequiredEra() == era)
			.toList();
	}

	/**
	 * Get semua teknologi yang bisa diakses diberikan set of techs yang sudah discovered
	 */
	public List<Technology> getAccessibleTechs(Set<String> discoveredTechs, CivilizationEra currentEra) {
		return technologies.values().stream()
			.filter(t -> !discoveredTechs.contains(t.getId()))
			.filter(t -> t.getRequiredEra().getLevel() <= currentEra.getLevel())
			.filter(t -> t.getPrerequisites().isEmpty() || 
					 t.getPrerequisites().stream().allMatch(discoveredTechs::contains))
			.toList();
	}

	public int getTotalTechCount() {
		return technologies.size();
	}

	public Collection<Technology> getAllTechs() {
		return new ArrayList<>(technologies.values());
	}
}
