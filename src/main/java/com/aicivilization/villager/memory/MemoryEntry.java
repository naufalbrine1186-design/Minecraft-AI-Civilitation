package com.aicivilization.villager.memory;

/**
 * Sebuah memory entry dengan timestamp
 */
public class MemoryEntry<T> {
	private final T data;
	private final long createdTime;
	private final long expirationTime;
	private int importance; // 0-100

	public MemoryEntry(T data, long lifetimeMs) {
		this.data = data;
		this.createdTime = System.currentTimeMillis();
		this.expirationTime = createdTime + lifetimeMs;
		this.importance = 50;
	}

	public MemoryEntry(T data, long lifetimeMs, int importance) {
		this.data = data;
		this.createdTime = System.currentTimeMillis();
		this.expirationTime = createdTime + lifetimeMs;
		this.importance = Math.max(0, Math.min(100, importance));
	}

	public boolean isExpired() {
		return System.currentTimeMillis() > expirationTime;
	}

	public T getData() {
		return data;
	}

	public long getCreatedTime() {
		return createdTime;
	}

	public int getImportance() {
		return importance;
	}

	public void setImportance(int importance) {
		this.importance = Math.max(0, Math.min(100, importance));
	}

	public long getAgeMs() {
		return System.currentTimeMillis() - createdTime;
	}
}
