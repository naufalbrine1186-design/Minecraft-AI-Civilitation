package com.aicivilization.integration.synergy;

import java.util.*;
import java.util.function.*;

/**
 * Cross-Mod Synergy System
 * Menciptakan gameplay unik ketika multiple mods digunakan bersama
 * 
 * Contoh synergies:
 * - Divine Mekanism: Use faith to power Mekanism machines
 * - Create Rituals: Combine Create automation with religious rituals
 * - Magical Thaumcraft: Enhanced Thaumcraft magic with faith
 * - Economic Prosperity: MineColonies workers gain faith from trade
 */
public class SynergySystem {
    
    private static final SynergySystem INSTANCE = new SynergySystem();
    
    private Map<String, SynergyEffect> registeredSynergies = new HashMap<>();
    private Map<String, SynergyGroup> synergyGroups = new HashMap<>();
    private Set<String> activeSynergies = new HashSet<>();
    
    private SynergySystem() {
        initializeSynergies();
    }
    
    /**
     * Initialize default synergies
     */
    private void initializeSynergies() {
        // Technology + Religion Synergies
        registerTechnologySynergies();
        
        // Magic + Religion Synergies
        registerMagicSynergies();
        
        // Economy + Religion Synergies
        registerEconomySynergies();
        
        // Dimensional + Religion Synergies
        registerDimensionalSynergies();
        
        // Combat + Religion Synergies
        registerCombatSynergies();
    }
    
    /**
     * Technology + Religion Synergies
     */
    private void registerTechnologySynergies() {
        // Divine Mekanism: Convert faith to Mekanism energy
        SynergyEffect divineMek = new SynergyEffect();
        divineMek.id = "divine_mekanism";
        divineMek.name = "Divine Mekanism";
        divineMek.description = "Use faith to power Mekanism machines. Conversion: 1 Faith = 100 RF";
        divineMek.requiredMods.add("mekanism");
        divineMek.faithCost = 0.5; // per tick
        divineMek.bonusMultiplier = 1.5; // 50% bonus efficiency
        divineMek.effect = (player, world) -> {
            // Implementation: Add energy to nearby Mekanism cables
            System.out.println("[Synergy] Divine Mekanism activated!");
        };
        registerSynergy(divineMek);
        
        // Thermal Blessings: Faith enhances Thermal conductivity
        SynergyEffect thermalBlessing = new SynergyEffect();
        thermalBlessing.id = "thermal_blessings";
        thermalBlessing.name = "Thermal Blessings";
        thermalBlessing.description = "Faith increases Thermal machine efficiency by 25-50%";
        thermalBlessing.requiredMods.add("thermal");
        thermalBlessing.faithCost = 0.3;
        thermalBlessing.bonusMultiplier = 1.35;
        registerSynergy(thermalBlessing);
        
        // Applied Energistics Ascension: AE2 networks consume faith
        SynergyEffect aeAscension = new SynergyEffect();
        aeAscension.id = "ae2_ascension";
        aeAscension.name = "Applied Energistics Ascension";
        aeAscension.description = "AE2 networks gain divine channels through faith expenditure";
        aeAscension.requiredMods.add("applied-energistics-2");
        aeAscension.faithCost = 1.0;
        aeAscension.bonusMultiplier = 2.0;
        registerSynergy(aeAscension);
        
        // Create Divine Engineering: Create assemblies powered by faith
        SynergyEffect createDivine = new SynergyEffect();
        createDivine.id = "create_divine";
        createDivine.name = "Create Divine Engineering";
        createDivine.description = "Create mechanical systems harness faith energy for perpetual motion";
        createDivine.requiredMods.add("create");
        createDivine.faithCost = 0.8;
        createDivine.bonusMultiplier = 1.7;
        registerSynergy(createDivine);
    }
    
