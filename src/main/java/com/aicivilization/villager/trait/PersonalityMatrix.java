package com.aicivilization.villager.trait;

import java.util.HashMap;
import java.util.Map;

/**
 * Personality matrix untuk villager individual
 */
public class PersonalityMatrix {
	private final Map<VillagerTrait, Integer> traits;

	public PersonalityMatrix() {
		this.traits = new HashMap<>();
		// Initialize semua trait dengan nilai default random
		for (VillagerTrait trait : VillagerTrait.values()) {
			this.traits.put(trait, (int) (Math.random() * 101));
		}
	}

	public PersonalityMatrix(Map<VillagerTrait, Integer> initialTraits) {
		this.traits = new HashMap<>();
		for (VillagerTrait trait : VillagerTrait.values()) {
			int value = initialTraits.getOrDefault(trait, 50);
			this.traits.put(trait, trait.clamp(value));
		}
	}

	public int getTrait(VillagerTrait trait) {
		return traits.getOrDefault(trait, 50);
	}

	public void setTrait(VillagerTrait trait, int value) {
		traits.put(trait, trait.clamp(value));
	}

	public void modifyTrait(VillagerTrait trait, int delta) {
		int current = getTrait(trait);
		setTrait(trait, current + delta);
	}

	public Map<VillagerTrait, Integer> getAll() {
		return new HashMap<>(traits);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("PersonalityMatrix{\n");
		for (VillagerTrait trait : VillagerTrait.values()) {
			sb.append(String.format("  %s: %d\n", trait.getDisplayName(), getTrait(trait)));
		}
		sb.append("}");
		return sb.toString();
	}
}
