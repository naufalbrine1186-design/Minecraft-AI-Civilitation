package com.aicivilization.integration.config;

import java.util.*;

/**
 * Configuration System untuk AI Civilization Mod Integration
 * 
 * Memungkinkan user untuk mengkonfigurasi:
 * - Enable/disable integrasi per mod
 * - Conversion rates antara faith dan energy systems lain
 * - Feature toggles per mod
 * - Performance settings
 * - Compatibility options
 */
public class IntegrationConfig {
    
    private static final IntegrationConfig INSTANCE = new IntegrationConfig();
    
    // ==================== GLOBAL SETTINGS ====================
    
    private boolean enableModIntegration = true;
    private boolean enableCrossMod = true;
    private boolean enablePowerConversion = true;
    private double globalFaithMultiplier = 1.0;
    private int updateIntervalTicks = 20;
    private int maxConcurrentOperations = 5;
    
    // ==================== MOD SETTINGS ====================
    
    private Map<String, ModConfig> modConfigs = new HashMap<>();
    private Map<String, ConversionConfig> conversionConfigs = new HashMap<>();
    
    // ==================== PERFORMANCE SETTINGS ====================
    
    private boolean enableCaching = true;
    private int cacheSize = 1000;
    private int eventQueueSize = 5000;
    private boolean enableAsyncOperations = true;
    private int asyncThreads = 4;
    
    // ==================== COMPATIBILITY SETTINGS ====================
    
    private Set<String> incompatibleMods = new HashSet<>();
    private Map<String, Set<String>> modConflicts = new HashMap<>();
    private boolean strictCompatibilityCheck = false;
    
    private IntegrationConfig() {
        loadDefaults();
    }
    
    /**
     * Load default configuration
     */
    private void loadDefaults() {
        // Technology mods
        registerModConfig("mekanism", true, 1.0, 1.0);
        registerModConfig("thermal", true, 1.0, 0.95);
        registerModConfig("applied-energistics-2", true, 1.0, 1.2);
        registerModConfig("immersive-engineering", true, 1.0, 0.9);
        registerModConfig("create", true, 1.0, 1.1);
        registerModConfig("ender-io", true, 1.0, 1.0);
        
        // Magic mods
        registerModConfig("thaumcraft", true, 1.0, 1.3);
        registerModConfig("ars-nouveau", true, 1.0, 1.2);
        registerModConfig("botania", true, 1.0, 1.4);
        registerModConfig("astral-sorcery", true, 1.0, 1.3);
        registerModConfig("blood-magic", true, 1.0, 1.2);
        registerModConfig("evildcraft", true, 1.0, 1.1);
        registerModConfig("bewitchment", true, 1.0, 1.25);
        
        // Economy & Civilization
        registerModConfig("minecolonies", true, 1.0, 0.8);
        registerModConfig("simpletrade", true, 1.0, 0.5);
        
        // Dimensional
        registerModConfig("twilight-forest", true, 1.0, 1.15);
        registerModConfig("aether", true, 1.0, 1.35);
        registerModConfig("biomes-o-plenty", true, 1.0, 0.85);
        
        // Combat & Farming
        registerModConfig("tinkers-construct", true, 1.0, 1.05);
        registerModConfig("tough-as-nails", true, 1.0, 0.8);
        registerModConfig("harvestcraft", true, 1.0, 0.7);
        registerModConfig("farmers-delight", true, 1.0, 0.75);
        
        // Storage
        registerModConfig("storage-drawers", true, 1.0, 0.3);
        registerModConfig("sophisticated-storage", true, 1.0, 0.4);
        
        // Transportation
        registerModConfig("waystones", true, 1.0, 0.95);
        
        // Utility & Decoration
        registerModConfig("bibliocraft", true, 1.0, 0.5);
        registerModConfig("journey-map", true, 1.0, 0.2);
        registerModConfig("jei", true, 1.0, 0.1);
        registerModConfig("gravestone", true, 1.0, 0.9);
    }
    
    /**
     * Register configuration untuk mod tertentu
     */
    public void registerModConfig(String modId, boolean enabled, double faithMultiplier, double conversionRate) {
        ModConfig config = new ModConfig();
        config.modId = modId;
        config.enabled = enabled;
        config.faithMultiplier = faithMultiplier;
        config.conversionRate = conversionRate;
        modConfigs.put(modId, config);
        
        // Register conversion config
        ConversionConfig conversion = new ConversionConfig();
        conversion.modId = modId;
        conversion.baseConversionRate = conversionRate;
        conversion.maxConversionPerTick = 10.0 * conversionRate;
        conversion.conversionLossPercent = 5.0; // 5% loss
        conversionConfigs.put(modId, conversion);
    }
    
    // ==================== GLOBAL GETTERS/SETTERS ====================
    
    public boolean isModIntegrationEnabled() { return enableModIntegration; }
    public void setModIntegrationEnabled(boolean value) { this.enableModIntegration = value; }
    
    public boolean isCrossModEnabled() { return enableCrossMod; }
    public void setCrossModEnabled(boolean value) { this.enableCrossMod = value; }
    
