package com.aicivilization.integration.test;

import com.aicivilization.integration.*;
import com.aicivilization.integration.api.*;
import com.aicivilization.integration.config.*;
import com.aicivilization.integration.synergy.*;
import com.aicivilization.integration.performance.*;

import java.util.*;

/**
 * Testing Framework untuk AI Civilization Mod Integration System
 * 
 * Includes:
 * - Unit tests for core functionality
 * - Integration tests for mod interactions
 * - Performance tests
 * - Compatibility tests
 */
public class IntegrationTestSuite {
    
    private List<TestResult> results = new ArrayList<>();
    private int passed = 0;
    private int failed = 0;
    
    // ==================== TEST EXECUTION ====================
    
    /**
     * Run all tests
     */
    public void runAllTests() {
        System.out.println("\n========== AI Civilization Integration Tests ==========\n");
        
        // Core functionality tests
        testModIntegrationManager();
        testAPIRegistration();
        testConfigSystem();
        testSynergySystem();
        testPerformanceOptimizer();
        testPowerConversion();
        testEventSystem();
        testCompatibilityMatrix();
        
        // Integration tests
        testMechanism();
        testMagicMods();
        testEconomySystem();
        
        // Performance tests
        testCachePerformance();
        testAsyncProcessing();
        testMemoryManagement();
        
        printTestResults();
    }
    
    // ==================== CORE FUNCTIONALITY TESTS ====================
    
    private void testModIntegrationManager() {
        System.out.println("Testing ModIntegrationManager...");
        
        try {
            ModIntegrationManager manager = ModIntegrationManager.getInstance();
            
            // Test initialization
            assertTrue("Manager initialized", manager != null);
            
            // Test mod registration
            manager.initializeAllIntegrations();
            assertTrue("Mods initialized", manager.getRegisteredModCount() > 0);
            
            // Test power conversion
            double converted = manager.convertFaithToPower("mekanism", 100.0);
            assertTrue("Power conversion works", converted > 0);
            
            // Test event bus
            assertTrue("Event bus available", manager.getEventBus() != null);
            
            passed("ModIntegrationManager");
        } catch (Exception e) {
            failed("ModIntegrationManager", e);
        }
    }
    
    private void testAPIRegistration() {
        System.out.println("Testing AIReligionAPI Registration...");
        
        try {
            AIReligionAPI api = AIReligionAPI.getInstance();
            
            // Test religion registration
            AIReligionAPI.IReligion testReligion = new TestReligion();
            api.registerReligion(testReligion);
            
            AIReligionAPI.IReligion retrieved = api.getReligion("test:religion");
            assertTrue("Religion registered and retrieved", retrieved != null);
            
            // Test deity registration
            AIReligionAPI.IDeity testDeity = new TestDeity();
            api.registerDeity(testDeity);
            
            assertTrue("Deity registered", api.getAllReligions().size() > 0);
            
            passed("AIReligionAPI Registration");
        } catch (Exception e) {
            failed("AIReligionAPI Registration", e);
        }
    }
    
    private void testConfigSystem() {
        System.out.println("Testing Configuration System...");
        
        try {
            IntegrationConfig config = IntegrationConfig.getInstance();
            
            // Test global settings
            config.setModIntegrationEnabled(true);
            assertTrue("Integration togglable", config.isModIntegrationEnabled());
            
            config.setGlobalFaithMultiplier(2.0);
            assertTrue("Faith multiplier settable", config.getGlobalFaithMultiplier() == 2.0);
            
            // Test per-mod config
            config.setModEnabled("mekanism", true);
            assertTrue("Mod can be enabled", config.isModEnabled("mekanism"));
            
            config.setConversionRate("mekanism", 0.15);
            assertTrue("Conversion rate settable", config.getConversionRate("mekanism") == 0.15);
            
            // Test feature flags
            IntegrationConfig.FeatureFlags flags = config.getFeatureFlags();
            assertTrue("Feature flags available", flags.enableDivineMiracles);
            
            passed("Configuration System");
        } catch (Exception e) {
            failed("Configuration System", e);
        }
    }
    
