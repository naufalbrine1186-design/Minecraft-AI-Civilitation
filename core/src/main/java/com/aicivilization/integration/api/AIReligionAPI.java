package com.aicivilization.integration.api;

import java.util.*;

/**
 * AI Civilization Religion API
 * Memungkinkan mod lain untuk terintegrasi dengan sistem agama
 * 
 * Usage untuk modder lain:
 * // Register custom religion
 * AIReligionAPI.registerReligion(myCustomReligion);
 * 
 * // Hook faith system
 * AIReligionAPI.addFaithConsumer(modId, myFaithConsumer);
 * 
 * // Use divine powers
 * AIReligionAPI.registerDivinePower(myDivinePower);
 */
public interface AIReligionAPI {
    
    /**
     * Register custom religion dari mod lain
     */
    void registerReligion(IReligion religion);
    
    /**
     * Unregister religion
     */
    void unregisterReligion(String religionId);
    
    /**
     * Get religion by ID
     */
    IReligion getReligion(String religionId);
    
    /**
     * Get all registered religions
     */
    Collection<IReligion> getAllReligions();
    
    /**
     * Add faith consumer (sistem yang consume faith)
     */
    void addFaithConsumer(String modId, IFaithConsumer consumer);
    
    /**
     * Register divine power yang dapat digunakan
     */
    void registerDivinePower(IDivinePower power);
    
    /**
     * Register afterlife dimension
     */
    void registerAfterlifeDimension(String modId, IAfterlifeDimension dimension);
    
    /**
     * Get faith from entity
     */
    double getFaith(Object entity);
    
    /**
     * Set faith for entity
     */
    void setFaith(Object entity, double faith);
    
    /**
     * Add faith to entity
     */
    void addFaith(Object entity, double amount);
    
    /**
     * Check if entity has religion
     */
    boolean hasReligion(Object entity);
    
    /**
     * Get entity's religion
     */
    IReligion getEntityReligion(Object entity);
    
    /**
     * Register custom deity
     */
    void registerDeity(IDeity deity);
    
    /**
     * Get event bus for mod integration events
     */
    IIntegrationEventBus getEventBus();
    
    /**
     * Get singleton instance
     */
    static AIReligionAPI getInstance() {
        return AIReligionAPIImpl.INSTANCE;
    }
    
    // ==================== INTERFACES ====================
    
    /**
     * Interface untuk custom religion
     */
    interface IReligion {
        String getReligionId();
        String getReligionName();
        String getDescription();
        IDeity getMainDeity();
        List<IDeity> getSecondaryDeities();
        List<IDoctrine> getDoctrines();
        Map<String, IRitual> getRituals();
        int getFollowerCount();
        void addFollower(Object entity);
        void removeFollower(Object entity);
        double getFaithMultiplier();
        String getAlignment(); // GOOD, NEUTRAL, EVIL
        Set<String> getIncompatibleReligions();
    }
    
    /**
     * Interface untuk deity
     */
    interface IDeity {
        String getDeityId();
        String getDeityName();
        String getDescription();
        List<String> getDomains();
        String getAlignment();
        IDeity.PortrayalStyle getPortrayalStyle();
        Map<String, Object> getProperties();
        
        enum PortrayalStyle {
            MONOTHEISTIC, POLYTHEISTIC, PANTHEISTIC, DUALISTIC, ANIMISTIC
        }
    }
    
    /**
     * Interface untuk doctrine/ajaran
     */
    interface IDoctrine {
        String getDoctrineName();
        String getDescription();
        double getFaithBonus();
        List<String> getConflictingDoctrines();
    }
    
    /**
     * Interface untuk ritual custom
     */
    interface IRitual {
        String getRitualId();
        String getRitualName();
        String getDescription();
        int getDurationTicks();
        double getFaithCost();
        double getFaithGain();
        void execute(Object entity);
        boolean canExecute(Object entity);
    }
    
    /**
     * Interface untuk faith consumer (sistem yang gunakan faith)
     */
    interface IFaithConsumer {
        String getConsumerId();
        String getConsumerName();
        void consumeFaith(Object entity, double amount);
        boolean canConsume(Object entity, double amount);
        double getMaxConsumption();
    }
    
    /**
     * Interface untuk divine power/miracle
     */
    interface IDivinePower {
        String getPowerId();
        String getPowerName();
        String getDescription();
        double getFaithCost();
        void execute(Object caster, Object target);
        boolean canCast(Object caster);
        int getCooldownTicks();
    }
    
    /**
     * Interface untuk afterlife dimension
     */
    interface IAfterlifeDimension {
        String getDimensionId();
        String getDimensionName();
        String getType(); // HEAVEN, HELL, PURGATORY, OTHER
        boolean canAccess(Object entity);
        void teleport(Object entity);
        double getFaithRequired();
    }
    
    /**
     * Event bus untuk integration events
     */
    interface IIntegrationEventBus {
        void subscribe(String eventType, IEventListener listener);
        void post(String eventType, IIntegrationEvent event);
    }
    