    public boolean isPowerConversionEnabled() { return enablePowerConversion; }
    public void setPowerConversionEnabled(boolean value) { this.enablePowerConversion = value; }
    
    public double getGlobalFaithMultiplier() { return globalFaithMultiplier; }
    public void setGlobalFaithMultiplier(double value) { this.globalFaithMultiplier = value; }
    
    public int getUpdateIntervalTicks() { return updateIntervalTicks; }
    public void setUpdateIntervalTicks(int value) { this.updateIntervalTicks = value; }
    
    public int getMaxConcurrentOperations() { return maxConcurrentOperations; }
    public void setMaxConcurrentOperations(int value) { this.maxConcurrentOperations = value; }
    
    // ==================== MOD CONFIG ====================
    
    public ModConfig getModConfig(String modId) {
        return modConfigs.getOrDefault(modId, createDefaultModConfig(modId));
    }
    
    public void setModEnabled(String modId, boolean enabled) {
        ModConfig config = getModConfig(modId);
        config.enabled = enabled;
    }
    
    public boolean isModEnabled(String modId) {
        return getModConfig(modId).enabled;
    }
    
    public void setModFaithMultiplier(String modId, double multiplier) {
        getModConfig(modId).faithMultiplier = multiplier;
    }
    
    public double getModFaithMultiplier(String modId) {
        return getModConfig(modId).faithMultiplier * globalFaithMultiplier;
    }
    
    public Map<String, ModConfig> getAllModConfigs() {
        return new HashMap<>(modConfigs);
    }
    
    // ==================== CONVERSION CONFIG ====================
    
    public ConversionConfig getConversionConfig(String modId) {
        return conversionConfigs.getOrDefault(modId, createDefaultConversionConfig(modId));
    }
    
    public double getConversionRate(String modId) {
        return getConversionConfig(modId).baseConversionRate;
    }
    
    public void setConversionRate(String modId, double rate) {
        getConversionConfig(modId).baseConversionRate = rate;
    }
    
    public double getMaxConversionPerTick(String modId) {
        return getConversionConfig(modId).maxConversionPerTick;
    }
    
    public double getConversionLossPercent(String modId) {
        return getConversionConfig(modId).conversionLossPercent;
    }
    
    // ==================== PERFORMANCE SETTINGS ====================
    
    public boolean isCachingEnabled() { return enableCaching; }
    public void setCachingEnabled(boolean value) { this.enableCaching = value; }
    
    public int getCacheSize() { return cacheSize; }
    public void setCacheSize(int value) { this.cacheSize = value; }
    
    public int getEventQueueSize() { return eventQueueSize; }
    public void setEventQueueSize(int value) { this.eventQueueSize = value; }
    
    public boolean isAsyncOperationsEnabled() { return enableAsyncOperations; }
    public void setAsyncOperationsEnabled(boolean value) { this.enableAsyncOperations = value; }
    
    public int getAsyncThreads() { return asyncThreads; }
    public void setAsyncThreads(int value) { this.asyncThreads = value; }
    
    // ==================== COMPATIBILITY SETTINGS ====================
    
    public void markModIncompatible(String modId) {
        incompatibleMods.add(modId);
    }
    
    public boolean isModIncompatible(String modId) {
        return incompatibleMods.contains(modId);
    }
    
    public void addModConflict(String mod1, String mod2) {
        modConflicts.computeIfAbsent(mod1, k -> new HashSet<>()).add(mod2);
        modConflicts.computeIfAbsent(mod2, k -> new HashSet<>()).add(mod1);
    }
    
    public boolean hasConflict(String mod1, String mod2) {
        Set<String> conflicts = modConflicts.get(mod1);
        return conflicts != null && conflicts.contains(mod2);
    }
    
    public Set<String> getConflictingMods(String modId) {
        return modConflicts.getOrDefault(modId, new HashSet<>());
    }
    
    public boolean isStrictCompatibilityCheck() { return strictCompatibilityCheck; }
    public void setStrictCompatibilityCheck(boolean value) { this.strictCompatibilityCheck = value; }
    
    // ==================== FEATURE FLAGS ====================
    
    public static class FeatureFlags {
        public boolean enableDivineMiracles = true;
        public boolean enableAfterlifeDimensions = true;
        public boolean enableReligiousNPCs = true;
        public boolean enableReligiousEconomy = true;
        public boolean enableInterfaithRelations = true;
        public boolean enableCustomReligions = true;
        public boolean enableCrossModSynergies = true;
        public boolean enableDynamicConversion = true;
        public boolean enableEventSystem = true;
        public boolean enableModApiServer = true;
    }
    
    private FeatureFlags features = new FeatureFlags();
    
    public FeatureFlags getFeatureFlags() {
        return features;
    }
    
    // ==================== HELPER METHODS ====================
    
    private ModConfig createDefaultModConfig(String modId) {
        ModConfig config = new ModConfig();
        config.modId = modId;
        config.enabled = true;
        config.faithMultiplier = 1.0;
        config.features = new HashMap<>();
        modConfigs.put(modId, config);
        return config;
    }
    
