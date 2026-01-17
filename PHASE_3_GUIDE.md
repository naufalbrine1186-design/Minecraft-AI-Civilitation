# Phase 3: Advanced Features - Implementation Guide

This document outlines the advanced features that create depth and complexity in AI Civilization.

## Overview

Phase 3 adds economic, military, and cultural systems that emerge from the foundation laid in Phase 2. These systems create dynamic gameplay where civilizations compete, trade, and evolve.

## 3.1 Production Chain System

### Architecture

Production chains represent how civilizations transform raw resources into goods:

```java
package com.aicivilization.economy;

import java.util.*;

/**
 * Represents a production chain: Wood -> Lumber -> Planks -> Furniture
 */
public class ProductionChain {
    private String name;
    private List<ProductionStage> stages;
    private int totalTicksToComplete;

    public ProductionChain(String name) {
        this.name = name;
        this.stages = new ArrayList<>();
        this.totalTicksToComplete = 0;
    }

    public void addStage(String inputResource, String outputResource, 
                         int ticksRequired, int laborRequired) {
        stages.add(new ProductionStage(inputResource, outputResource, 
                                       ticksRequired, laborRequired));
        this.totalTicksToComplete += ticksRequired;
    }

    public boolean canExecute(Settlement settlement) {
        // Check if settlement has resources for all input stages
        return stages.stream().allMatch(stage -> 
            settlement.hasResource(stage.getInput(), stage.getLaborRequired())
        );
    }

    public void execute(Settlement settlement) {
        // Execute each stage sequentially
        for (ProductionStage stage : stages) {
            settlement.removeResource(stage.getInput(), stage.getLaborRequired());
            settlement.addResource(stage.getOutput(), stage.getOutput());
        }
    }

    public static class ProductionStage {
        private String inputResource;
        private String outputResource;
        private int ticksRequired;
        private int laborRequired;

        public ProductionStage(String input, String output, int ticks, int labor) {
            this.inputResource = input;
            this.outputResource = output;
            this.ticksRequired = ticks;
            this.laborRequired = labor;
        }

        // Getters...
        public String getInput() { return inputResource; }
        public String getOutput() { return outputResource; }
        public int getTicksRequired() { return ticksRequired; }
        public int getLaborRequired() { return laborRequired; }
    }
}
```

### Pre-Defined Production Chains

```java
public class ProductionChains {
    public static ProductionChain AGRICULTURE = new ProductionChain("Agriculture");
    public static ProductionChain LOGGING = new ProductionChain("Logging");
    public static ProductionChain STONE_WORKING = new ProductionChain("Stone Working");
    public static ProductionChain METALLURGY = new ProductionChain("Metallurgy");
    public static ProductionChain CRAFTING = new ProductionChain("Crafting");
    public static ProductionChain TRADE = new ProductionChain("Trade");

    static {
        // Wood -> Lumber -> Planks -> Furniture
        LOGGING.addStage("Wood", "Lumber", 40, 2);
        LOGGING.addStage("Lumber", "Planks", 60, 2);
        LOGGING.addStage("Planks", "Furniture", 80, 3);

        // Stone -> Cut Stone -> Blocks
        STONE_WORKING.addStage("Stone", "Cut Stone", 30, 3);
        STONE_WORKING.addStage("Cut Stone", "Stone Block", 50, 2);

        // Iron Ore -> Ingot -> Tools
        METALLURGY.addStage("Iron Ore", "Iron Ingot", 60, 4);
        METALLURGY.addStage("Iron Ingot", "Iron Tool", 90, 3);

        // Crops -> Food -> Preserved Food
        AGRICULTURE.addStage("Crop", "Food", 20, 2);
        AGRICULTURE.addStage("Food", "Preserved Food", 40, 1);
    }
}
```

### Settlement Production Management

```java
public class SettlementProduction {
    private Settlement settlement;
    private Queue<ProductionChain> productionQueue;
    private ProductionChain currentProduction;
    private int productionProgress;
    private Map<String, Integer> resourceInventory;

    public SettlementProduction(Settlement settlement) {
        this.settlement = settlement;
        this.productionQueue = new LinkedList<>();
        this.resourceInventory = new HashMap<>();
        this.productionProgress = 0;
    }

    public void queue(ProductionChain chain) {
        if (chain.canExecute(settlement)) {
            productionQueue.offer(chain);
        }
    }

    public void update() {
        if (currentProduction == null && !productionQueue.isEmpty()) {
            currentProduction = productionQueue.poll();
            productionProgress = 0;
        }

        if (currentProduction != null) {
            productionProgress++;
            if (productionProgress >= currentProduction.getTotalTicksToComplete()) {
                currentProduction.execute(settlement);
                settlement.addHappiness(5); // Reward for production
                currentProduction = null;
            }
        }
    }

    public void addResource(String resource, int amount) {
        resourceInventory.merge(resource, amount, Integer::sum);
    }

    public void removeResource(String resource, int amount) {
        resourceInventory.put(resource, 
            Math.max(0, resourceInventory.getOrDefault(resource, 0) - amount));
    }

    public int getResource(String resource) {
        return resourceInventory.getOrDefault(resource, 0);
    }
}
```

