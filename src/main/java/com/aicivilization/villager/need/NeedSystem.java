package com.aicivilization.villager.need;

import java.util.HashMap;
import java.util.Map;

/**
 * System tracking kebutuhan villager (0-100 scale)
 * 0 = satisfied, 100 = critical need
 */
public class NeedSystem {
	private final Map<VillagerNeed, Float> needLevels;
	private long lastUpdateTime;

	public NeedSystem() {
		this.needLevels = new HashMap<>();
		// Initialize semua need dengan level moderate (30-50)
		for (VillagerNeed need : VillagerNeed.values()) {
			this.needLevels.put(need, 30.0f + (float) (Math.random() * 20));
		}
		this.lastUpdateTime = System.currentTimeMillis();
	}

	/**
	 * Update need levels berdasarkan waktu yang telah berlalu
	 */
	public void updateNeeds() {
		long currentTime = System.currentTimeMillis();
		long elapsedMs = currentTime - lastUpdateTime;
		float elapsedHours = elapsedMs / (1000f * 60f * 60f);

		for (VillagerNeed need : VillagerNeed.values()) {
			float currentLevel = needLevels.get(need);
			float decayAmount = need.getDecayPerHour() * elapsedHours;
			float newLevel = Math.min(100, currentLevel + decayAmount);
			needLevels.put(need, newLevel);
		}

		lastUpdateTime = currentTime;
	}

	public float getNeedLevel(VillagerNeed need) {
		return needLevels.getOrDefault(need, 50.0f);
	}

	public void satisfyNeed(VillagerNeed need, float amount) {
		float current = getNeedLevel(need);
		needLevels.put(need, Math.max(0, current - amount));
	}

	/**
	 * Dapatkan need dengan prioritas tertinggi yang belum terpenuhi
	 */
	public VillagerNeed getMostUrgentNeed() {
		updateNeeds();
		
		VillagerNeed mostUrgent = null;
		float highestPriority = -1;

		for (VillagerNeed need : VillagerNeed.values()) {
			float needLevel = getNeedLevel(need);
			float effectivePriority = need.getBasePriority() * (needLevel / 100f);
			
			if (effectivePriority > highestPriority) {
				highestPriority = effectivePriority;
				mostUrgent = need;
			}
		}

		return mostUrgent;
	}

	public Map<VillagerNeed, Float> getAll() {
		updateNeeds();
		return new HashMap<>(needLevels);
	}

	@Override
	public String toString() {
		updateNeeds();
		StringBuilder sb = new StringBuilder("NeedSystem{\n");
		for (VillagerNeed need : VillagerNeed.values()) {
			sb.append(String.format("  %s: %.1f%%\n", need.getDisplayName(), getNeedLevel(need)));
		}
		sb.append("}");
		return sb.toString();
	}
}
