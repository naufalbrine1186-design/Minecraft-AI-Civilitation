package com.aicivilization.integration.performance;

import java.util.*;
import java.util.concurrent.*;

/**
 * Performance Optimization Layer untuk Mod Integration System
 * 
 * Optimisasi:
 * - Object pooling untuk frequently created objects
 * - Caching dengan LRU eviction
 * - Async batch processing
 * - Lazy loading
 * - Memory management
 */
public class PerformanceOptimizer {
    
    private static final PerformanceOptimizer INSTANCE = new PerformanceOptimizer();
    
    // ==================== OBJECT POOLING ====================
    
    private ObjectPool<ModIntegrationEvent> eventPool;
    private ObjectPool<ConversionRequest> requestPool;
    private ObjectPool<SynergyCalculation> calcPool;
    
    // ==================== CACHING ====================
    
    private LRUCache<String, Double> conversionCache;
    private LRUCache<String, Boolean> modStatusCache;
    private LRUCache<String, Object> modDataCache;
    
    // ==================== ASYNC PROCESSING ====================
    
    private ExecutorService asyncExecutor;
    private BlockingQueue<Runnable> taskQueue;
    
    // ==================== STATISTICS ====================
    
    private CacheStatistics cacheStats;
    private PerformanceMetrics metrics;
    
    private PerformanceOptimizer() {
        initialize();
    }
    
    /**
     * Initialize performance systems
     */
    private void initialize() {
        // Object pools
        this.eventPool = new ObjectPool<>(ModIntegrationEvent::new, 100);
        this.requestPool = new ObjectPool<>(ConversionRequest::new, 50);
        this.calcPool = new ObjectPool<>(SynergyCalculation::new, 50);
        
        // Caches
        this.conversionCache = new LRUCache<>(1000);
        this.modStatusCache = new LRUCache<>(100);
        this.modDataCache = new LRUCache<>(500);
        
        // Async executor
        this.asyncExecutor = Executors.newFixedThreadPool(4);
        this.taskQueue = new LinkedBlockingQueue<>(5000);
        
        // Statistics
        this.cacheStats = new CacheStatistics();
        this.metrics = new PerformanceMetrics();
        
        System.out.println("[Performance] Optimizer initialized with:");
        System.out.println("  - Object pools: 100 events, 50 requests, 50 calculations");
        System.out.println("  - Caches: 1000 conversions, 100 statuses, 500 data");
        System.out.println("  - Async threads: 4");
        System.out.println("  - Task queue size: 5000");
    }
    
    // ==================== OBJECT POOLING ====================
    
    /**
     * Get event dari pool (daripada allocate baru)
     */
    public ModIntegrationEvent getEventFromPool(String eventType) {
        ModIntegrationEvent event = eventPool.acquire();
        event.eventType = eventType;
        event.timestamp = System.currentTimeMillis();
        return event;
    }
    
    /**
     * Return event ke pool untuk reuse
     */
    public void returnEventToPool(ModIntegrationEvent event) {
        eventPool.release(event);
    }
    
    /**
     * Get conversion request dari pool
     */
    public ConversionRequest getConversionRequest(String modId, double faithAmount) {
        ConversionRequest request = requestPool.acquire();
        request.modId = modId;
        request.faithAmount = faithAmount;
        request.timestamp = System.currentTimeMillis();
        return request;
    }
    
    /**
     * Return conversion request ke pool
     */
    public void returnConversionRequest(ConversionRequest request) {
        requestPool.release(request);
    }
    
    /**
     * Get synergy calculation dari pool
     */
    public SynergyCalculation getSynergyCalculation() {
        SynergyCalculation calc = calcPool.acquire();
        return calc;
    }
    
    /**
     * Return synergy calculation ke pool
     */
    public void returnSynergyCalculation(SynergyCalculation calc) {
        calc.reset();
        calcPool.release(calc);
    }
    
    // ==================== CACHING ====================
    