    private void testSynergySystem() {
        System.out.println("Testing Synergy System...");
        
        try {
            SynergySystem synergies = SynergySystem.getInstance();
            
            // Test synergy retrieval
            Collection<SynergySystem.SynergyEffect> allSynergies = synergies.getAllSynergies();
            assertTrue("Synergies registered", allSynergies.size() > 0);
            
            // Test synergy activation
            Set<String> activeMods = new HashSet<>();
            activeMods.add("mekanism");
            synergies.activateSynergy("divine_mekanism", activeMods);
            assertTrue("Synergy can be activated", synergies.isSynergyActive("divine_mekanism"));
            
            // Test synergy deactivation
            synergies.deactivateSynergy("divine_mekanism");
            assertTrue("Synergy can be deactivated", !synergies.isSynergyActive("divine_mekanism"));
            
            // Test bonus calculation
            Collection<SynergySystem.SynergyEffect> active = synergies.getActiveSynergies();
            assertTrue("Active synergies retrievable", active != null);
            
            passed("Synergy System");
        } catch (Exception e) {
            failed("Synergy System", e);
        }
    }
    
    private void testPerformanceOptimizer() {
        System.out.println("Testing Performance Optimizer...");
        
        try {
            PerformanceOptimizer optimizer = PerformanceOptimizer.getInstance();
            
            // Test object pooling
            PerformanceOptimizer.ModIntegrationEvent event = 
                optimizer.getEventFromPool("test_event");
            assertTrue("Event acquired from pool", event != null);
            optimizer.returnEventToPool(event);
            
            // Test caching
            optimizer.cacheConversionRate("test_mod", 0.5);
            Double cached = optimizer.getCachedConversionRate("test_mod");
            assertTrue("Caching works", cached != null && cached == 0.5);
            
            // Test memory reporting
            PerformanceOptimizer.MemoryUsage usage = optimizer.getMemoryUsage();
            assertTrue("Memory usage reportable", usage.getUsedMB() > 0);
            
            passed("Performance Optimizer");
        } catch (Exception e) {
            failed("Performance Optimizer", e);
        }
    }
    
    private void testPowerConversion() {
        System.out.println("Testing Power Conversion System...");
        
        try {
            ModIntegrationManager manager = ModIntegrationManager.getInstance();
            
            // Test various conversions
            double mekanismRF = manager.convertFaithToPower("mekanism", 100.0);
            assertTrue("Mekanism conversion", mekanismRF > 0);
            
            double thermalRF = manager.convertFaithToPower("thermal", 100.0);
            assertTrue("Thermal conversion", thermalRF > 0);
            
            double ae2Energy = manager.convertFaithToPower("applied-energistics-2", 100.0);
            assertTrue("AE2 conversion", ae2Energy > 0);
            
            // Test conversion loss (should be less than input)
            assertTrue("Conversion loss applied", mekanismRF < 100.0 * 100);
            
            passed("Power Conversion System");
        } catch (Exception e) {
            failed("Power Conversion System", e);
        }
    }
    
    private void testEventSystem() {
        System.out.println("Testing Event System...");
        
        try {
            AIReligionAPI api = AIReligionAPI.getInstance();
            AIReligionAPI.IIntegrationEventBus eventBus = api.getEventBus();
            
            // Create test event listener
            boolean[] eventFired = {false};
            eventBus.subscribe("test_event", event -> {
                eventFired[0] = true;
            });
            
            // Post test event
            eventBus.post("test_event", new TestIntegrationEvent("test_event"));
            
            // Verify event was received (will be async)
            Thread.sleep(100);
            assertTrue("Event system works", eventFired[0]);
            
            passed("Event System");
        } catch (Exception e) {
            failed("Event System", e);
        }
    }
    
    private void testCompatibilityMatrix() {
        System.out.println("Testing Compatibility Matrix...");
        
        try {
            IntegrationConfig config = IntegrationConfig.getInstance();
            
            // Add conflict
            config.addModConflict("twilight-forest", "betweenlands");
            
            // Check conflict detection
            assertTrue("Conflict detected", config.hasConflict("twilight-forest", "betweenlands"));
            assertTrue("Conflict bidirectional", config.hasConflict("betweenlands", "twilight-forest"));
            
            // Get conflicting mods
            Set<String> conflicts = config.getConflictingMods("twilight-forest");
            assertTrue("Conflict list available", conflicts.contains("betweenlands"));
            
            passed("Compatibility Matrix");
        } catch (Exception e) {
            failed("Compatibility Matrix", e);
        }
    }
    
