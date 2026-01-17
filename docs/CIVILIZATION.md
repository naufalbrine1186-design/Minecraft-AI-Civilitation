# Civilization System Documentation

## Overview

The Civilization System manages settlements, populations, resource, era progression, and technology diffusion across the game world.

## Core Components

### 1. Civilization Eras

**File**: [src/main/java/com/aicivilization/civilization/CivilizationEra.java](src/main/java/com/aicivilization/civilization/CivilizationEra.java)

8 progression eras from primitive to advanced:

| Era | Level | Key Features |
|-----|-------|--------------|
| PREHISTORIC | 0 | Fire, Basic Tools |
| TRIBAL | 1 | Agriculture, Villages |
| CLASSICAL | 2 | Writing, Architecture |
| MEDIEVAL | 3 | Metallurgy, Feudalism |
| RENAISSANCE | 4 | Printing, Science |
| INDUSTRIAL | 5 | Steam Power, Machines |
| MODERN | 6 | Electricity, Chemistry |
| FUTURE | 7 | Nuclear, Genetics |

```java
CivilizationEra currentEra = CivilizationEra.TRIBAL;
CivilizationEra nextEra = currentEra.getNextEra();
String display = currentEra.getDisplayName(); // "Tribal"
int level = currentEra.getLevel(); // 1
```

### 2. Settlement Management

**File**: [src/main/java/com/aicivilization/civilization/Settlement.java](src/main/java/com/aicivilization/civilization/Settlement.java)

Settlements are the basic civilization unit:

```java
Settlement village = new Settlement("Greenfield", 100, 64, 150);
```

**Settlement Attributes**:
- **Name**: Unique identifier
- **Location**: World coordinates (x, y, z)
- **Population**: Population count
- **Era**: Current technology era
- **Resources**: Inventory of materials
- **Technologies**: Discovered techs
- **Happiness**: 0-100 morale level
- **Age**: Time since creation

```java
// Population management
village.addPopulation(10);
int pop = village.getPopulationCount();

// Resource management
village.addResource("food", 100);
village.consumeResource("wood", 50);
float woodCount = village.getResource("wood");

// Technology tracking
village.discoverTech("agriculture");
boolean hasAgriculture = village.hasTech("agriculture");

// Happiness
village.setHappiness(75.0f);
float morale = village.getHappiness();

// Era advancement
village.advanceEra();
```

### 3. Resource System

Each settlement has resource inventory:

**Base Resources**:
- **Food**: Sustains population
- **Wood**: Construction, fuel
- **Stone**: Building, tools
- **Metal**: Advanced tools, weapons
- **Knowledge**: Technology unlocking

**Custom Resources**: Add any resource type

```java
// Initialize with default resources
Settlement settlement = new Settlement("City", 0, 0, 0);
settlement.getResources(); // {food: 100, wood: 50, stone: 30}

// Add custom resources
settlement.addResource("iron", 25);
settlement.addResource("cotton", 15);

// Check and consume
if (settlement.getResource("iron") >= 10) {
    settlement.consumeResource("iron", 10);
}
```

### 4. Global Civilization Manager

**File**: [src/main/java/com/aicivilization/civilization/CivilizationManager.java](src/main/java/com/aicivilization/civilization/CivilizationManager.java)

Manages all settlements and global civilization state:

```java
CivilizationManager civManager = new CivilizationManager();

// Create settlements
Settlement village1 = civManager.createSettlement("Village A", 100, 70, 200);
Settlement village2 = civManager.createSettlement("Village B", -300, 65, 500);

// Manage settlements
civManager.getSettlement("Village A"); // Returns Optional
civManager.getAllSettlements(); // Collection
civManager.removeSettlement("Village A");

// Global technology
civManager.discoverTech("fire_mastery");
civManager.discoverTech("agriculture");
civManager.hasTech("agriculture"); // true

// Global era progression
civManager.getGlobalEra(); // Current era
civManager.advanceGlobalEra(); // Attempt advance

// Population tracking
civManager.getTotalPopulation(); // Sum across all settlements
civManager.getSettlementCount(); // Number of settlements
```