    private ConversionConfig createDefaultConversionConfig(String modId) {
        ConversionConfig config = new ConversionConfig();
        config.modId = modId;
        config.baseConversionRate = 0.1;
        config.maxConversionPerTick = 1.0;
        config.conversionLossPercent = 5.0;
        conversionConfigs.put(modId, config);
        return config;
    }
    
    public static IntegrationConfig getInstance() {
        return INSTANCE;
    }
    
    /**
     * Configuration untuk individual mod
     */
    public static class ModConfig {
        public String modId;
        public boolean enabled;
        public double faithMultiplier;
        public double conversionRate;
        public Map<String, Boolean> features = new HashMap<>();
        public Map<String, Object> customProperties = new HashMap<>();
        
        /**
         * Enable feature untuk mod ini
         */
        public void enableFeature(String featureName) {
            features.put(featureName, true);
        }
        
        /**
         * Disable feature untuk mod ini
         */
        public void disableFeature(String featureName) {
            features.put(featureName, false);
        }
        
        /**
         * Check if feature enabled
         */
        public boolean isFeatureEnabled(String featureName) {
            return features.getOrDefault(featureName, true);
        }
        
        /**
         * Set custom property
         */
        public void setProperty(String key, Object value) {
            customProperties.put(key, value);
        }
        
        /**
         * Get custom property
         */
        public Object getProperty(String key) {
            return customProperties.get(key);
        }
    }
    
    /**
     * Configuration untuk power conversion
     */
    public static class ConversionConfig {
        public String modId;
        public double baseConversionRate; // faith -> RF/FE/Mana
        public double maxConversionPerTick;
        public double conversionLossPercent; // 5% = energy loss
        public boolean allowBidirectional = false; // RF -> faith?
        
        /**
         * Calculate actual conversion dengan loss
         */
        public double calculateConversion(double faithAmount) {
            double converted = faithAmount * baseConversionRate;
            double loss = converted * (conversionLossPercent / 100.0);
            return converted - loss;
        }
    }
    
    /**
     * Load config dari file YAML (placeholder untuk implementation)
     */
    public static void loadFromFile(String filePath) {
        System.out.println("[Config] Loading configuration from: " + filePath);
        // TODO: Implement YAML loading
    }
    
    /**
     * Save config ke file YAML (placeholder untuk implementation)
     */
    public void saveToFile(String filePath) {
        System.out.println("[Config] Saving configuration to: " + filePath);
        // TODO: Implement YAML saving
    }
    
    /**
     * Print current configuration
     */
    public void printConfiguration() {
        System.out.println("\n========== AI Civilization Integration Config ==========");
        System.out.println("Global Integration: " + enableModIntegration);
        System.out.println("Cross-Mod Support: " + enableCrossMod);
        System.out.println("Power Conversion: " + enablePowerConversion);
        System.out.println("Global Faith Multiplier: " + globalFaithMultiplier);
        System.out.println("Update Interval: " + updateIntervalTicks + " ticks");
        System.out.println("Max Concurrent Operations: " + maxConcurrentOperations);
        System.out.println("Caching Enabled: " + enableCaching);
        System.out.println("Async Operations: " + enableAsyncOperations + " (" + asyncThreads + " threads)");
        System.out.println("\nRegistered Mods: " + modConfigs.size());
        for (ModConfig config : modConfigs.values()) {
            System.out.println("  - " + config.modId + ": " + (config.enabled ? "ENABLED" : "DISABLED") + 
                             " (multiplier: " + config.faithMultiplier + ")");
        }
        System.out.println("=========================================================\n");
    }
}

/**
 * Config builder untuk mudah configure
 */
class IntegrationConfigBuilder {
    
    private IntegrationConfig config;
    
    public IntegrationConfigBuilder() {
        this.config = IntegrationConfig.getInstance();
    }
    
    public IntegrationConfigBuilder enableModIntegration(boolean enable) {
        config.setModIntegrationEnabled(enable);
        return this;
    }
    
    public IntegrationConfigBuilder setGlobalFaithMultiplier(double multiplier) {
        config.setGlobalFaithMultiplier(multiplier);
        return this;
    }
    
    public IntegrationConfigBuilder enableMod(String modId) {
        config.setModEnabled(modId, true);
        return this;
    }
    
    public IntegrationConfigBuilder disableMod(String modId) {
        config.setModEnabled(modId, false);
        return this;
    }
    
    public IntegrationConfigBuilder setConversionRate(String modId, double rate) {
        config.setConversionRate(modId, rate);
        return this;
    }
    
    public IntegrationConfigBuilder enableCaching() {
        config.setCachingEnabled(true);
        return this;
    }
    
    public IntegrationConfigBuilder enableAsyncOperations(int threads) {
        config.setAsyncOperationsEnabled(true);
        config.setAsyncThreads(threads);
        return this;
    }
    
    public IntegrationConfigBuilder addModConflict(String mod1, String mod2) {
        config.addModConflict(mod1, mod2);
        return this;
    }
    
    public IntegrationConfig build() {
        return config;
    }
}