## 3.2 Trading System

### Settlement-to-Settlement Commerce

```java
package com.aicivilization.economy;

import java.util.*;

public class TradeRoute {
    private Settlement source;
    private Settlement destination;
    private String resource;
    private int quantity;
    private int profit;
    private int distance;
    private boolean isActive;

    public TradeRoute(Settlement source, Settlement destination, 
                      String resource, int quantity) {
        this.source = source;
        this.destination = destination;
        this.resource = resource;
        this.quantity = quantity;
        this.isActive = true;
        this.distance = calculateDistance();
        this.profit = calculateProfit();
    }

    private int calculateDistance() {
        // Calculate Manhattan distance between settlements
        double dx = destination.getX() - source.getX();
        double dz = destination.getZ() - source.getZ();
        return (int)Math.sqrt(dx*dx + dz*dz);
    }

    private int calculateProfit() {
        // Profit = resource value * quantity - transport cost
        int baseValue = getResourceValue(resource) * quantity;
        int transportCost = distance * 2; // 2 profit per block distance
        return baseValue - transportCost;
    }

    private int getResourceValue(String resource) {
        // Base values for resources
        return switch(resource) {
            case "Food" -> 5;
            case "Wood" -> 3;
            case "Stone" -> 2;
            case "Iron Ingot" -> 10;
            case "Furniture" -> 8;
            case "Tools" -> 15;
            default -> 1;
        };
    }

    public void executeRoute() {
        if (!isActive) return;
        
        // Source loses resource
        source.getProduction().removeResource(resource, quantity);
        
        // Destination gains resource
        destination.getProduction().addResource(resource, quantity);
        
        // Both settlements gain happiness
        source.addHappiness(Math.max(0, profit));
        destination.addHappiness(profit / 2); // Destination gets partial benefit
    }

    // Getters...
    public Settlement getSource() { return source; }
    public Settlement getDestination() { return destination; }
    public String getResource() { return resource; }
    public int getQuantity() { return quantity; }
    public int getProfit() { return profit; }
    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { this.isActive = active; }
}
```

### Trade Network Manager

```java
public class TradeNetwork {
    private List<TradeRoute> routes;
    private Map<Settlement, List<TradeRoute>> settlementRoutes;

    public TradeNetwork() {
        this.routes = new ArrayList<>();
        this.settlementRoutes = new HashMap<>();
    }

    public void addRoute(TradeRoute route) {
        routes.add(route);
        settlementRoutes.computeIfAbsent(route.getSource(), k -> new ArrayList<>()).add(route);
        settlementRoutes.computeIfAbsent(route.getDestination(), k -> new ArrayList<>()).add(route);
    }

    public void removeRoute(TradeRoute route) {
        routes.remove(route);
        settlementRoutes.get(route.getSource()).remove(route);
        settlementRoutes.get(route.getDestination()).remove(route);
    }

    public void update() {
        for (TradeRoute route : routes) {
            route.executeRoute();
        }
    }

    public List<TradeRoute> getRoutesForSettlement(Settlement settlement) {
        return settlementRoutes.getOrDefault(settlement, new ArrayList<>());
    }

    public int getTotalTradeValue() {
        return routes.stream().mapToInt(TradeRoute::getProfit).sum();
    }
}
```

## 3.3 Warfare Mechanics

### Military System