    /**
     * Magic + Religion Synergies
     */
    private void registerMagicSynergies() {
        // Thaumcraft Revelation: Access higher tiers with faith
        SynergyEffect thaumRevelation = new SynergyEffect();
        thaumRevelation.id = "thaumcraft_revelation";
        thaumRevelation.name = "Thaumcraft Revelation";
        thaumRevelation.description = "Faith unlocks higher Thaumcraft aspects and research tiers";
        thaumRevelation.requiredMods.add("thaumcraft");
        thaumRevelation.faithCost = 2.0;
        thaumRevelation.bonusMultiplier = 3.0; // 3x bonus for higher tier research
        registerSynergy(thaumRevelation);
        
        // Ars Nouveau Divine Magic: Enhanced spell power with faith
        SynergyEffect arsNouveauDivine = new SynergyEffect();
        arsNouveauDivine.id = "ars_nouveau_divine";
        arsNouveauDivine.name = "Ars Nouveau Divine Magic";
        arsNouveauDivine.description = "Spell casting consumes faith for enhanced magical effects (2x power)";
        arsNouveauDivine.requiredMods.add("ars-nouveau");
        arsNouveauDivine.faithCost = 1.5;
        arsNouveauDivine.bonusMultiplier = 2.5;
        registerSynergy(arsNouveauDivine);
        
        // Botania Enlightenment: Mana generation from faith
        SynergyEffect botaniaEnlightenment = new SynergyEffect();
        botaniaEnlightenment.id = "botania_enlightenment";
        botaniaEnlightenment.name = "Botania Enlightenment";
        botaniaEnlightenment.description = "Faith generates Botania mana. Conversion: 1 Faith = 50 Mana";
        botaniaEnlightenment.requiredMods.add("botania");
        botaniaEnlightenment.faithCost = 0.4;
        botaniaEnlightenment.bonusMultiplier = 1.8;
        registerSynergy(botaniaEnlightenment);
        
        // Astral Sorcery Alignment: Faster constellation alignment with faith
        SynergyEffect astralAlignment = new SynergyEffect();
        astralAlignment.id = "astral_alignment";
        astralAlignment.name = "Astral Sorcery Alignment";
        astralAlignment.description = "Faith accelerates constellation alignment (3x speed)";
        astralAlignment.requiredMods.add("astral-sorcery");
        astralAlignment.faithCost = 1.2;
        astralAlignment.bonusMultiplier = 3.0;
        registerSynergy(astralAlignment);
        
        // Blood Magic Enlightenment: Altar tiers boosted by faith
        SynergyEffect bloodMagicEnlight = new SynergyEffect();
        bloodMagicEnlight.id = "blood_magic_enlightenment";
        bloodMagicEnlight.name = "Blood Magic Enlightenment";
        bloodMagicEnlight.description = "Faith reduces LP cost for blood magic rituals (50% reduction)";
        bloodMagicEnlight.requiredMods.add("blood-magic");
        bloodMagicEnlight.faithCost = 1.0;
        bloodMagicEnlight.bonusMultiplier = 2.0;
        registerSynergy(bloodMagicEnlight);
    }
    
    /**
     * Economy + Civilization Synergies
     */
    private void registerEconomySynergies() {
        // MineColonies Divine Economy: Workers gain faith from trade
        SynergyEffect divineEconomy = new SynergyEffect();
        divineEconomy.id = "divine_economy";
        divineEconomy.name = "Divine Economy";
        divineEconomy.description = "MineColonies workers generate faith through successful trades (5 faith/trade)";
        divineEconomy.requiredMods.add("minecolonies");
        divineEconomy.faithCost = 0.0; // Generates faith!
        divineEconomy.bonusMultiplier = 1.5;
        registerSynergy(divineEconomy);
        
        // Holy Trade Routes: Faith improves trade value
        SynergyEffect holyTrade = new SynergyEffect();
        holyTrade.id = "holy_trade_routes";
        holyTrade.name = "Holy Trade Routes";
        holyTrade.description = "Faith improves trade prices by up to 40% for settlements";
        holyTrade.requiredMods.add("minecolonies");
        holyTrade.faithCost = 0.2;
        holyTrade.bonusMultiplier = 1.4;
        registerSynergy(holyTrade);
    }
    