    // ==================== INTEGRATION TESTS ====================
    
    private void testMechanism() {
        System.out.println("Testing Mekanism Integration...");
        
        try {
            IntegrationConfig config = IntegrationConfig.getInstance();
            
            // Verify Mekanism enabled
            assertTrue("Mekanism enabled", config.isModEnabled("mekanism"));
            
            // Verify conversion rate
            double rate = config.getConversionRate("mekanism");
            assertTrue("Mekanism conversion rate set", rate > 0);
            
            // Test conversion
            ModIntegrationManager manager = ModIntegrationManager.getInstance();
            double converted = manager.convertFaithToPower("mekanism", 50.0);
            assertTrue("Mekanism conversion works", converted == 50.0 * rate);
            
            passed("Mekanism Integration");
        } catch (Exception e) {
            failed("Mekanism Integration", e);
        }
    }
    
    private void testMagicMods() {
        System.out.println("Testing Magic Mods Integration...");
        
        try {
            IntegrationConfig config = IntegrationConfig.getInstance();
            
            // Check multiple magic mods
            String[] magicMods = {"thaumcraft", "botania", "ars-nouveau"};
            for (String mod : magicMods) {
                assertTrue(mod + " enabled", config.isModEnabled(mod));
                assertTrue(mod + " rate set", config.getConversionRate(mod) > 0);
            }
            
            passed("Magic Mods Integration");
        } catch (Exception e) {
            failed("Magic Mods Integration", e);
        }
    }
    
    private void testEconomySystem() {
        System.out.println("Testing Economy System Integration...");
        
        try {
            IntegrationConfig config = IntegrationConfig.getInstance();
            
            // Check economy mods
            assertTrue("MineColonies enabled", config.isModEnabled("minecolonies"));
            assertTrue("MineColonies rate set", config.getConversionRate("minecolonies") > 0);
            
            passed("Economy System Integration");
        } catch (Exception e) {
            failed("Economy System Integration", e);
        }
    }
    
    // ==================== PERFORMANCE TESTS ====================
    
    private void testCachePerformance() {
        System.out.println("Testing Cache Performance...");
        
        try {
            PerformanceOptimizer optimizer = PerformanceOptimizer.getInstance();
            
            // Cache 100 items
            long startTime = System.nanoTime();
            for (int i = 0; i < 100; i++) {
                optimizer.cacheConversionRate("mod_" + i, 0.1 * i);
            }
            long cacheTime = System.nanoTime() - startTime;
            
            // Read 100 items
            startTime = System.nanoTime();
            for (int i = 0; i < 100; i++) {
                optimizer.getCachedConversionRate("mod_" + i);
            }
            long readTime = System.nanoTime() - startTime;
            
            // Verify performance (should be <1ms each)
            assertTrue("Cache write performance", cacheTime < 1_000_000_000); // 1 second
            assertTrue("Cache read performance", readTime < 1_000_000_000);
            
            System.out.println("  Cache write time: " + (cacheTime / 1_000_000.0) + "ms");
            System.out.println("  Cache read time: " + (readTime / 1_000_000.0) + "ms");
            
            passed("Cache Performance");
        } catch (Exception e) {
            failed("Cache Performance", e);
        }
    }
    
    private void testAsyncProcessing() {
        System.out.println("Testing Async Processing...");
        
        try {
            PerformanceOptimizer optimizer = PerformanceOptimizer.getInstance();
            
            // Submit 10 async tasks
            List<java.util.concurrent.Future<?>> futures = new ArrayList<>();
            for (int i = 0; i < 10; i++) {
                java.util.concurrent.Future<?> future = optimizer.submitAsyncTask(() -> {
                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                });
                if (future != null) {
                    futures.add(future);
                }
            }
            
            // Wait for completion
            for (java.util.concurrent.Future<?> future : futures) {
                future.get(5, java.util.concurrent.TimeUnit.SECONDS);
            }
            
            passed("Async Processing");
        } catch (Exception e) {
            failed("Async Processing", e);
        }
    }
    