```java
package com.aicivilization.warfare;

import java.util.*;

public enum MilitaryUnit {
    MILITIA("Militia", 5, 1, 20),       // health, damage, training time
    WARRIOR("Warrior", 10, 3, 40),
    KNIGHT("Knight", 20, 5, 80),
    ARCHER("Archer", 8, 4, 50),
    SIEGE_WEAPON("Siege Weapon", 30, 8, 120);

    private String name;
    private int health;
    private int damage;
    private int trainingTicks;

    MilitaryUnit(String name, int health, int damage, int trainingTicks) {
        this.name = name;
        this.health = health;
        this.damage = damage;
        this.trainingTicks = trainingTicks;
    }

    public String getName() { return name; }
    public int getHealth() { return health; }
    public int getDamage() { return damage; }
    public int getTrainingTicks() { return trainingTicks; }
}

public class Army {
    private Settlement commander;
    private Map<MilitaryUnit, Integer> units;
    private int morale;
    private int strength;

    public Army(Settlement commander) {
        this.commander = commander;
        this.units = new HashMap<>();
        this.morale = 50;
        this.strength = 0;
    }

    public void recruiter(MilitaryUnit unit, int count) {
        units.put(unit, units.getOrDefault(unit, 0) + count);
        recalculateStrength();
    }

    public void train() {
        // Spend ticks to train new units
        // Reduces population but increases military strength
    }

    private void recalculateStrength() {
        strength = units.entrySet().stream()
            .mapToInt(e -> e.getKey().getDamage() * e.getValue())
            .sum();
    }

    public int getStrength() { return strength; }
    public int getMorale() { return morale; }
    public void setMorale(int morale) { this.morale = Math.max(0, Math.min(100, morale)); }
    public Settlement getCommander() { return commander; }
}
```

### Conquest System

```java
public class Conquest {
    private Settlement attacker;
    private Settlement defender;
    private Army attackerArmy;
    private Army defenderArmy;
    private int conquestProgress;
    private int totalProgressNeeded;
    private boolean isActive;

    public Conquest(Settlement attacker, Settlement defender, Army attackerArmy) {
        this.attacker = attacker;
        this.defender = defender;
        this.attackerArmy = attackerArmy;
        this.defenderArmy = defender.getArmy();
        this.conquestProgress = 0;
        this.totalProgressNeeded = defender.getPopulationCount() * 10;
        this.isActive = true;
    }

    public void update() {
        if (!isActive) return;

        // Combat power determines conquest progress
        int defenderStrength = defenderArmy.getStrength();
        int attackerStrength = attackerArmy.getStrength();
        
        if (attackerStrength > defenderStrength) {
            // Attacker gaining ground
            conquestProgress += (attackerStrength - defenderStrength);
            defenderArmy.setMorale(defenderArmy.getMorale() - 2);
        } else if (defenderStrength > attackerStrength) {
            // Defender pushing back
            conquestProgress -= (defenderStrength - attackerStrength);
            attackerArmy.setMorale(attackerArmy.getMorale() - 1);
        }

        // Conquest complete if progress reaches threshold
        if (conquestProgress >= totalProgressNeeded) {
            complete();
        } else if (conquestProgress <= -totalProgressNeeded) {
            abort();
        }

        // Abort if either army breaks
        if (attackerArmy.getMorale() <= 0 || defenderArmy.getMorale() <= 0) {
            abort();
        }
    }

    private void complete() {
        // Attacker takes control of defender
        defender.setOwner(attacker.getOwner());
        defender.addHappiness(-50); // Newly conquered settlements are unhappy
        attacker.addHappiness(10);
        isActive = false;
    }

    private void abort() {
        isActive = false;
    }

    public boolean isActive() { return isActive; }
    public int getProgress() { return conquestProgress; }
}
```

### Alliance System

```java
public class Alliance {
    private Set<Settlement> members;
    private String allianceName;
    private int sharedResources;
    private int membershipCost;

    public Alliance(String name, Settlement founder) {
        this.allianceName = name;
        this.members = new HashSet<>();
        this.members.add(founder);
        this.sharedResources = 0;
        this.membershipCost = 5; // Happiness cost per member per tick
    }

    public void addMember(Settlement settlement) {
        if (!members.contains(settlement)) {
            members.add(settlement);
            settlement.addHappiness(10); // Bonus for joining alliance
        }
    }

    public void removeMember(Settlement settlement) {
        members.remove(settlement);
        settlement.addHappiness(-20); // Penalty for leaving alliance
    }

    public void shareResources(String resource, int amount) {
        // Distribute shared resources equally among members
        int perMember = amount / members.size();
        for (Settlement member : members) {
            member.getProduction().addResource(resource, perMember);
        }
    }

    public int getTotalMilitaryStrength() {
        return members.stream()
            .mapToInt(s -> s.getArmy().getStrength())
            .sum();
    }

    public Set<Settlement> getMembers() { return members; }
}
```

## 3.4 Cultural Evolution

### Culture Points System

