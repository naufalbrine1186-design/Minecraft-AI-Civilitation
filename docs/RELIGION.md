# Religion System Documentation

## Overview

The Religion System manages deity beliefs, miracles, religious fervor, and schisms. Players act as a deity shaping civilization through faith and divine intervention.

## Core Components

### 1. Deity Domains

**File**: [src/main/java/com/aicivilization/religion/DeityDomain.java](src/main/java/com/aicivilization/religion/DeityDomain.java)

10 divine domains available:

| Domain | Focus | Benefits |
|--------|-------|----------|
| NATURE | Natural forces, growth | Agricultural bonuses |
| WAR | Conflict, conquest | Military strength |
| KNOWLEDGE | Learning, innovation | Tech speed bonus |
| HEALING | Health, regeneration | Villager recovery |
| COMMERCE | Trade, wealth | Resource bonuses |
| CRAFT | Creation, building | Production boost |
| TRICKERY | Luck, deception | Probability manipulation |
| JUSTICE | Order, law | Social stability |
| CHAOS | Destruction, change | Radical transformation |
| MYSTERY | Hidden knowledge | Deep tech access |

```java
Deity myDeity = new Deity("Aethermoor", DeityDomain.NATURE);
myDeity.setDescription("Goddess of wild growth");
myDeity.addCommandment("Protect the forests");
myDeity.addCommandment("Spread sacred groves");
```

### 2. Deity Properties

Each deity tracks:
- **Name**: Unique identifier
- **Domain**: Primary focus
- **Description**: Lore and flavor
- **Commandments**: Up to 10 rules (affects schism likelihood)
- **Followers**: Population count
- **Religious Fervor**: 0-100, affects faith generation efficiency

```java
myDeity.setReligiousFervor(75.0f);
myDeity.addFollower(50.0f);
float fervor = myDeity.getReligiousFervor();
List<String> rules = myDeity.getCommandments();
```

### 3. Miracle System

**File**: [src/main/java/com/aicivilization/religion/ReligionSystem.java](src/main/java/com/aicivilization/religion/ReligionSystem.java)

Miracles are divine interventions with:
- **Faith Cost**: Amount of faith required
- **Cooldown**: Time between casts
- **Effect**: World modification
- **Availability**: Base or domain-specific

#### Base Miracles (All Domains)
1. **Bless Crops**: +20% crop yield (20 faith, 60s cooldown)
2. **Heal Villager**: Cure one villager (15 faith, 90s cooldown)
3. **Inspire Creativity**: Boost innovation (25 faith, 120s cooldown)

#### Domain-Specific Miracles

**NATURE**:
- Summon Rain: Induce rainfall (30 faith, 180s)

**WAR**:
- Grant Strength: Temporary military boost (35 faith, 240s)

**KNOWLEDGE**:
- Grant Insight: Speed up research (30 faith, 120s)

**HEALING**:
- Cure Plague: Remove disease from area (40 faith, 300s)

```java
ReligionSystem religion = new ReligionSystem(myDeity);

// Add faith
religion.addFaith(100);
float currentFaith = religion.getTotalFaith(); // 100 * fervor

// Cast miracle
if (religion.castMiracle("bless_crops")) {
    System.out.println("Success!");
} else {
    System.out.println("Not enough faith or on cooldown");
}
```

### 4. Religious Fervor

Religious fervor affects:
- **Faith Gain**: `faith_earned * (fervor/100)`
- **Productivity**: Worshipping villagers produce more
- **Follower Morale**: Higher fervor = happier followers

Fervor increases with:
- Successful miracles
- Commandment adherence
- Temple activities
- Major religious festivals

Fervor decreases with:
- Player inactivity
- Schisms
- Commandment violations
- Religious neglect

```java
religion.getDeity().setReligiousFervor(85.0f);
float faithGain = 100 * (85.0f / 100.0f); // 85 faith
```

### 5. Religious Schism System

When religious fervor drops or commandments are ignored, schisms form:

```java
public class ReligiousSchism {
    private String name;                    // Schism name
    private DeityDomain originalDomain;     // Split from domain
    private float followerCount;            // Breakaway population
    private long createdTime;               // When it formed
}
```

**Schism Mechanics**:
- Auto-generated when conditions met
- Followers split from main religion
- Become rival faction
- Can be resolved by addressing grievances

```java
// Schism forms automatically
religion.createSchism("The Enlightened Path");

// Resolve schism
religion.resolveSchism(0); // Returns 50% of followers
```

## Faith System

### Faith Accumulation

Faith comes from villager worship:
```
faith_per_hour = worship_count * base_rate * (fervor/100)
```

Base rates by villager:
- 1 WORSHIP state villager = 1 faith/hour
- With 50 followers: 50 faith/hour base
- At 80% fervor: 40 faith/hour

### Faith Spending

Miracles consume faith immediately:
```java
if (religion.getTotalFaith() >= miracleCost) {
    religion.castMiracle("heal_villager");
    // Faith deducted automatically
}
```

### Faith Storage

Faith persists and accumulates:
```java
religion.addFaith(500); // Manual addition
religion.setTotalFaith(1000); // Direct set
float currentFaith = religion.getTotalFaith();
```

## Commandment System

Up to 10 custom commandments:

```java
myDeity.addCommandment("Thou shalt not cut sacred trees");
myDeity.addCommandment("Spread agriculture across lands");
myDeity.addCommandment("Honor the pillars of knowledge");

List<String> rules = myDeity.getCommandments(); // Max 10
myDeity.removeCommandment(0); // Remove by index
```

Commandment adherence affects:
- Religious fervor changes
- Schism probability
- Follower happiness
- Miracle effectiveness

## Integration with Other Systems

### With Villager AI
- **WORSHIP State**: Generates faith
- **Fervor Bonus**: Affects productivity during worship
- **Religious Trait**: Influences worship frequency
- **Need Satisfaction**: Worship reduces WORSHIP need

### With Civilization
- **Faith Resource**: Global deity resource
- **Population**: Affects faith generation
- **Settlement Location**: Temples affect local faith
- **Era Progress**: Some techs require faith

### With Economy
- **Faith Cost**: Miracles require resource investment
- **Resource Gain**: Some miracles provide resources
- **Trade Value**: Sacred items worth more

## Example: Complete Religion Cycle

```java
// Create deity
Deity myDeity = new Deity("Solaris", DeityDomain.KNOWLEDGE);
myDeity.setDescription("God of enlightenment");
myDeity.addCommandment("Seek always the truth");
myDeity.addCommand("Spread learning to all");

// Create religion
ReligionSystem religion = new ReligionSystem(myDeity);

// Simulation
for (int day = 0; day < 7; day++) {
    // Villagers worship
    religion.addFaith(50); // Daily worship
    
    // Increase fervor if doing well
    myDeity.setReligiousFervor(75.0f);
    
    // Cast miracles
    if (religion.getTotalFaith() > 100) {
        religion.castMiracle("grant_insight");
        religion.castMiracle("bless_crops");
    }
    
    // Check schism
    if (religion.getSchismCount() > 0) {
        religion.resolveSchism(0);
    }
}

System.out.println(religion); // Display status
```

## Performance Notes

- Faith calculation: O(1)
- Schism creation: O(n) where n = follower count
- Miracle cooldown check: O(1)
- No per-tick updates, event-driven

---

**Next**: [Civilization System Documentation](CIVILIZATION.md)