    /**
     * Base event untuk integration
     */
    interface IIntegrationEvent {
        String getEventType();
        long getTimestamp();
    }
    
    /**
     * Event listener
     */
    interface IEventListener {
        void onEvent(IIntegrationEvent event);
    }
    
    // ==================== SPECIFIC EVENTS ====================
    
    /**
     * Event saat faith berubah
     */
    interface FaithChangedEvent extends IIntegrationEvent {
        Object getEntity();
        double getOldFaith();
        double getNewFaith();
        String getReligion();
    }
    
    /**
     * Event saat miracle dijalankan
     */
    interface MiracleEvent extends IIntegrationEvent {
        String getMiracleType();
        Object getCaster();
        Object getTarget();
        double getFaithCost();
    }
    
    /**
     * Event saat entity masuk afterlife
     */
    interface AfterlifeAccessEvent extends IIntegrationEvent {
        String getDimensionId();
        Object getEntity();
        String getAccessMethod();
    }
    
    /**
     * Event saat religion conversion
     */
    interface ReligionConversionEvent extends IIntegrationEvent {
        Object getEntity();
        String getOldReligion();
        String getNewReligion();
    }
    
    /**
     * Event saat ritual selesai
     */
    interface RitualCompleteEvent extends IIntegrationEvent {
        String getRitualId();
        Object getEntity();
        double getFaithGained();
    }
}

/**
 * Implementation dari AIReligionAPI
 */
class AIReligionAPIImpl implements AIReligionAPI {
    
    static final AIReligionAPI INSTANCE = new AIReligionAPIImpl();
    
    private Map<String, IReligion> religions;
    private Map<String, IFaithConsumer> faithConsumers;
    private Map<String, IDivinePower> divinePowers;
    private Map<String, IAfterlifeDimension> afterlifeDimensions;
    private Map<String, IDeity> deities;
    private IIntegrationEventBus eventBus;
    
    private AIReligionAPIImpl() {
        this.religions = new HashMap<>();
        this.faithConsumers = new HashMap<>();
        this.divinePowers = new HashMap<>();
        this.afterlifeDimensions = new HashMap<>();
        this.deities = new HashMap<>();
        this.eventBus = new IntegrationEventBusImpl();
    }
    
    @Override
    public void registerReligion(IReligion religion) {
        religions.put(religion.getReligionId(), religion);
        System.out.println("[AIReligion API] Registered religion: " + religion.getReligionName());
    }
    
    @Override
    public void unregisterReligion(String religionId) {
        religions.remove(religionId);
    }
    
    @Override
    public IReligion getReligion(String religionId) {
        return religions.get(religionId);
    }
    
    @Override
    public Collection<IReligion> getAllReligions() {
        return new ArrayList<>(religions.values());
    }
    
    @Override
    public void addFaithConsumer(String modId, IFaithConsumer consumer) {
        faithConsumers.put(modId, consumer);
        System.out.println("[AIReligion API] Registered faith consumer: " + consumer.getConsumerName());
    }
    
    @Override
    public void registerDivinePower(IDivinePower power) {
        divinePowers.put(power.getPowerId(), power);
        System.out.println("[AIReligion API] Registered divine power: " + power.getPowerName());
    }
    
    @Override
    public void registerAfterlifeDimension(String modId, IAfterlifeDimension dimension) {
        afterlifeDimensions.put(dimension.getDimensionId(), dimension);
        System.out.println("[AIReligion API] Registered afterlife dimension: " + dimension.getDimensionName());
    }
    
    @Override
    public double getFaith(Object entity) {
        // Implementation akan mengakses villager faith
        return 0.0;
    }
    
    @Override
    public void setFaith(Object entity, double faith) {
        // Implementation akan set villager faith
    }
    
    @Override
    public void addFaith(Object entity, double amount) {
        double currentFaith = getFaith(entity);
        setFaith(entity, Math.min(100, currentFaith + amount));
    }
    
    @Override
    public boolean hasReligion(Object entity) {
        return false;
    }
    
    @Override
    public IReligion getEntityReligion(Object entity) {
        return null;
    }
    
    @Override
    public void registerDeity(IDeity deity) {
        deities.put(deity.getDeityId(), deity);
        System.out.println("[AIReligion API] Registered deity: " + deity.getDeityName());
    }
    
    @Override
    public IIntegrationEventBus getEventBus() {
        return eventBus;
    }
    
    /**
     * Internal event bus implementation
     */
    private static class IntegrationEventBusImpl implements IIntegrationEventBus {
        private Map<String, List<IEventListener>> listeners = new HashMap<>();
        
        @Override
        public void subscribe(String eventType, IEventListener listener) {
            listeners.computeIfAbsent(eventType, k -> new ArrayList<>()).add(listener);
        }
        
        @Override
        public void post(String eventType, IIntegrationEvent event) {
            List<IEventListener> eventListeners = listeners.get(eventType);
            if (eventListeners != null) {
                eventListeners.forEach(listener -> listener.onEvent(event));
            }
        }
    }
}

// ==================== EXAMPLE CUSTOM IMPLEMENTATIONS ====================

