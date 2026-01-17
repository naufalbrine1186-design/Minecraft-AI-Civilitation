package com.aicivilization.technology;

import com.aicivilization.civilization.CivilizationEra;
import java.util.*;

/**
 * Technology - individual tech node dalam tech tree
 */
public class Technology {
	private final String id;
	private final String name;
	private final String description;
	private final CivilizationEra requiredEra;
	private final List<String> prerequisiteTechs;
	private final int researchTimeHours;
	private final Map<String, Float> resourceCost;

	public Technology(String id, String name, String description, CivilizationEra requiredEra, int researchTimeHours) {
		this.id = id;
		this.name = name;
		this.description = description;
		this.requiredEra = requiredEra;
		this.prerequisiteTechs = new ArrayList<>();
		this.researchTimeHours = researchTimeHours;
		this.resourceCost = new HashMap<>();
	}

	public void addPrerequisite(String techId) {
		prerequisiteTechs.add(techId);
	}

	public void setResourceCost(String resourceName, float amount) {
		resourceCost.put(resourceName, amount);
	}

	public String getId() { return id; }
	public String getName() { return name; }
	public String getDescription() { return description; }
	public CivilizationEra getRequiredEra() { return requiredEra; }
	public List<String> getPrerequisites() { return new ArrayList<>(prerequisiteTechs); }
	public int getResearchTimeHours() { return researchTimeHours; }
	public Map<String, Float> getResourceCost() { return new HashMap<>(resourceCost); }

	@Override
	public String toString() {
		return String.format("Tech{id='%s', name='%s', era=%s, time=%dh}",
			id, name, requiredEra.getDisplayName(), researchTimeHours);
	}
}
