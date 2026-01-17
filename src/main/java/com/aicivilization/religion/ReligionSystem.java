package com.aicivilization.religion;

import java.util.*;

/**
 * Religion system - manages deity beliefs, temples, rituals
 */
public class ReligionSystem {
	private final Deity deity;
	private final Map<String, MiracleAbility> availableMiracles;
	private final List<ReligiousSchism> schisms;
	private float totalFaith; // Faith resource dari player

	public ReligionSystem(Deity deity) {
		this.deity = deity;
		this.availableMiracles = new HashMap<>();
		this.schisms = new ArrayList<>();
		this.totalFaith = 0.0f;
		initializeDefaultMiracles();
	}

	/**
	 * Initialize default miracles berdasarkan deity domain
	 */
	private void initializeDefaultMiracles() {
		// Base miracles available untuk semua deity
		availableMiracles.put("bless_crops", new MiracleAbility(
			"Bless Crops",
			"Meningkatkan hasil pertanian lokal",
			20.0f,
			60
		));

		availableMiracles.put("heal_villager", new MiracleAbility(
			"Heal Villager",
			"Menyembuhkan satu villager yang sakit",
			15.0f,
			90
		));

		availableMiracles.put("inspire_creativity", new MiracleAbility(
			"Inspire Creativity",
			"Mendorong villager untuk berinovasi",
			25.0f,
			120
		));

		// Domain-specific miracles
		switch (deity.getDomain()) {
			case NATURE:
				availableMiracles.put("summon_rain", new MiracleAbility(
					"Summon Rain", "Membawa hujan untuk pertanian", 30.0f, 180
				));
				break;
			case WAR:
				availableMiracles.put("grant_strength", new MiracleAbility(
					"Grant Strength", "Memberikan kekuatan militer sementara", 35.0f, 240
				));
				break;
			case KNOWLEDGE:
				availableMiracles.put("grant_insight", new MiracleAbility(
					"Grant Insight", "Mempercepat penelitian teknologi", 30.0f, 120
				));
				break;
			case HEALING:
				availableMiracles.put("plague_cure", new MiracleAbility(
					"Cure Plague", "Menyembuhkan penyakit di area", 40.0f, 300
				));
				break;
			default:
				break;
		}
	}

	/**
	 * Cast miracle - consume faith and apply effect
	 */
	public boolean castMiracle(String miracleId) {
		if (!availableMiracles.containsKey(miracleId)) {
			return false;
		}

		MiracleAbility miracle = availableMiracles.get(miracleId);
		if (totalFaith < miracle.getFaithCost()) {
			return false; // Not enough faith
		}

		totalFaith -= miracle.getFaithCost();
		// Apply miracle effect (implementation depends on specific miracle)
		return true;
	}

	/**
	 * Add faith dari pemujaan dan ritual villager
	 */
	public void addFaith(float amount) {
		totalFaith += amount * (deity.getReligiousFervor() / 100.0f);
	}

	/**
	 * Create religious schism (dapat terjadi jika player negligent)
	 */
	public void createSchism(String schismName) {
		ReligiousSchism schism = new ReligiousSchism(schismName, deity.getDomain());
		schisms.add(schism);
		deity.addFollower(-10); // Kehilangan followers due to schism
	}

	/**
	 * Resolve schism - return followers ke main religion
		 */
	public void resolveSchism(int schismIndex) {
		if (schismIndex >= 0 && schismIndex < schisms.size()) {
			ReligiousSchism schism = schisms.remove(schismIndex);
			deity.addFollower(schism.getFollowerCount() * 0.5f); // 50% kembali
		}
	}

	public Deity getDeity() {
		return deity;
	}

	public float getTotalFaith() {
		return totalFaith;
	}

	public void setTotalFaith(float faith) {
		this.totalFaith = Math.max(0, faith);
	}

	public Map<String, MiracleAbility> getAvailableMiracles() {
		return new HashMap<>(availableMiracles);
	}

	public List<ReligiousSchism> getSchisms() {
		return new ArrayList<>(schisms);
	}

	public int getSchismCount() {
		return schisms.size();
	}

	@Override
	public String toString() {
		return String.format("ReligionSystem{\n  %s\n  Faith: %.1f\n  Schisms: %d\n  Available Miracles: %d\n}",
			deity.toString(),
			totalFaith,
			schisms.size(),
			availableMiracles.size()
		);
	}

	/**
	 * Inner class - Miracle ability dengan cooldown
	 */
	public static class MiracleAbility {
		private final String name;
		private final String description;
		private final float faithCost;
		private final long cooldownSeconds;
		private long lastCastTime;

		public MiracleAbility(String name, String description, float faithCost, long cooldownSeconds) {
			this.name = name;
			this.description = description;
			this.faithCost = faithCost;
			this.cooldownSeconds = cooldownSeconds;
			this.lastCastTime = 0;
		}

		public boolean canCast() {
			long elapsed = (System.currentTimeMillis() - lastCastTime) / 1000;
			return elapsed >= cooldownSeconds;
		}

		public void recordCast() {
			this.lastCastTime = System.currentTimeMillis();
		}

		public String getName() { return name; }
		public String getDescription() { return description; }
		public float getFaithCost() { return faithCost; }
		public long getCooldownSeconds() { return cooldownSeconds; }
		public long getRemainingCooldown() {
			long elapsed = (System.currentTimeMillis() - lastCastTime) / 1000;
			return Math.max(0, cooldownSeconds - elapsed);
		}
	}

	/**
	 * Inner class - Religious schism (heretical breakaway group)
	 */
	public static class ReligiousSchism {
		private final String name;
		private final DeityDomain originalDomain;
		private float followerCount;
		private long createdTime;

		public ReligiousSchism(String name, DeityDomain originalDomain) {
			this.name = name;
			this.originalDomain = originalDomain;
			this.followerCount = 10 + (float) (Math.random() * 20);
			this.createdTime = System.currentTimeMillis();
		}

		public String getName() { return name; }
		public float getFollowerCount() { return followerCount; }
		public DeityDomain getOriginalDomain() { return originalDomain; }
		public long getAgeSeconds() {
			return (System.currentTimeMillis() - createdTime) / 1000;
		}
	}
}