## Era Advancement

### Requirements

To advance to next era, civilization must:
1. Have at least 1 settlement
2. Discover minimum techs: `(nextLevel + 1) * 3`
   - Level 0→1 (Tribal): 3 techs
   - Level 1→2 (Classical): 6 techs
   - Level 2→3 (Medieval): 9 techs

### Process

```java
if (civManager.advanceGlobalEra()) {
    // Success - all settlements advance
    System.out.println("Era advanced!");
} else {
    // Not enough techs discovered
    System.out.println("Need more tech discoveries");
}
```

### Effects of Advancement

- All settlements unlock new era techs
- New miracle abilities available
- Population growth potential increases
- Resource generation rates improve
- Game becomes more complex

## Technology Diffusion

Technologies discovered by any settlement spread to all:

```java
// Settlement A discovers tech
villageA.discoverTech("agriculture");

// Globally available
civManager.discoverTech("agriculture");

// All settlements now have it
villageB.hasTech("agriculture"); // true
```

## Population Management

Population affects:
- Resource consumption
- Tech research speed
- Era advancement requirements
- Civilization strength

```java
// Grow population
settlement.addPopulation(5);

// Decline population (disaster, war, etc.)
settlement.addPopulation(-10);

// Track total
civManager.updateTotalPopulation();
int global = civManager.getTotalPopulation();
```

## Happiness System

Happiness (0-100) affects:
- Productivity in settlements
- Population growth rate
- Resistance to schisms
- Disaster likelihood

```java
settlement.setHappiness(80.0f);
float morale = settlement.getHappiness();

// Factors affecting happiness
// - Available food (high = happy)
// - Recent disasters (low = sad)
// - Tech advancement (high = happy)
// - Population density (varies)
```

## Resource Flow

```
[Production] → [Consumption] → [Depletion]

Production:
- Villager labor
- Tech-based bonuses
- Miracle effects

Consumption:
- Population sustenance
- Construction projects
- Tech research

Depletion:
- Trade exports
- Disasters
- Warfare
```

## Civilization Lifecycle

```
Creation → Growth → Expansion → Era Change → Specialization → Decline(?)
```

**Creation Phase**:
- New settlement established
- Low population, basic tech
- Focus on resource gathering

**Growth Phase**:
- Population increases
- Settlements multiply
- Basic techs discovered

**Expansion Phase**:
- Multiple settlements
- Tech diffusion
- Resource specialization

**Era Change**:
- Sufficient tech discovery
- Advancement to new era
- Unlock new possibilities

## Example: Settlement Simulation

```java
CivilizationManager civManager = new CivilizationManager();

// Establish civilization
Settlement capital = civManager.createSettlement(
    "Alexandria", 0, 64, 0
);
Settlement outpost = civManager.createSettlement(
    "Harbor", 100, 65, 150
);

// Progress through eras
for (int year = 0; year < 100; year++) {
    // Resource production
    capital.addResource("food", 50);
    capital.addResource("wood", 30);
    
    // Population growth
    capital.addPopulation(2);
    
    // Happiness affects growth
    capital.setHappiness(70.0f);
    
    // Tech discovery
    if (year == 10) civManager.discoverTech("agriculture");
    if (year == 20) civManager.discoverTech("writing");
    if (year == 30) civManager.discoverTech("mathematics");
    if (year == 40) civManager.advanceGlobalEra();
    
    // Spread tech to outpost
    civManager.getSettlement("Harbor").ifPresent(s -> {
        for (var tech : civManager.getGlobalTechs()) {
            s.discoverTech(tech);
        }
    });
}

System.out.println(civManager);
```

## Performance Considerations

- Settlement tracking: O(n) where n = settlements
- Tech diffusion: O(m) where m = settlements * techs
- Population sum: O(n)
- Batch updates: Not per-tick, on events
- Era check: O(1) comparison

---

**Next**: [Technology System Documentation](TECHNOLOGY.md)