    /**
     * Get cached conversion rate
     */
    public Double getCachedConversionRate(String modId) {
        cacheStats.conversionHits++;
        return conversionCache.get(modId);
    }
    
    /**
     * Cache conversion rate
     */
    public void cacheConversionRate(String modId, double rate) {
        conversionCache.put(modId, rate);
        cacheStats.conversionWrites++;
    }
    
    /**
     * Get cached mod status
     */
    public Boolean getCachedModStatus(String modId) {
        cacheStats.statusHits++;
        return modStatusCache.get(modId);
    }
    
    /**
     * Cache mod status
     */
    public void cacheModStatus(String modId, boolean enabled) {
        modStatusCache.put(modId, enabled);
        cacheStats.statusWrites++;
    }
    
    /**
     * Get cached mod data
     */
    public Object getCachedModData(String cacheKey) {
        cacheStats.dataHits++;
        return modDataCache.get(cacheKey);
    }
    
    /**
     * Cache mod data
     */
    public void cacheModData(String cacheKey, Object data) {
        modDataCache.put(cacheKey, data);
        cacheStats.dataWrites++;
    }
    
    /**
     * Clear all caches
     */
    public void clearAllCaches() {
        conversionCache.clear();
        modStatusCache.clear();
        modDataCache.clear();
        System.out.println("[Performance] All caches cleared");
    }
    
    // ==================== ASYNC PROCESSING ====================
    
    /**
     * Submit task untuk async processing
     */
    public Future<?> submitAsyncTask(Runnable task) {
        try {
            metrics.totalAsyncTasks++;
            return asyncExecutor.submit(() -> {
                long startTime = System.nanoTime();
                try {
                    task.run();
                } finally {
                    long duration = System.nanoTime() - startTime;
                    metrics.asyncTaskDuration.add(duration / 1_000_000.0); // ms
                }
            });
        } catch (RejectedExecutionException e) {
            System.err.println("[Performance] Async task queue full!");
            metrics.rejectedTasks++;
            return null;
        }
    }
    
    /**
     * Submit batch of tasks
     */
    public List<Future<?>> submitAsyncBatch(List<Runnable> tasks) {
        List<Future<?>> futures = new ArrayList<>();
        for (Runnable task : tasks) {
            Future<?> future = submitAsyncTask(task);
            if (future != null) {
                futures.add(future);
            }
        }
        return futures;
    }
    
