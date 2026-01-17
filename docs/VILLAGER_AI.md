# Villager AI System Documentation

## Overview

The Villager AI system is the core of the mod. Each villager has a unique personality matrix, dynamic needs, memory system, and decision-making AI brain.

## Architecture

### 1. Personality Matrix

**File**: [src/main/java/com/aicivilization/villager/trait](src/main/java/com/aicivilization/villager/trait)

Each villager has 5 personality traits on a 0-100 scale:

- **AGGRESSIVE**: Tendency for combat, competition, dominance
- **INNOVATIVE**: Capacity for learning, experimentation, research
- **RELIGIOUS**: Devotion to deity, religious fervor
- **SOCIAL**: Ability to interact, form relationships
- **AMBITIOUS**: Drive to advance, achieve success

```java
Map<VillagerTrait, Integer> traits = new HashMap<>();
traits.put(VillagerTrait.AGGRESSIVE, 75);
PersonalityMatrix personality = new PersonalityMatrix(traits);
int aggressiveness = personality.getTrait(VillagerTrait.AGGRESSIVE);
```

### 2. Need System

**File**: [src/main/java/com/aicivilization/villager/need](src/main/java/com/aicivilization/villager/need)

Villagers have 5 basic needs that decay over time:

| Need | Priority | Decay/Hour | Purpose |
|------|----------|-----------|---------|
| HUNGER | 90 | 2.0 | Food requirement |
| THIRST | 85 | 3.0 | Water requirement |
| SAFETY | 80 | 0 (situational) | Escape from danger |
| SOCIAL | 70 | 1.0 | Interaction needs |
| WORSHIP | 60 | 0.5 | Religious needs |

**Decision Impact**:
```java
NeedSystem needs = new NeedSystem();
VillagerNeed mostUrgent = needs.getMostUrgentNeed(); // Priority calculation
float hungerLevel = needs.getNeedLevel(VillagerNeed.HUNGER);
if (hungerLevel > 70) {
    // Seek food
}
```

### 3. Memory System

**File**: [src/main/java/com/aicivilization/villager/memory](src/main/java/com/aicivilization/villager/memory)

Dual-layer memory system:

- **Short-term**: 2 hour lifetime, recent events
- **Long-term**: 24 hour lifetime, historical learning

Each memory has:
- Data: Any object type
- Importance: 0-100 scale
- Lifetime: Auto-expiration time
- Age: Time since creation

```java
MemoryController memory = new MemoryController();
memory.rememberShortTerm("last_meal", "wheat_bread", 80);
memory.rememberLongTerm("birth_settlement", "Village A", 75);
Optional<String> meal = memory.recall("last_meal");
List<String> topMemories = memory.getTopMemories(5);
```

### 4. AI Brain & Decision Making

**File**: [src/main/java/com/aicivilization/villager/ai](src/main/java/com/aicivilization/villager/ai)

The AI Brain controls villager behavior through a decision tree:

```
1. Check immediate threats → FLEEING
2. Check urgent needs → EATING/DRINKING/RESTING
3. Check social/worship needs → SOCIALIZING/PRAYING
4. Check personality defaults → WORKING/RESEARCHING/IDLE
```

**Behavioral States**:
```java
public enum VillagerState {
    IDLE,           // Default, no activity
    EATING,         // Satisfy hunger
    DRINKING,       // Satisfy thirst
    WORKING,        // Productive labor
    RESTING,        // Seeking safety/recovery
    SOCIALIZING,    // Interact with others
    PRAYING,        // Religious worship
    RESEARCHING,    // Technology research
    FLEEING         // Escape danger
}
```

## Trait-Behavior Interactions

### AGGRESSIVE
- Prefers WORKING and combat-related tasks
- Higher combat effectiveness
- More likely to engage in conflict
- FLEEING less likely

### INNOVATIVE
- More likely RESEARCHING
- Better at technology discovery
- Faster learning speed
- Tendency to experiment

### RELIGIOUS
- More likely PRAYING
- Higher faith generation
- More devoted to deity
- Affected by religious fervor

### SOCIAL
- Prefers SOCIALIZING
- Better relationship formation
- Group task coordination
- Influenced by group needs

### AMBITIOUS
- Prefers WORKING over IDLE
- Seeks advancement
- Resource gathering focused
- Settlement growth driver

## Decision Update Cycle

The AI brain makes decisions every 3 seconds by default:

```java
AIBrain brain = new AIBrain(personality);

// Update cycle
for (int tick = 0; tick < 1000; tick++) {
    brain.updateBehavior(); // Makes decision if 3s elapsed
    VillagerState currentState = brain.getCurrentState();
    // Apply state effects (eating, working, etc.)
}
```

## Integration Points

### With Civilization Manager
- Track villager assignments to settlements
- Monitor population dynamics
- Resource production per villager

### With Religion System
- Faith generation based on WORSHIP need satisfaction
- Religious fervor affects productivity
- Commandment adherence based on personality

### With Technology System
- RESEARCHING state advances tech progress
- Probability based on INNOVATIVE trait
- Prerequisite techs enable faster research

## Performance Considerations

- Single decision calculation: < 5ms
- Memory cleanup: Automatic on recall
- No active AI for distant villagers (chunk-based)
- Batch updates: Not per-tick, on interval

## Example: Custom Villager

```java
// Create high-innovation scholar
Map<VillagerTrait, Integer> traits = new HashMap<>();
traits.put(VillagerTrait.INNOVATIVE, 95);
traits.put(VillagerTrait.AMBITIOUS, 70);
traits.put(VillagerTrait.SOCIAL, 50);

PersonalityMatrix personality = new PersonalityMatrix(traits);
AIBrain brain = new AIBrain(personality);

// Simulate 1 day
for (int hour = 0; hour < 24; hour++) {
    for (int min = 0; min < 60; min++) {
        brain.updateBehavior();
        // Track state changes
    }
}
```

---

**Next**: [Civilization System Documentation](CIVILIZATION.md)