/**
 * Contoh: Custom Religion dari Mod Lain
 */
class ExampleCustomReligion implements AIReligionAPI.IReligion {
    
    private String religionId;
    private String religionName;
    private Set<Object> followers;
    
    public ExampleCustomReligion(String id, String name) {
        this.religionId = id;
        this.religionName = name;
        this.followers = new HashSet<>();
    }
    
    @Override
    public String getReligionId() { return religionId; }
    
    @Override
    public String getReligionName() { return religionName; }
    
    @Override
    public String getDescription() { return "Custom religion from external mod"; }
    
    @Override
    public AIReligionAPI.IDeity getMainDeity() { return null; }
    
    @Override
    public List<AIReligionAPI.IDeity> getSecondaryDeities() { return new ArrayList<>(); }
    
    @Override
    public List<AIReligionAPI.IDoctrine> getDoctrines() { return new ArrayList<>(); }
    
    @Override
    public Map<String, AIReligionAPI.IRitual> getRituals() { return new HashMap<>(); }
    
    @Override
    public int getFollowerCount() { return followers.size(); }
    
    @Override
    public void addFollower(Object entity) { followers.add(entity); }
    
    @Override
    public void removeFollower(Object entity) { followers.remove(entity); }
    
    @Override
    public double getFaithMultiplier() { return 1.0; }
    
    @Override
    public String getAlignment() { return "NEUTRAL"; }
    
    @Override
    public Set<String> getIncompatibleReligions() { return new HashSet<>(); }
}

/**
 * Contoh: Custom Deity
 */
class ExampleCustomDeity implements AIReligionAPI.IDeity {
    
    private String deityId;
    private String deityName;
    private List<String> domains;
    
    public ExampleCustomDeity(String id, String name) {
        this.deityId = id;
        this.deityName = name;
        this.domains = new ArrayList<>();
    }
    
    @Override
    public String getDeityId() { return deityId; }
    
    @Override
    public String getDeityName() { return deityName; }
    
    @Override
    public String getDescription() { return "Custom deity"; }
    
    @Override
    public List<String> getDomains() { return domains; }
    
    @Override
    public String getAlignment() { return "GOOD"; }
    
    @Override
    public PortrayalStyle getPortrayalStyle() { return PortrayalStyle.MONOTHEISTIC; }
    
    @Override
    public Map<String, Object> getProperties() { return new HashMap<>(); }
}

/**
 * Contoh: Custom Faith Consumer
 */
class ExampleFaithConsumer implements AIReligionAPI.IFaithConsumer {
    
    private String consumerId;
    private String consumerName;
    private double maxConsumption;
    
    public ExampleFaithConsumer(String id, String name) {
        this.consumerId = id;
        this.consumerName = name;
        this.maxConsumption = 50.0;
    }
    
    @Override
    public String getConsumerId() { return consumerId; }
    
    @Override
    public String getConsumerName() { return consumerName; }
    
    @Override
    public void consumeFaith(Object entity, double amount) {
        System.out.println("Consuming " + amount + " faith");
    }
    
    @Override
    public boolean canConsume(Object entity, double amount) {
        return amount <= maxConsumption;
    }
    
    @Override
    public double getMaxConsumption() { return maxConsumption; }
}

/**
 * Contoh: Custom Divine Power
 */
class ExampleDivinePower implements AIReligionAPI.IDivinePower {
    
    private String powerId;
    private String powerName;
    private double faithCost;
    
    public ExampleDivinePower(String id, String name, double cost) {
        this.powerId = id;
        this.powerName = name;
        this.faithCost = cost;
    }
    
    @Override
    public String getPowerId() { return powerId; }
    
    @Override
    public String getPowerName() { return powerName; }
    
    @Override
    public String getDescription() { return "Custom divine power"; }
    
    @Override
    public double getFaithCost() { return faithCost; }
    
    @Override
    public void execute(Object caster, Object target) {
        System.out.println("Executing divine power!");
    }
    
    @Override
    public boolean canCast(Object caster) { return true; }
    
    @Override
    public int getCooldownTicks() { return 200; }
}

/**
 * Contoh: Custom Afterlife Dimension
 */
class ExampleAfterlifeDimension implements AIReligionAPI.IAfterlifeDimension {
    
    private String dimensionId;
    private String dimensionName;
    private String type;
    private double faithRequired;
    
    public ExampleAfterlifeDimension(String id, String name, String type) {
        this.dimensionId = id;
        this.dimensionName = name;
        this.type = type;
        this.faithRequired = 50.0;
    }
    
    @Override
    public String getDimensionId() { return dimensionId; }
    
    @Override
    public String getDimensionName() { return dimensionName; }
    
    @Override
    public String getType() { return type; }
    
    @Override
    public boolean canAccess(Object entity) {
        // Check faith requirement
        return true;
    }
    
    @Override
    public void teleport(Object entity) {
        System.out.println("Teleporting to " + dimensionName);
    }
    
    @Override
    public double getFaithRequired() { return faithRequired; }
}
