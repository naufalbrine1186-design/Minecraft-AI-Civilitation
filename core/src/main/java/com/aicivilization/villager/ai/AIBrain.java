package com.aicivilization.villager.ai;

import com.aicivilization.villager.memory.MemoryController;
import com.aicivilization.villager.need.NeedSystem;
import com.aicivilization.villager.need.VillagerNeed;
import com.aicivilization.villager.trait.PersonalityMatrix;
import com.aicivilization.villager.trait.VillagerTrait;

/**
 * AI Brain dengan state machine dan decision tree
 * Mengontrol behavior villager berdasarkan traits, needs, dan memory
 */
public class AIBrain {
	private final PersonalityMatrix personality;
	private final NeedSystem needs;
	private final MemoryController memory;
	private VillagerState currentState;
	private long lastDecisionTime;
	private static final long DECISION_INTERVAL = 3000; // 3 detik

	public AIBrain(PersonalityMatrix personality) {
		this.personality = personality;
		this.needs = new NeedSystem();
		this.memory = new MemoryController();
		this.currentState = VillagerState.IDLE;
		this.lastDecisionTime = System.currentTimeMillis();
	}

	/**
	 * Main decision loop - dipanggil setiap tick untuk update state
	 */
	public void updateBehavior() {
		long currentTime = System.currentTimeMillis();
		if (currentTime - lastDecisionTime < DECISION_INTERVAL) {
			return;
		}

		lastDecisionTime = currentTime;
		VillagerState newState = makeDecision();
		transitionState(newState);
	}

	/**
	 * Decision tree - determine next action berdasarkan needs dan traits
	 */
	private VillagerState makeDecision() {
		// Update needs setiap decision cycle
		VillagerNeed mostUrgent = needs.getMostUrgentNeed();

		// Check untuk immediate threats
		if (isInDanger()) {
			return VillagerState.FLEEING;
		}

		// Handle most urgent need
		if (mostUrgent == VillagerNeed.HUNGER) {
			float hungerLevel = needs.getNeedLevel(VillagerNeed.HUNGER);
			if (hungerLevel > 70) {
				return VillagerState.EATING;
			}
		} else if (mostUrgent == VillagerNeed.THIRST) {
			float thirstLevel = needs.getNeedLevel(VillagerNeed.THIRST);
			if (thirstLevel > 75) {
				return VillagerState.DRINKING;
			}
		} else if (mostUrgent == VillagerNeed.SAFETY) {
			return VillagerState.RESTING;
		} else if (mostUrgent == VillagerNeed.SOCIAL) {
			// SOCIAL need - traits influence decision
			if (personality.getTrait(VillagerTrait.SOCIAL) > 60) {
				return VillagerState.SOCIALIZING;
			}
		} else if (mostUrgent == VillagerNeed.WORSHIP) {
			// WORSHIP need - traits influence decision
			if (personality.getTrait(VillagerTrait.RELIGIOUS) > 50) {
				return VillagerState.PRAYING;
			}
		}

		// Default behavior ketika tidak ada urgent need
		if (personality.getTrait(VillagerTrait.INNOVATIVE) > 70) {
			return VillagerState.RESEARCHING;
		} else if (personality.getTrait(VillagerTrait.AMBITIOUS) > 70) {
			return VillagerState.WORKING;
		} else {
			return VillagerState.IDLE;
		}
	}

	/**
	 * Check apakah villager dalam bahaya
	 */
	private boolean isInDanger() {
		return memory.recallShortTerm("danger_nearby").isPresent();
	}

	/**
	 * Transition ke state baru dengan side effects
	 */
	private void transitionState(VillagerState newState) {
		if (newState != currentState) {
			onStateExit(currentState);
			currentState = newState;
			onStateEnter(currentState);
		}
	}

	/**
	 * Handle side effects ketika exit state
	 */
	private void onStateExit(VillagerState state) {
		// Cleanup state-specific logic
	}

	/**
	 * Handle side effects ketika enter state
	 */
	private void onStateEnter(VillagerState state) {
		memory.rememberShortTerm("last_state", currentState.name(), 40);
		// Setup state-specific logic
	}

	public VillagerState getCurrentState() {
		return currentState;
	}

	public PersonalityMatrix getPersonality() {
		return personality;
	}

	public NeedSystem getNeeds() {
		return needs;
	}

	public MemoryController getMemory() {
		return memory;
	}

	@Override
	public String toString() {
		return String.format("AIBrain{\n  State: %s\n  %s\n  %s\n  Memory: %d entries\n}",
			currentState.getDisplayName(),
			personality.toString().replace("\n", "\n  "),
			needs.toString().replace("\n", "\n  "),
			memory.getMemoryCount()
		);
	}
}