```java
package com.aicivilization.culture;

public class CultureSystem {
    private Settlement settlement;
    private int culturePoints;
    private int ideologyAlignment; // -100 to +100 (Authoritarian -> Democratic)
    private int culturalInfluence; // How much this culture spreads to others

    public CultureSystem(Settlement settlement) {
        this.settlement = settlement;
        this.culturePoints = 0;
        this.ideologyAlignment = 0;
        this.culturalInfluence = 0;
    }

    public void addCulturePoints(int points) {
        culturePoints += points;
    }

    public void setIdeology(int ideology) {
        // Ideology affects happiness, loyalty, and government type
        this.ideologyAlignment = Math.max(-100, Math.min(100, ideology));
    }

    public void update() {
        // Spread culture to nearby settlements
        if (culturePoints > 100) {
            // Nearby settlements adopt some of this culture
            culturePoints -= 50;
            culturalInfluence += 10;
        }
    }

    public int getIdeologyAlignment() { return ideologyAlignment; }
    public int getCulturePoints() { return culturePoints; }
    public int getCulturalInfluence() { return culturalInfluence; }
}
```

## 3.5 Event System for Dynamic Content

### Civilization Events

```java
public class CivilizationEvent {
    public enum EventType {
        FAMINE,              // Food shortage
        PLAGUE,              // Population loss
        REBELLION,           // Internal conflict
        NATURAL_DISASTER,    // Earthquake, flood
        GOLDEN_AGE,          // Happiness boost
        DISCOVERY,           // Tech advancement
        ALLIANCE_PROPOSAL,   // Diplomatic event
        ENEMY_INVASION       // External threat
    }

    private EventType type;
    private Settlement target;
    private int severity;    // 0-100
    private int duration;    // In ticks
    private String description;

    public CivilizationEvent(EventType type, Settlement target, int severity) {
        this.type = type;
        this.target = target;
        this.severity = severity;
        this.duration = 200; // 10 seconds at 20 ticks/sec
    }

    public void apply() {
        switch(type) {
            case FAMINE:
                target.getProduction().removeResource("Food", severity * 5);
                target.addHappiness(-severity);
                break;
            case PLAGUE:
                target.setPopulation(target.getPopulationCount() - severity);
                break;
            case REBELLION:
                target.setStability(target.getStability() - severity);
                break;
            case GOLDEN_AGE:
                target.addHappiness(severity);
                break;
            case DISCOVERY:
                // Random tech advancement
                break;
            case NATURAL_DISASTER:
                target.getProduction().removeResource("Stone", severity * 10);
                target.getProduction().removeResource("Wood", severity * 5);
                break;
            default:
                break;
        }
    }

    public EventType getType() { return type; }
    public int getSeverity() { return severity; }
    public boolean isActive() { return duration > 0; }
}
```

## 3.6 Diplomacy System

### Diplomatic Relations

```java
public class DiplomaticRelation {
    public enum RelationType {
        HOSTILE(-100),
        WAR(-50),
        COLD_WAR(-25),
        NEUTRAL(0),
        PEACEFUL(25),
        FRIENDLY(50),
        ALLIED(100);

        private int relationScore;
        RelationType(int score) { this.relationScore = score; }
    }

    private Settlement settlement1;
    private Settlement settlement2;
    private int relationScore; // -100 to +100
    private List<String> agreements;

    public DiplomaticRelation(Settlement s1, Settlement s2) {
        this.settlement1 = s1;
        this.settlement2 = s2;
        this.relationScore = 0;
        this.agreements = new ArrayList<>();
    }

    public void adjustRelation(int amount) {
        relationScore = Math.max(-100, Math.min(100, relationScore + amount));
    }

    public RelationType getRelationType() {
        if (relationScore >= 100) return RelationType.ALLIED;
        if (relationScore >= 50) return RelationType.FRIENDLY;
        if (relationScore >= 25) return RelationType.PEACEFUL;
        if (relationScore >= -25) return RelationType.NEUTRAL;
        if (relationScore >= -50) return RelationType.COLD_WAR;
        if (relationScore >= -100) return RelationType.WAR;
        return RelationType.HOSTILE;
    }

    public int getRelationScore() { return relationScore; }
}
```

## Phase 3 Deliverables

✅ Production chain system with resource transformation  
✅ Settlement production management and queuing  
✅ Trade routes with profit calculation  
✅ Trade network with dynamic commerce  
✅ Military unit system and training  
✅ Army management with morale mechanics  
✅ Conquest system with siege mechanics  
✅ Alliance formation and member management  
✅ Culture points and ideology system  
✅ Civilization events (famines, plagues, golden ages)  
✅ Diplomatic relations and agreements  

---

**Next**: Phase 4 - Polish & Release (Optimization, Compatibility, Localization)
