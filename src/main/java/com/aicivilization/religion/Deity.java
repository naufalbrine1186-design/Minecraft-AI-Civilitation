package com.aicivilization.religion;

import java.util.ArrayList;
import java.util.List;

/**
 * Deity yang diciptakan/dipilih oleh player
 * Player adalah "manifestation" dari deity ini di dunia
 */
public class Deity {
	private String name;
	private DeityDomain domain;
	private String description;
	private List<String> commandments;
	private long createdTime;
	private float followerCount;
	private float religiousFervor; // 0-100, affects villager productivity & faith gain

	public Deity(String name, DeityDomain domain) {
		this.name = name;
		this.domain = domain;
		this.description = "";
		this.commandments = new ArrayList<>();
		this.createdTime = System.currentTimeMillis();
		this.followerCount = 0;
		this.religiousFervor = 50.0f;
	}

	public void addCommandment(String commandment) {
		if (commandments.size() < 10) { // Max 10 commandments
			commandments.add(commandment);
		}
	}

	public void removeCommandment(int index) {
		if (index >= 0 && index < commandments.size()) {
			commandments.remove(index);
		}
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public DeityDomain getDomain() {
		return domain;
	}

	public void setDomain(DeityDomain domain) {
		this.domain = domain;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public List<String> getCommandments() {
		return new ArrayList<>(commandments);
	}

	public float getFollowerCount() {
		return followerCount;
	}

	public void addFollower(float count) {
		this.followerCount = Math.max(0, followerCount + count);
	}

	public void removeFollower(float count) {
		this.followerCount = Math.max(0, followerCount - count);
	}

	public float getReligiousFervor() {
		return religiousFervor;
	}

	public void setReligiousFervor(float fervor) {
		this.religiousFervor = Math.max(0, Math.min(100, fervor));
	}

	public long getAgeSeconds() {
		return (System.currentTimeMillis() - createdTime) / 1000;
	}

	@Override
	public String toString() {
		return String.format("Deity{name='%s', domain=%s, followers=%.0f, fervor=%.1f%%}",
			name, domain.getName(), followerCount, religiousFervor);
	}
}
