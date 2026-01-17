# Technology System Documentation

## Overview

The Technology System provides a complete tech tree spanning from prehistoric times to the future, enabling civilization advancement and unlocking new capabilities.

## Architecture

### Technology Progression Model

Technologies advance through 8 eras with prerequisite dependencies:

```
PREHISTORIC (0)
    ↓
TRIBAL (1) 
    ↓
CLASSICAL (2)
    ↓
MEDIEVAL (3)
    ↓
RENAISSANCE (4)
    ↓
INDUSTRIAL (5)
    ↓
MODERN (6)
    ↓
FUTURE (7)
```

### Technology Properties

**File**: [src/main/java/com/aicivilization/technology/Technology.java](src/main/java/com/aicivilization/technology/Technology.java)

Each technology has:

```java
public class Technology {
    private String id;                      // Unique identifier
    private String name;                    // Display name
    private String description;             // Detailed info
    private CivilizationEra requiredEra;    // Minimum era
    private List<String> prerequisiteTechs; // Must discover first
    private int researchTimeHours;          // Time to research
    private Map<String, Float> resourceCost; // Resources needed
}
```

Example:
```java
Technology agriculture = new Technology(
    "agriculture",
    "Agriculture",
    "Domesticate plants for reliable food",
    CivilizationEra.TRIBAL,
    20  // hours
);
agriculture.addPrerequisite("stone_tools");
agriculture.setResourceCost("wood", 50);
```

## Complete Tech Tree

### Prehistoric Era

**Fire Mastery**
- Time: 10 hours
- Prerequisites: None
- Cost: None
- Unlocks: Cooking, light, heating

**Stone Tools**
- Time: 8 hours
- Prerequisites: None
- Cost: None
- Unlocks: Better resource gathering

### Tribal Era

**Agriculture**
- Time: 20 hours
- Prerequisites: Stone Tools
- Cost: 50 wood
- Unlocks: Permanent settlements

**Animal Domestication**
- Time: 25 hours
- Prerequisites: None
- Cost: 100 food
- Unlocks: Animal resources, milk, leather

### Classical Era

**Writing**
- Time: 30 hours
- Prerequisites: Agriculture
- Cost: None
- Unlocks: Knowledge preservation, laws

**Mathematics**
- Time: 35 hours
- Prerequisites: Writing
- Cost: None
- Unlocks: Complex engineering, astronomy

**Architecture**
- Time: 40 hours
- Prerequisites: Mathematics
- Cost: 200 stone
- Unlocks: Complex structures, temples

### Medieval Era

**Metallurgy**
- Time: 50 hours
- Prerequisites: Fire Mastery
- Cost: 150 stone
- Unlocks: Metal tools, weapons

**Feudalism**
- Time: 45 hours
- Prerequisites: Writing, Architecture
- Cost: None
- Unlocks: Social hierarchy, governance

### Renaissance Era

**Printing Press**
- Time: 60 hours
- Prerequisites: Writing, Metallurgy
- Cost: Included
- Unlocks: Knowledge spread, libraries

**Scientific Method**
- Time: 70 hours
- Prerequisites: Mathematics, Writing
- Cost: None
- Unlocks: Faster tech research, innovation

### Industrial Era

**Steam Power**
- Time: 80 hours
- Prerequisites: Scientific Method, Metallurgy
- Cost: 500 wood
- Unlocks: Automation, factories

**Mechanization**
- Time: 90 hours
- Prerequisites: Steam Power
- Cost: 400 stone
- Unlocks: Mass production, transportation

### Modern Era

**Electricity**
- Time: 100 hours
- Prerequisites: Steam Power, Scientific Method
- Cost: Included
- Unlocks: Power generation, technology

**Industrial Chemistry**
- Time: 110 hours
- Prerequisites: Scientific Method, Mechanization
- Cost: Included
- Unlocks: Synthetic materials, medicine

### Future Era

**Nuclear Power**
- Time: 150 hours
- Prerequisites: Electricity, Industrial Chemistry
- Cost: Included
- Unlocks: Advanced energy, weapons

**Genetic Engineering**
- Time: 160 hours
- Prerequisites: Scientific Method, Industrial Chemistry
- Cost: Included
- Unlocks: Biotech, farming advances

## Technology Tree Management

### TechnologyTree Class

**File**: [src/main/java/com/aicivilization/technology/TechnologyTree.java](src/main/java/com/aicivilization/technology/TechnologyTree.java)