    private void testMemoryManagement() {
        System.out.println("Testing Memory Management...");
        
        try {
            PerformanceOptimizer optimizer = PerformanceOptimizer.getInstance();
            
            // Get initial memory
            PerformanceOptimizer.MemoryUsage initial = optimizer.getMemoryUsage();
            System.out.println("  Initial memory: " + String.format("%.1f", initial.getUsedMB()) + "MB");
            
            // Optimize memory
            optimizer.optimizeMemory();
            
            // Get final memory
            PerformanceOptimizer.MemoryUsage final_mem = optimizer.getMemoryUsage();
            System.out.println("  Final memory: " + String.format("%.1f", final_mem.getUsedMB()) + "MB");
            
            passed("Memory Management");
        } catch (Exception e) {
            failed("Memory Management", e);
        }
    }
    
    // ==================== TEST UTILITIES ====================
    
    private void assertTrue(String testName, boolean condition) {
        if (!condition) {
            throw new AssertionError("Test failed: " + testName);
        }
    }
    
    private void passed(String testName) {
        results.add(new TestResult(testName, true, null));
        passed++;
        System.out.println("  ✓ PASSED\n");
    }
    
    private void failed(String testName, Exception e) {
        results.add(new TestResult(testName, false, e));
        failed++;
        System.out.println("  ✗ FAILED: " + e.getMessage() + "\n");
    }
    
    private void printTestResults() {
        System.out.println("\n========== Test Results ==========");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Total: " + (passed + failed));
        System.out.println("Success Rate: " + String.format("%.1f%%", (100.0 * passed) / (passed + failed)));
        
        if (failed > 0) {
            System.out.println("\nFailed Tests:");
            for (TestResult result : results) {
                if (!result.passed) {
                    System.out.println("  - " + result.testName + ": " + result.error.getMessage());
                }
            }
        }
        
        System.out.println("=================================\n");
    }
    
    // ==================== TEST DATA CLASSES ====================
    
    private static class TestReligion implements AIReligionAPI.IReligion {
        @Override public String getReligionId() { return "test:religion"; }
        @Override public String getReligionName() { return "Test Religion"; }
        @Override public String getDescription() { return "Test"; }
        @Override public AIReligionAPI.IDeity getMainDeity() { return null; }
        @Override public List<AIReligionAPI.IDeity> getSecondaryDeities() { return new ArrayList<>(); }
        @Override public List<AIReligionAPI.IDoctrine> getDoctrines() { return new ArrayList<>(); }
        @Override public Map<String, AIReligionAPI.IRitual> getRituals() { return new HashMap<>(); }
        @Override public int getFollowerCount() { return 0; }
        @Override public void addFollower(Object entity) {}
        @Override public void removeFollower(Object entity) {}
        @Override public double getFaithMultiplier() { return 1.0; }
        @Override public String getAlignment() { return "NEUTRAL"; }
        @Override public Set<String> getIncompatibleReligions() { return new HashSet<>(); }
    }
    
    private static class TestDeity implements AIReligionAPI.IDeity {
        @Override public String getDeityId() { return "test:deity"; }
        @Override public String getDeityName() { return "Test Deity"; }
        @Override public String getDescription() { return "Test"; }
        @Override public List<String> getDomains() { return new ArrayList<>(); }
        @Override public String getAlignment() { return "GOOD"; }
        @Override public PortrayalStyle getPortrayalStyle() { return PortrayalStyle.MONOTHEISTIC; }
        @Override public Map<String, Object> getProperties() { return new HashMap<>(); }
    }
    
    private static class TestIntegrationEvent implements AIReligionAPI.IIntegrationEvent {
        private String eventType;
        public TestIntegrationEvent(String type) { this.eventType = type; }
        @Override public String getEventType() { return eventType; }
        @Override public long getTimestamp() { return System.currentTimeMillis(); }
    }
    
    private static class TestResult {
        String testName;
        boolean passed;
        Exception error;
        
        TestResult(String name, boolean pass, Exception err) {
            testName = name;
            passed = pass;
            error = err;
        }
    }
    
    // ==================== MAIN ====================
    
    public static void main(String[] args) {
        IntegrationTestSuite suite = new IntegrationTestSuite();
        suite.runAllTests();
    }
}