    /**
     * Wait untuk all async tasks selesai
     */
    public boolean waitForAsyncCompletion(long timeoutMs) {
        try {
            return asyncExecutor.awaitTermination(timeoutMs, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }
    }
    
    // ==================== BATCH OPERATIONS ====================
    
    /**
     * Batch process conversions
     */
    public List<Double> batchConvertFaith(List<ConversionRequest> requests) {
        List<Double> results = new ArrayList<>();
        
        // Process in batches of 10
        int batchSize = 10;
        for (int i = 0; i < requests.size(); i += batchSize) {
            int end = Math.min(i + batchSize, requests.size());
            List<ConversionRequest> batch = requests.subList(i, end);
            
            // Process batch
            for (ConversionRequest request : batch) {
                Double cached = getCachedConversionRate(request.modId);
                if (cached != null) {
                    results.add(request.faithAmount * cached);
                    metrics.cachedOperations++;
                } else {
                    // Would be calculated
                    metrics.uncachedOperations++;
                }
            }
        }
        
        return results;
    }
    
    // ==================== MEMORY MANAGEMENT ====================
    
    /**
     * Get current memory usage
     */
    public MemoryUsage getMemoryUsage() {
        Runtime runtime = Runtime.getRuntime();
        return new MemoryUsage(
            runtime.totalMemory() - runtime.freeMemory(),
            runtime.totalMemory(),
            runtime.maxMemory()
        );
    }
    
    /**
     * Force garbage collection jika memory low
     */
    public void optimizeMemory() {
        MemoryUsage current = getMemoryUsage();
        double utilization = current.getUsedPercent();
        
        if (utilization > 85.0) {
            System.out.println("[Performance] Memory usage high (" + String.format("%.1f", utilization) + "%), clearing caches...");
            clearAllCaches();
            System.gc();
        }
    }
    
    // ==================== STATISTICS ====================
    
    /**
     * Get cache statistics
     */
    public CacheStatistics getCacheStatistics() {
        return cacheStats;
    }
    
    /**
     * Get performance metrics
     */
    public PerformanceMetrics getMetrics() {
        return metrics;
    }
    
    /**
     * Print performance report
     */
    public void printPerformanceReport() {
        System.out.println("\n========== Performance Report ==========");
        System.out.println("\nCache Statistics:");
        System.out.println("  Conversion Cache Hits: " + cacheStats.conversionHits);
        System.out.println("  Conversion Cache Writes: " + cacheStats.conversionWrites);
        System.out.println("  Status Cache Hits: " + cacheStats.statusHits);
        System.out.println("  Status Cache Writes: " + cacheStats.statusWrites);
        System.out.println("  Data Cache Hits: " + cacheStats.dataHits);
        System.out.println("  Data Cache Writes: " + cacheStats.dataWrites);
        
        double conversionHitRate = cacheStats.getConversionHitRate();
        System.out.println("  Conversion Hit Rate: " + String.format("%.1f%%", conversionHitRate));
        
        System.out.println("\nAsync Processing:");
        System.out.println("  Total Tasks: " + metrics.totalAsyncTasks);
        System.out.println("  Rejected Tasks: " + metrics.rejectedTasks);
        System.out.println("  Avg Task Duration: " + 
            String.format("%.2f", metrics.getAverageTaskDuration()) + "ms");
        
        System.out.println("\nOperations:");
        System.out.println("  Cached Operations: " + metrics.cachedOperations);
        System.out.println("  Uncached Operations: " + metrics.uncachedOperations);
        System.out.println("  Cache Hit Rate: " + 
            String.format("%.1f%%", metrics.getCacheHitRate()) + "%");
        
        System.out.println("\nMemory Usage:");
        MemoryUsage usage = getMemoryUsage();
        System.out.println("  Used: " + String.format("%.1f", usage.getUsedMB()) + "MB");
        System.out.println("  Total: " + String.format("%.1f", usage.getTotalMB()) + "MB");
        System.out.println("  Max: " + String.format("%.1f", usage.getMaxMB()) + "MB");
        System.out.println("  Utilization: " + String.format("%.1f%%", usage.getUsedPercent()));
        
        System.out.println("=========================================\n");
    }
    
    // ==================== SINGLETON ====================
    
    public static PerformanceOptimizer getInstance() {
        return INSTANCE;
    }
    
    public void shutdown() {
        asyncExecutor.shutdown();
        try {
            if (!asyncExecutor.awaitTermination(5, TimeUnit.SECONDS)) {
                asyncExecutor.shutdownNow();
            }
        } catch (InterruptedException e) {
            asyncExecutor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
    
    // ==================== INNER CLASSES ====================
    
    /**
     * Generic object pool untuk reuse objects
     */
    public static class ObjectPool<T> {
        private Queue<T> pool;
        private java.util.function.Supplier<T> factory;
        private int maxSize;
        
        public ObjectPool(java.util.function.Supplier<T> factory, int maxSize) {
            this.factory = factory;
            this.maxSize = maxSize;
            this.pool = new ConcurrentLinkedQueue<>();
            
            // Pre-populate pool
            for (int i = 0; i < maxSize / 2; i++) {
                pool.offer(factory.get());
            }
        }
        
        public T acquire() {
            T object = pool.poll();
            if (object == null) {
                object = factory.get();
            }
            return object;
        }
        
        public void release(T object) {
            if (pool.size() < maxSize) {
                pool.offer(object);
            }
        }
        
        public int getPoolSize() {
            return pool.size();
        }
    }
    
    /**
     * LRU Cache implementation
     */
    public static class LRUCache<K, V> extends LinkedHashMap<K, V> {
        private int maxSize;
        
        public LRUCache(int maxSize) {
            super(maxSize, 0.75f, true);
            this.maxSize = maxSize;
        }
        
        @Override
        protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
            return size() > maxSize;
        }
    }
    
    /**
     * Cache statistics
     */
    public static class CacheStatistics {
        public long conversionHits = 0;
        public long conversionWrites = 0;
        public long statusHits = 0;
        public long statusWrites = 0;
        public long dataHits = 0;
        public long dataWrites = 0;
        
        public double getConversionHitRate() {
            long total = conversionHits + conversionWrites;
            return total > 0 ? (100.0 * conversionHits) / total : 0;
        }
    }
    
    /**
     * Performance metrics
     */
    public static class PerformanceMetrics {
        public long totalAsyncTasks = 0;
        public long rejectedTasks = 0;
        public long cachedOperations = 0;
        public long uncachedOperations = 0;
        public Queue<Double> asyncTaskDuration = new ConcurrentLinkedQueue<>();
        
        public double getAverageTaskDuration() {
            if (asyncTaskDuration.isEmpty()) return 0;
            return asyncTaskDuration.stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0);
        }
        
        public double getCacheHitRate() {
            long total = cachedOperations + uncachedOperations;
            return total > 0 ? (100.0 * cachedOperations) / total : 0;
        }
    }
    
    /**
     * Memory usage information
     */
    public static class MemoryUsage {
        public long used;
        public long total;
        public long max;
        
        public MemoryUsage(long used, long total, long max) {
            this.used = used;
            this.total = total;
            this.max = max;
        }
        
        public double getUsedMB() { return used / (1024.0 * 1024.0); }
        public double getTotalMB() { return total / (1024.0 * 1024.0); }
        public double getMaxMB() { return max / (1024.0 * 1024.0); }
        public double getUsedPercent() { return (100.0 * used) / max; }
    }
    
    /**
     * Integration event dla pooling
     */
    public static class ModIntegrationEvent {
        public String eventType;
        public long timestamp;
        
        public void reset() {
            eventType = null;
            timestamp = 0;
        }
    }
    
    /**
     * Conversion request dla pooling
     */
    public static class ConversionRequest {
        public String modId;
        public double faithAmount;
        public long timestamp;
        
        public void reset() {
            modId = null;
            faithAmount = 0;
            timestamp = 0;
        }
    }
    
    /**
     * Synergy calculation dla pooling
     */
    public static class SynergyCalculation {
        public double multiplier = 1.0;
        public double faithCost = 0.0;
        public List<String> activeSynergies = new ArrayList<>();
        
        public void reset() {
            multiplier = 1.0;
            faithCost = 0.0;
            activeSynergies.clear();
        }
    }
}

/**
 * Performance monitoring middleware
 */
class PerformanceMonitor {
    
    private static final PerformanceMonitor INSTANCE = new PerformanceMonitor();
    
    private Map<String, Long> operationTimes = new ConcurrentHashMap<>();
    private Map<String, Integer> operationCounts = new ConcurrentHashMap<>();
    
    public void recordOperation(String operation, long durationMs) {
        operationTimes.put(operation, durationMs);
        operationCounts.merge(operation, 1, Integer::sum);
    }
    
    public double getAverageOperationTime(String operation) {
        int count = operationCounts.getOrDefault(operation, 1);
        long totalTime = operationTimes.getOrDefault(operation, 0);
        return (double) totalTime / count;
    }
    
    public void printOperationStats() {
        System.out.println("\n========== Operation Statistics ==========");
        for (String operation : operationTimes.keySet()) {
            int count = operationCounts.get(operation);
            long totalTime = operationTimes.get(operation);
            double avgTime = (double) totalTime / count;
            System.out.println(String.format("%s: %d calls, %.2fms avg", operation, count, avgTime));
        }
        System.out.println("==========================================\n");
    }
    
    public static PerformanceMonitor getInstance() {
        return INSTANCE;
    }
}