    /**
     * Dimensional + Religion Synergies
     */
    private void registerDimensionalSynergies() {
        // Twilight Forest Pilgrimage: Sacred paths in Twilight
        SynergyEffect twilightPilgrimage = new SynergyEffect();
        twilightPilgrimage.id = "twilight_pilgrimage";
        twilightPilgrimage.name = "Twilight Forest Pilgrimage";
        twilightPilgrimage.description = "Performing rituals in Twilight Forest grants 2x faith generation";
        twilightPilgrimage.requiredMods.add("twilight-forest");
        twilightPilgrimage.faithCost = 0.0;
        twilightPilgrimage.bonusMultiplier = 2.0;
        registerSynergy(twilightPilgrimage);
        
        // Aether Heaven Realm: Aether acts as heavenly dimension
        SynergyEffect aetherHeaven = new SynergyEffect();
        aetherHeaven.id = "aether_heaven";
        aetherHeaven.name = "Aether Heaven Realm";
        aetherHeaven.description = "Aether dimension functions as a heavenly realm with 3x faith generation";
        aetherHeaven.requiredMods.add("aether");
        aetherHeaven.faithCost = 0.0;
        aetherHeaven.bonusMultiplier = 3.0;
        registerSynergy(aetherHeaven);
        
        // BiomesOPlenty Sacred Biomes: Certain biomes are sacred
        SynergyEffect sacredBiomes = new SynergyEffect();
        sacredBiomes.id = "sacred_biomes";
        sacredBiomes.name = "Sacred BiomesOPlenty";
        sacredBiomes.description = "Rituals in sacred BiomesOPlenty (Cherry groves, etc) gain 50% bonus";
        sacredBiomes.requiredMods.add("biomes-o-plenty");
        sacredBiomes.faithCost = 0.0;
        sacredBiomes.bonusMultiplier = 1.5;
        registerSynergy(sacredBiomes);
    }
    
    /**
     * Combat + Religion Synergies
     */
    private void registerCombatSynergies() {
        // Tinkers Construct Divine Weapons: Faith enhances weapons
        SynergyEffect divineTinkers = new SynergyEffect();
        divineTinkers.id = "divine_tinkers";
        divineTinkers.name = "Tinkers Construct Divine Weapons";
        divineTinkers.description = "Faith modifies Tinkers tools with divine properties (20% damage boost)";
        divineTinkers.requiredMods.add("tinkers-construct");
        divineTinkers.faithCost = 0.6;
        divineTinkers.bonusMultiplier = 1.3;
        registerSynergy(divineTinkers);
        
        // Holy Farming: Faith enhances crop growth
        SynergyEffect holyFarming = new SynergyEffect();
        holyFarming.id = "holy_farming";
        holyFarming.name = "Holy Farming Blessings";
        holyFarming.description = "Faith accelerates crop growth by 2x and improves yields";
        holyFarming.requiredMods.add("farmers-delight");
        holyFarming.faithCost = 0.1;
        holyFarming.bonusMultiplier = 2.0;
        registerSynergy(holyFarming);
    }
    
    /**
     * Register synergy effect
     */
    public void registerSynergy(SynergyEffect effect) {
        registeredSynergies.put(effect.id, effect);
        String modList = String.join(", ", effect.requiredMods);
        System.out.println("[Synergy] Registered: " + effect.name + " (Requires: " + modList + ")");
    }
    
    /**
     * Activate synergy (when all required mods are present)
     */
    public void activateSynergy(String synergyId, Set<String> activeMods) {
        SynergyEffect effect = registeredSynergies.get(synergyId);
        if (effect == null) return;
        
        // Check if all required mods are active
        boolean canActivate = activeMods.containsAll(effect.requiredMods);
        
        if (canActivate) {
            activeSynergies.add(synergyId);
            System.out.println("[Synergy] ACTIVATED: " + effect.name);
        }
    }
    
    /**
     * Deactivate synergy
     */
    public void deactivateSynergy(String synergyId) {
        activeSynergies.remove(synergyId);
        SynergyEffect effect = registeredSynergies.get(synergyId);
        if (effect != null) {
            System.out.println("[Synergy] DEACTIVATED: " + effect.name);
        }
    }
    
    /**
     * Check if synergy is active
     */
    public boolean isSynergyActive(String synergyId) {
        return activeSynergies.contains(synergyId);
    }
    
    /**
     * Get all active synergies
     */
    public Collection<SynergyEffect> getActiveSynergies() {
        List<SynergyEffect> active = new ArrayList<>();
        for (String synergyId : activeSynergies) {
            SynergyEffect effect = registeredSynergies.get(synergyId);
            if (effect != null) {
                active.add(effect);
            }
        }
        return active;
    }
    