```java
TechnologyTree techTree = new TechnologyTree();

// Get technology
Optional<Technology> agriculture = techTree.getTech("agriculture");

// Get by era
List<Technology> tribalTechs = techTree.getTechsByEra(
    CivilizationEra.TRIBAL
);

// Get accessible techs
Set<String> discovered = new HashSet<>();
discovered.add("fire_mastery");
discovered.add("stone_tools");

List<Technology> accessible = techTree.getAccessibleTechs(
    discovered,
    CivilizationEra.TRIBAL
);

// Total count
int totalTechs = techTree.getTotalTechCount(); // 40+
```

## Tech Accessibility Rules

Technology is accessible when:
1. Current era >= required era
2. All prerequisites are discovered
3. Not already discovered

```java
// Agriculture is accessible if:
// - Current era >= TRIBAL
// - "stone_tools" is discovered
// - "agriculture" not yet discovered

boolean canResearch = 
    currentEra.getLevel() >= CivilizationEra.TRIBAL.getLevel() &&
    discoveredTechs.contains("stone_tools") &&
    !discoveredTechs.contains("agriculture");
```

## Research System

### Research Flow

```
1. Villager in RESEARCHING state
2. Select accessible tech
3. Deduct resource costs
4. Begin research (time-based)
5. Complete and unlock tech
6. Spread to all settlements
```

### Research Mechanics

```java
// Settlement tracks research progress
Settlement settlement = civManager.getSettlement("Village A");

// Start research
settlement.discoverTech("agriculture"); // In real system, time-based

// Check progress
if (settlement.hasTech("agriculture")) {
    System.out.println("Agriculture discovered!");
    // Unlock benefits
}

// Spread globally
civManager.discoverTech("agriculture");
```

### Research Modifiers

Research time affected by:
- **INNOVATIVE trait**: -20% time per +10 points
- **Scientific Method**: -30% time
- **Religious fervor**: +10% time (monks focus)
- **Population**: More villagers = faster (non-linear)

```
Base time: 20 hours (agriculture)
With 80 INNOVATIVE: 20 * 0.84 = 16.8 hours
With Scientific Method: 16.8 * 0.7 = 11.76 hours
```

## Technology Benefits

### Direct Bonuses

Each tech provides specific benefits:
- **Building Types**: New structures available
- **Production**: Yield bonuses
- **Population**: Growth increase
- **Happiness**: Morale boost

### Unlock Bonuses

Discovering techs unlocks:
- New technologies (prerequisites met)
- Settlement types
- Wonder buildings
- Special villager classes

### Cascade Effects

```
Fire Mastery
    → Metallurgy (prereq)
        → Mechanization (prereq)
            → Industrial era (prereqs)
                → Electricity (prereq)
                    → Modern era possible
```

## Tech Specialization

Settlements can specialize:

```java
// Agricultural settlement
civManager.getSettlement("Farm")
    .addResource("food", 200);

// Industrial settlement
civManager.getSettlement("Factory")
    .addResource("metal", 150);

// Research settlement
civManager.getSettlement("Academy")
    .discoverTech("scientific_method");
```

## Example: Full Tech Progression

```java
TechnologyTree techTree = new TechnologyTree();
Set<String> discovered = new HashSet<>();
CivilizationEra era = CivilizationEra.PREHISTORIC;

// Simulate tech progression
int yearsElapsed = 0;
while (discovered.size() < techTree.getTotalTechCount()) {
    yearsElapsed++;
    
    // Discover tech each year
    var accessible = techTree.getAccessibleTechs(discovered, era);
    if (!accessible.isEmpty()) {
        discovered.add(accessible.get(0).getId());
        System.out.println("Discovered: " + accessible.get(0).getName());
    }
    
    // Check era advance
    int requiredTechs = (era.getLevel() + 1) * 3;
    if (discovered.size() >= requiredTechs && 
        era != CivilizationEra.FUTURE) {
        era = era.getNextEra();
        System.out.println("Advanced to " + era.getDisplayName());
    }
}

System.out.println("Full progression: " + yearsElapsed + " years");
```

## Performance Notes

- Tech lookup: O(1) via HashMap
- Accessibility check: O(n) where n = prerequisites
- Era techs: O(m) where m = total techs
- Batch processing: No per-tick overhead

## Future Extensions

Planned tech tree expansions:
- Era-specific specializations
- Cross-era tech branches
- Tech obsolescence
- Alternative tech paths
- Hybrid techs combining domains

---

**Documentation Index**:
- [Villager AI System](VILLAGER_AI.md)
- [Religion System](RELIGION.md)
- [Civilization System](CIVILIZATION.md)
- [Technology System](TECHNOLOGY.md) ← You are here
