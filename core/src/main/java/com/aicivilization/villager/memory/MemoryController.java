package com.aicivilization.villager.memory;

import java.util.*;

/**
 * Dual-layer memory system: short-term (active) dan long-term (historical)
 */
public class MemoryController {
	private final Map<String, MemoryEntry<?>> shortTermMemory;
	private final Map<String, MemoryEntry<?>> longTermMemory;
	
	// Short-term: 2 jam (7,200,000 ms)
	// Long-term: 24 jam (86,400,000 ms)
	private static final long SHORT_TERM_LIFETIME = 2 * 60 * 60 * 1000;
	private static final long LONG_TERM_LIFETIME = 24 * 60 * 60 * 1000;

	public MemoryController() {
		this.shortTermMemory = new HashMap<>();
		this.longTermMemory = new HashMap<>();
	}

	/**
	 * Store memory jangka pendek (diakses sering, expires cepat)
	 */
	public void rememberShortTerm(String key, Object value) {
		rememberShortTerm(key, value, 50);
	}

	public void rememberShortTerm(String key, Object value, int importance) {
		shortTermMemory.put(key, new MemoryEntry<>(value, SHORT_TERM_LIFETIME, importance));
	}

	/**
	 * Store memory jangka panjang (historical, expires lambat)
	 */
	public void rememberLongTerm(String key, Object value) {
		rememberLongTerm(key, value, 50);
	}

	public void rememberLongTerm(String key, Object value, int importance) {
		longTermMemory.put(key, new MemoryEntry<>(value, LONG_TERM_LIFETIME, importance));
	}

	/**
	 * Recall memory - check short-term first, then long-term
	 */
	public <T> Optional<T> recall(String key) {
		cleanupExpiredMemories();
		
		MemoryEntry<?> entry = shortTermMemory.get(key);
		if (entry != null && !entry.isExpired()) {
			return Optional.of((T) entry.getData());
		}

		entry = longTermMemory.get(key);
		if (entry != null && !entry.isExpired()) {
			return Optional.of((T) entry.getData());
		}

		return Optional.empty();
	}

	/**
	 * Recall hanya dari short-term memory
	 */
	public <T> Optional<T> recallShortTerm(String key) {
		cleanupExpiredMemories();
		
		MemoryEntry<?> entry = shortTermMemory.get(key);
		if (entry != null && !entry.isExpired()) {
			return Optional.of((T) entry.getData());
		}
		return Optional.empty();
	}

	/**
	 * Recall hanya dari long-term memory
	 */
	public <T> Optional<T> recallLongTerm(String key) {
		cleanupExpiredMemories();
		
		MemoryEntry<?> entry = longTermMemory.get(key);
		if (entry != null && !entry.isExpired()) {
			return Optional.of((T) entry.getData());
		}
		return Optional.empty();
	}

	/**
	 * Forget specific memory
	 */
	public void forget(String key) {
		shortTermMemory.remove(key);
		longTermMemory.remove(key);
	}

	/**
	 * Cleanup memory yang sudah expired
	 */
	private void cleanupExpiredMemories() {
		shortTermMemory.entrySet().removeIf(e -> e.getValue().isExpired());
		longTermMemory.entrySet().removeIf(e -> e.getValue().isExpired());
	}

	/**
	 * Get all memories berdasarkan importance
	 */
	public List<String> getTopMemories(int limit) {
		cleanupExpiredMemories();
		
		List<Map.Entry<String, MemoryEntry<?>>> allMemories = new ArrayList<>();
		allMemories.addAll(shortTermMemory.entrySet());
		allMemories.addAll(longTermMemory.entrySet());
		
		allMemories.sort((a, b) -> Integer.compare(
			b.getValue().getImportance(),
			a.getValue().getImportance()
		));
		
		return allMemories.stream()
			.limit(limit)
			.map(Map.Entry::getKey)
			.toList();
	}

	public int getMemoryCount() {
		cleanupExpiredMemories();
		return shortTermMemory.size() + longTermMemory.size();
	}
}