    /**
     * Get synergy effect
     */
    public SynergyEffect getSynergy(String synergyId) {
        return registeredSynergies.get(synergyId);
    }
    
    /**
     * Get all registered synergies for documentation
     */
    public Collection<SynergyEffect> getAllSynergies() {
        return new ArrayList<>(registeredSynergies.values());
    }
    
    /**
     * Calculate total faith cost of active synergies
     */
    public double getTotalActiveSynergyCost() {
        return getActiveSynergies().stream()
            .mapToDouble(s -> s.faithCost)
            .sum();
    }
    
    /**
     * Calculate combined synergy bonus multiplier
     */
    public double getCombinedSynergyBonus() {
        double multiplier = 1.0;
        for (SynergyEffect synergy : getActiveSynergies()) {
            // Combined multipliers multiplicatively
            multiplier *= synergy.bonusMultiplier;
        }
        return multiplier;
    }
    
    /**
     * Create synergy group (collection of related synergies)
     */
    public void createSynergyGroup(String groupName, List<String> synergyIds) {
        SynergyGroup group = new SynergyGroup();
        group.name = groupName;
        group.synergyIds.addAll(synergyIds);
        synergyGroups.put(groupName, group);
    }
    
    /**
     * Get synergy group
     */
    public SynergyGroup getSynergyGroup(String groupName) {
        return synergyGroups.get(groupName);
    }
    
    /**
     * Get singleton instance
     */
    public static SynergySystem getInstance() {
        return INSTANCE;
    }
    
    /**
     * Print synergy information
     */
    public void printSynergyInfo() {
        System.out.println("\n========== Cross-Mod Synergy System ==========");
        System.out.println("Total Synergies Registered: " + registeredSynergies.size());
        System.out.println("Active Synergies: " + activeSynergies.size());
        System.out.println("\nActive Synergies:");
        for (SynergyEffect effect : getActiveSynergies()) {
            System.out.println("  [+] " + effect.name + 
                             " - Faith Cost: " + effect.faithCost + 
                             " - Bonus: " + (effect.bonusMultiplier - 1.0) * 100 + "%");
        }
        System.out.println("\nCombined Statistics:");
        System.out.println("  Total Faith Cost: " + getTotalActiveSynergyCost() + "/tick");
        System.out.println("  Combined Bonus Multiplier: " + String.format("%.2f", getCombinedSynergyBonus()) + "x");
        System.out.println("===========================================\n");
    }
    
    /**
     * Synergy Effect - describes a cross-mod synergy
     */
    public static class SynergyEffect {
        public String id;
        public String name;
        public String description;
        public Set<String> requiredMods = new HashSet<>();
        public double faithCost; // per tick
        public double bonusMultiplier; // 1.5 = 50% bonus
        public Consumer<Object[]> effect; // Custom effect logic
        public Map<String, Object> properties = new HashMap<>();
        
        @Override
        public String toString() {
            return name + " (" + id + ")\n" +
                   "  Description: " + description + "\n" +
                   "  Requires: " + String.join(", ", requiredMods) + "\n" +
                   "  Faith Cost: " + faithCost + "/tick\n" +
                   "  Bonus: " + String.format("%.1f", (bonusMultiplier - 1.0) * 100) + "%";
        }
    }
    
    /**
     * Synergy Group - collection of related synergies
     */
    public static class SynergyGroup {
        public String name;
        public List<String> synergyIds = new ArrayList<>();
        public String description;
        public int priority = 0;
    }
}

/**
 * Synergy Event - triggered when synergies activate/deactivate
 */
class SynergyEvent {
    public enum Type {
        SYNERGY_ACTIVATED,
        SYNERGY_DEACTIVATED,
        SYNERGY_TRIGGERED,
        SYNERGY_CONFLICT
    }
    
    public Type type;
    public String synergyId;
    public String synergyName;
    public long timestamp;
    public Map<String, Object> data;
    
    public SynergyEvent(Type type, String id, String name) {
        this.type = type;
        this.synergyId = id;
        this.synergyName = name;
        this.timestamp = System.currentTimeMillis();
        this.data = new HashMap<>();
    }
}
