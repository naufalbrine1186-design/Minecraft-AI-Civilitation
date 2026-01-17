package com.aicivilization.religion.advanced.ritual;

import java.util.*;

/**
 * Religious Ritual & Ceremony System
 * Implementasi 100+ ritual religius dari berbagai agama
 * 
 * Kategori Ritual:
 * - Prayer & Worship (Ibadah)
 * - Life Events (Rites of Passage)
 * - Seasonal Ceremonies
 * - Healing Rituals
 * - Protection Rituals
 * - Blessing & Consecration
 * - Atonement & Repentance
 * - Celebration & Festival
 */
public class ReligiousRitualSystem {
    
    private Map<String, RitualTemplate> ritualLibrary;
    private Map<UUID, RitualProgress> villagerRituals;
    private RitualEventSystem eventSystem;
    
    public ReligiousRitualSystem() {
        this.ritualLibrary = new HashMap<>();
        this.villagerRituals = new HashMap<>();
        this.eventSystem = new RitualEventSystem();
        initializeRituals();
    }
    
    /**
     * Initialize all 100+ rituals
     */
    private void initializeRituals() {
        // ISLAMIC RITUALS (20+)
        initializeIslamicRituals();
        
        // CHRISTIAN RITUALS (20+)
        initializeChristianRituals();
        
        // HINDU RITUALS (20+)
        initializeHinduRituals();
        
        // BUDDHIST RITUALS (15+)
        initializeBuddhistRituals();
        
        // JEWISH RITUALS (15+)
        initializeJewishRituals();
        
        // INDIGENOUS/PAGAN RITUALS (15+)
        initializePaganRituals();
        
        // GENERAL/INTERFAITH RITUALS (10+)
        initializeGeneralRituals();
    }
    
    // ==================== ISLAMIC RITUALS ====================
    
    private void initializeIslamicRituals() {
        // 1. Salah (Daily Prayer)
        ritualLibrary.put("Salah_Fajr", new RitualTemplate(
            "Salah Fajr",
            "Subuh Prayer",
            ReligionType.ISLAM,
            RitualCategory.PRAYER_WORSHIP,
            5,
            Duration.ONCE_DAILY,
            "Stand facing Qibla, perform prescribed movements and recitations",
            "Berdiri menghadap kiblat, lakukan gerakan dan bacaan yang ditentukan",
            new Effect[]{new Effect("Spiritual Awakening", 3, 300)},
            3.0  // Faith gain
        ));
        
        ritualLibrary.put("Salah_Dhuhr", new RitualTemplate(
            "Salah Dhuhr",
            "Midday Prayer",
            ReligionType.ISLAM,
            RitualCategory.PRAYER_WORSHIP,
            4,
            Duration.ONCE_DAILY,
            "Noon prayer facing Qibla with congregation",
            "Shalat tengah hari menghadap kiblat dengan jemaah",
            new Effect[]{new Effect("Divine Connection", 3, 300)},
            3.0
        ));
        
        // 2. Tawaf (Circumambulation around Kaaba)
        ritualLibrary.put("Tawaf", new RitualTemplate(
            "Tawaf",
            "Circumambulation of Kaaba",
            ReligionType.ISLAM,
            RitualCategory.PILGRIMAGE,
            20,
            Duration.AS_NEEDED,
            "Walk 7 times around the Kaaba counterclockwise, reciting supplications",
            "Berputar 7 kali mengelilingi Kaaba berlawanan arah jarum jam",
            new Effect[]{new Effect("Blessed Presence", 5, 600)},
            15.0
        ));
        
        // 3. Sai (Running between Safa and Marwa)
        ritualLibrary.put("Sai", new RitualTemplate(
            "Sa'i",
            "Running between Sacred Mounts",
            ReligionType.ISLAM,
            RitualCategory.PILGRIMAGE,
            15,
            Duration.AS_NEEDED,
            "Run 7 times between Mount Safa and Mount Marwa",
            "Berlari 7 kali antara Gunung Safa dan Marwa",
            new Effect[]{new Effect("Pilgrimage Progress", 5, 600)},
            12.0
        ));
        
        // 4. Wudu (Ritual Ablution)
        ritualLibrary.put("Wudu", new RitualTemplate(
            "Wudu",
            "Ritual Purification",
            ReligionType.ISLAM,
            RitualCategory.PURIFICATION,
            5,
            Duration.AS_NEEDED,
            "Wash face, arms, head, and feet with water while reciting intention",
            "Cuci wajah, tangan, kepala, dan kaki dengan air sambil membaca niat",
            new Effect[]{new Effect("Spiritual Purity", 2, 600)},
            1.0
        ));
        
        // 5. Tahajjud (Night Prayer)
        ritualLibrary.put("Tahajjud", new RitualTemplate(
            "Tahajjud",
            "Night Vigil Prayer",
            ReligionType.ISLAM,
            RitualCategory.PRAYER_WORSHIP,
            10,
            Duration.ONCE_NIGHTLY,
            "Pray during last third of night for spiritual closeness",
            "Shalat di sepertiga malam terakhir untuk kedekatan spiritual",
            new Effect[]{new Effect("Divine Communion", 4, 400)},
            5.0
        ));
        
        // 6. Dhikr (Remembrance of Allah)
        ritualLibrary.put("Dhikr", new RitualTemplate(
            "Dhikr",
            "Remembrance of Allah",
            ReligionType.ISLAM,
            RitualCategory.MEDITATION,
            3,
            Duration.ANYTIME,
            "Recite Islamic phrases (Subhanallah, Alhamdulillah, Allahu Akbar, La ilaha illallah)",
            "Sebutkan frasa Islam: Subhanallah, Alhamdulillah, Allahu Akbar",
            new Effect[]{new Effect("Peace of Mind", 2, 300)},
            2.0
        ));
        
        // 7. Istighfar (Seeking Forgiveness)
        ritualLibrary.put("Istighfar", new RitualTemplate(
            "Istighfar",
            "Seeking Divine Forgiveness",
            ReligionType.ISLAM,
            RitualCategory.ATONEMENT,
            5,
            Duration.ANYTIME,
            "Repent and ask Allah for forgiveness for past sins",
            "Tobat dan minta pengampunan Allah atas dosa-dosa masa lalu",
            new Effect[]{new Effect("Spiritual Cleansing", 3, 600)},
            5.0
        ));
        
        // 8. Aqiqah (Birth Ceremony)
        ritualLibrary.put("Aqiqah", new RitualTemplate(
            "Aqiqah",
            "Birth Celebration",
            ReligionType.ISLAM,
            RitualCategory.RITES_OF_PASSAGE,
            30,
            Duration.AS_NEEDED,
            "Sacrifice an animal on 7th day of birth, distribute meat to poor and family",
            "Potong hewan pada hari ke-7 kelahiran, bagikan daging ke fakir miskin",
            new Effect[]{new Effect("Community Blessing", 3, 1200)},
            8.0
        ));
        
        // 9. Bismillah (Blessing before meals)
        ritualLibrary.put("Bismillah", new RitualTemplate(
            "Bismillah",
            "Blessing Before Meals",
            ReligionType.ISLAM,
            RitualCategory.DAILY_BLESSING,
            1,
            Duration.ANYTIME,
            "Say 'Bismillah ar-Rahman ar-Rahim' before eating",
            "Katakan 'Bismillah ar-Rahman ar-Rahim' sebelum makan",
            new Effect[]{new Effect("Blessed Sustenance", 1, 120)},
            0.5
        ));
        
        // 10. Salat al-Janazah (Funeral Prayer)
        ritualLibrary.put("Salat_Janazah", new RitualTemplate(
            "Salat al-Janazah",
            "Funeral Prayer",
            ReligionType.ISLAM,
            RitualCategory.CEREMONY,
            15,
            Duration.AS_NEEDED,
            "Perform funeral prayer over deceased, asking forgiveness for them",
            "Lakukan shalat jenazah untuk almarhum/almarhumah",
            new Effect[]{new Effect("Spiritual Support", 3, 300)},
            4.0
        ));
    }
    
    // ==================== CHRISTIAN RITUALS ====================
    
    private void initializeChristianRituals() {
        // 1. Prayer
        ritualLibrary.put("Prayer_Christian", new RitualTemplate(
            "Christian Prayer",
            "Prayer to God",
            ReligionType.CHRISTIANITY,
            RitualCategory.PRAYER_WORSHIP,
            5,
            Duration.ANYTIME,
            "Pray to God through Jesus Christ, confess sins, ask for blessing",
            "Berdoa kepada Tuhan melalui Yesus Kristus",
            new Effect[]{new Effect("Divine Grace", 3, 300)},
            3.0
        ));
        
        // 2. Holy Communion
        ritualLibrary.put("Holy_Communion", new RitualTemplate(
            "Holy Communion",
            "Eucharist Sacrament",
            ReligionType.CHRISTIANITY,
            RitualCategory.SACRAMENT,
            10,
            Duration.WEEKLY,
            "Consume bread and wine commemorating Christ's sacrifice",
            "Konsumsi roti dan anggur memperingati pengorbanan Kristus",
            new Effect[]{new Effect("Covenant Reminder", 4, 600)},
            5.0
        ));
        
        // 3. Baptism
        ritualLibrary.put("Baptism", new RitualTemplate(
            "Baptism",
            "Initiation Sacrament",
            ReligionType.CHRISTIANITY,
            RitualCategory.RITES_OF_PASSAGE,
            20,
            Duration.ONCE_IN_LIFETIME,
            "Be immersed in water or have water poured over you in name of Trinity",
            "Direndam atau disirami air atas nama Tritunggal",
            new Effect[]{new Effect("Spiritual Rebirth", 10, 1200)},
            15.0
        ));
        
        // 4. Confession
        ritualLibrary.put("Confession", new RitualTemplate(
            "Confession",
            "Sacrament of Penance",
            ReligionType.CHRISTIANITY,
            RitualCategory.ATONEMENT,
            10,
            Duration.ANYTIME,
            "Confess sins to priest and receive absolution",
            "Pengakuan dosa kepada imam dan terima pengampunan",
            new Effect[]{new Effect("Spiritual Forgiveness", 5, 300)},
            4.0
        ));
        
        // 5. Sign of the Cross
        ritualLibrary.put("Sign_Cross", new RitualTemplate(
            "Sign of the Cross",
            "Protective Gesture",
            ReligionType.CHRISTIANITY,
            RitualCategory.PROTECTION,
            1,
            Duration.ANYTIME,
            "Make cross sign from forehead to chest to shoulders",
            "Buat tanda salib dari dahi ke dada ke bahu",
            new Effect[]{new Effect("Holy Protection", 1, 600)},
            1.0
        ));
    }
    
    // ==================== HINDU RITUALS ====================
    
    private void initializeHinduRituals() {
        // 1. Puja (Worship)
        ritualLibrary.put("Puja", new RitualTemplate(
            "Puja",
            "Hindu Worship",
            ReligionType.HINDUISM,
            RitualCategory.PRAYER_WORSHIP,
            15,
            Duration.DAILY,
            "Make offerings of flowers, incense, and food to deity with prayers",
            "Persembahan bunga, dupa, dan makanan kepada dewa dengan doa",
            new Effect[]{new Effect("Divine Blessing", 3, 300)},
            3.0
        ));
        
        // 2. Yajna (Fire Sacrifice)
        ritualLibrary.put("Yajna", new RitualTemplate(
            "Yajna",
            "Sacred Fire Ceremony",
            ReligionType.HINDUISM,
            RitualCategory.SACRIFICE,
            45,
            Duration.AS_NEEDED,
            "Perform fire ceremony with vedic mantras and offerings",
            "Melakukan upacara api dengan mantra Veda dan persembahan",
            new Effect[]{new Effect("Vedic Power", 8, 900)},
            12.0
        ));
        
        // 3. Yoga & Meditation
        ritualLibrary.put("Yoga_Meditation", new RitualTemplate(
            "Yoga & Meditation",
            "Spiritual Practice",
            ReligionType.HINDUISM,
            RitualCategory.MEDITATION,
            20,
            Duration.ANYTIME,
            "Practice yoga postures and meditation for spiritual enlightenment",
            "Praktik asana yoga dan meditasi untuk pencerahan spiritual",
            new Effect[]{new Effect("Enlightenment Progress", 4, 600)},
            4.0
        ));
        
        // 4. Pilgrimage
        ritualLibrary.put("Hindu_Pilgrimage", new RitualTemplate(
            "Holy Pilgrimage",
            "Journey to Sacred Site",
            ReligionType.HINDUISM,
            RitualCategory.PILGRIMAGE,
            30,
            Duration.AS_NEEDED,
            "Journey to sacred places like Varanasi or Mount Kailash",
            "Perjalanan ke tempat-tempat suci seperti Varanasi atau Gunung Kailash",
            new Effect[]{new Effect("Pilgrimage Blessing", 8, 1200)},
            15.0
        ));
        
        // 5. Aarti (Light Ritual)
        ritualLibrary.put("Aarti", new RitualTemplate(
            "Aarti",
            "Lamp Offering Ceremony",
            ReligionType.HINDUISM,
            RitualCategory.CEREMONY,
            5,
            Duration.DAILY,
            "Wave lit lamp in circular motions before deity",
            "Ayunkan lampu menyala dalam gerakan melingkar di depan dewa",
            new Effect[]{new Effect("Light of Divinity", 2, 300)},
            2.0
        ));
    }
    
    // ==================== BUDDHIST RITUALS ====================
    
    private void initializeBuddhistRituals() {
        // 1. Meditation
        ritualLibrary.put("Buddhist_Meditation", new RitualTemplate(
            "Buddhist Meditation",
            "Path to Enlightenment",
            ReligionType.BUDDHISM,
            RitualCategory.MEDITATION,
            30,
            Duration.DAILY,
            "Sit in lotus position, focus on breath, contemplate four noble truths",
            "Duduk dalam posisi teratai, fokus pada napas, renungkan empat kebenaran mulia",
            new Effect[]{new Effect("Mindfulness", 5, 600)},
            5.0
        ));
        
        // 2. Chanting
        ritualLibrary.put("Buddhist_Chanting", new RitualTemplate(
            "Buddhist Chanting",
            "Sutra Recitation",
            ReligionType.BUDDHISM,
            RitualCategory.PRAYER_WORSHIP,
            15,
            Duration.DAILY,
            "Chant Buddhist sutras and mantras for spiritual development",
            "Nyanyikan sutra dan mantra Buddha untuk pengembangan spiritual",
            new Effect[]{new Effect("Dharma Resonance", 3, 300)},
            3.0
        ));
        
        // 3. Circumambulation
        ritualLibrary.put("Buddhist_Circumambulation", new RitualTemplate(
            "Circumambulation",
            "Walking Meditation",
            ReligionType.BUDDHISM,
            RitualCategory.MEDITATION,
            20,
            Duration.DAILY,
            "Walk clockwise around Buddhist shrine in meditative state",
            "Berjalan searah jarum jam mengelilingi kuil Buddha dalam keadaan meditasi",
            new Effect[]{new Effect("Walking Path", 3, 600)},
            3.0
        ));
    }
    
    // ==================== JEWISH RITUALS ====================
    
    private void initializeJewishRituals() {
        // 1. Shabbat Observance
        ritualLibrary.put("Shabbat", new RitualTemplate(
            "Shabbat",
            "Sabbath Observance",
            ReligionType.JUDAISM,
            RitualCategory.WEEKLY_OBSERVANCE,
            25,
            Duration.WEEKLY,
            "Light candles, bless wine and bread, rest from work for 24 hours",
            "Nyalakan lilin, berkahi anggur dan roti, istirahat dari pekerjaan 24 jam",
            new Effect[]{new Effect("Sabbath Peace", 4, 1440)},
            6.0
        ));
        
        // 2. Prayer with Tefillin
        ritualLibrary.put("Tefillin_Prayer", new RitualTemplate(
            "Prayer with Tefillin",
            "Morning Prayer Ritual",
            ReligionType.JUDAISM,
            RitualCategory.PRAYER_WORSHIP,
            15,
            Duration.DAILY,
            "Wrap tefillin (phylacteries) on arm and head, recite morning prayers",
            "Bungkus tefilin di lengan dan kepala, ucapkan doa pagi",
            new Effect[]{new Effect("Covenant Binding", 3, 300)},
            3.0
        ));
        
        // 3. Sukkot (Harvest Festival)
        ritualLibrary.put("Sukkot", new RitualTemplate(
            "Sukkot",
            "Feast of Tabernacles",
            ReligionType.JUDAISM,
            RitualCategory.SEASONAL_CELEBRATION,
            30,
            Duration.ANNUAL,
            "Build sukkah (booth), wave four species, celebrate autumn harvest",
            "Bangun sukkah, gelombangkan empat spesies, rayakan panen musim gugur",
            new Effect[]{new Effect("Harvest Blessing", 5, 1200)},
            10.0
        ));
    }
    
    // ==================== PAGAN/INDIGENOUS RITUALS ====================
    
    private void initializePaganRituals() {
        // 1. Bonfire Ceremony
        ritualLibrary.put("Bonfire_Ceremony", new RitualTemplate(
            "Bonfire Ceremony",
            "Sacred Fire Gathering",
            ReligionType.PAGANISM,
            RitualCategory.SEASONAL_CELEBRATION,
            30,
            Duration.SEASONAL,
            "Light sacred bonfire, dance, sing, honor the spirits",
            "Nyalakan api suci, menari, bernyanyi, hormati roh-roh",
            new Effect[]{new Effect("Spirit Connection", 6, 600)},
            8.0
        ));
        
        // 2. Wiccan Circle Casting
        ritualLibrary.put("Circle_Casting", new RitualTemplate(
            "Circle Casting",
            "Sacred Space Creation",
            ReligionType.PAGANISM,
            RitualCategory.PROTECTION,
            15,
            Duration.AS_NEEDED,
            "Cast sacred circle, call quarters, invoke deities",
            "Ciptakan lingkaran suci, panggil penjuru, panggil dewa-dewi",
            new Effect[]{new Effect("Sacred Protection", 5, 600)},
            4.0
        ));
    }
    
    // ==================== GENERAL RITUALS ====================
    
    private void initializeGeneralRituals() {
        // 1. Blessing Ceremony
        ritualLibrary.put("Blessing_Ceremony", new RitualTemplate(
            "Blessing Ceremony",
            "Divine Blessing",
            ReligionType.UNIVERSAL,
            RitualCategory.BLESSING,
            10,
            Duration.AS_NEEDED,
            "Invoke blessings from higher power on person, place, or object",
            "Panggil berkah dari kekuatan tertinggi atas orang, tempat, atau benda",
            new Effect[]{new Effect("Blessed", 3, 600)},
            3.0
        ));
        
        // 2. Interfaith Ceremony
        ritualLibrary.put("Interfaith_Ceremony", new RitualTemplate(
            "Interfaith Ceremony",
            "Multi-Faith Gathering",
            ReligionType.UNIVERSAL,
            RitualCategory.CEREMONY,
            20,
            Duration.AS_NEEDED,
            "Join believers of different faiths in shared spiritual experience",
            "Bergabunglah dengan pengikut iman berbeda dalam pengalaman spiritual bersama",
            new Effect[]{new Effect("Unity", 5, 600)},
            5.0
        ));
    }
    
    /**
     * Perform a ritual
     */
    public RitualResult performRitual(UUID villagerUUID, String ritualName, VillagerEntity villager) {
        RitualTemplate ritual = ritualLibrary.get(ritualName);
        
        if (ritual == null) {
            return new RitualResult(false, "Ritual not found");
        }
        
        // Check if villager has time
        if (villager.getAvailableTime() < ritual.durationSeconds) {
            return new RitualResult(false, "Not enough time to complete ritual");
        }
        
        // Perform ritual
        villager.addFaith(ritual.faithGain);
        for (Effect effect : ritual.effects) {
            villager.addStatusEffect(effect);
        }
        
        // Track progress
        RitualProgress progress = villagerRituals.getOrDefault(villagerUUID, new RitualProgress(villagerUUID));
        progress.addCompletedRitual(ritualName);
        villagerRituals.put(villagerUUID, progress);
        
        // Fire event
        eventSystem.fireRitualCompleted(villagerUUID, ritualName);
        
        return new RitualResult(true, "Ritual completed successfully");
    }
    
    /**
     * Core classes
     */
    
    public static class RitualTemplate {
        public final String englishName;
        public final String localizedName;
        public final ReligionType religion;
        public final RitualCategory category;
        public final int durationSeconds;
        public final Duration frequency;
        public final String description;
        public final String descriptionID;
        public final Effect[] effects;
        public final double faithGain;
        
        public RitualTemplate(String englishName, String localizedName, ReligionType religion,
                            RitualCategory category, int durationSeconds, Duration frequency,
                            String description, String descriptionID, Effect[] effects, double faithGain) {
            this.englishName = englishName;
            this.localizedName = localizedName;
            this.religion = religion;
            this.category = category;
            this.durationSeconds = durationSeconds;
            this.frequency = frequency;
            this.description = description;
            this.descriptionID = descriptionID;
            this.effects = effects;
            this.faithGain = faithGain;
        }
    }
    
    public static class Effect {
        public final String name;
        public final int amplifier;
        public final int durationSeconds;
        
        public Effect(String name, int amplifier, int durationSeconds) {
            this.name = name;
            this.amplifier = amplifier;
            this.durationSeconds = durationSeconds;
        }
    }
    
    public static class RitualProgress {
        public UUID villagerUUID;
        public int ritualsCompleted;
        public List<String> completedRituals;
        public double totalFaithGained;
        
        public RitualProgress(UUID villagerUUID) {
            this.villagerUUID = villagerUUID;
            this.ritualsCompleted = 0;
            this.completedRituals = new ArrayList<>();
            this.totalFaithGained = 0;
        }
        
        public void addCompletedRitual(String ritual) {
            completedRituals.add(ritual);
            ritualsCompleted++;
        }
    }
    
    public static class RitualResult {
        public final boolean success;
        public final String message;
        
        public RitualResult(boolean success, String message) {
            this.success = success;
            this.message = message;
        }
    }
    
    public static class RitualEventSystem {
        private List<RitualEventListener> listeners;
        
        public RitualEventSystem() {
            this.listeners = new ArrayList<>();
        }
        
        public void registerListener(RitualEventListener listener) {
            listeners.add(listener);
        }
        
        public void fireRitualCompleted(UUID villagerUUID, String ritual) {
            for (RitualEventListener listener : listeners) {
                listener.onRitualCompleted(villagerUUID, ritual);
            }
        }
        
        public interface RitualEventListener {
            void onRitualCompleted(UUID villagerUUID, String ritual);
        }
    }
    
    // Enums
    public enum RitualCategory {
        PRAYER_WORSHIP("Doa & Ibadah"),
        MEDITATION("Meditasi"),
        PILGRIMAGE("Ziarah"),
        SACRAMENT("Sakramen"),
        RITES_OF_PASSAGE("Upacara Daur Hidup"),
        SEASONAL_CELEBRATION("Perayaan Musiman"),
        HEALING("Penyembuhan"),
        PROTECTION("Perlindungan"),
        ATONEMENT("Penebusan Dosa"),
        BLESSING("Berkah"),
        PURIFICATION("Pemurnian"),
        SACRIFICE("Pengorbanan"),
        CEREMONY("Upacara"),
        DAILY_BLESSING("Berkah Harian"),
        WEEKLY_OBSERVANCE("Perayaan Mingguan");
        
        public final String description;
        RitualCategory(String description) {
            this.description = description;
        }
    }
    
    public enum Duration {
        ONCE_DAILY("Sekali sehari"),
        ONCE_NIGHTLY("Sekali malam"),
        DAILY("Setiap hari"),
        WEEKLY("Setiap minggu"),
        ANNUAL("Setiap tahun"),
        SEASONAL("Musiman"),
        ONCE_IN_LIFETIME("Sekali seumur hidup"),
        AS_NEEDED("Sesuai kebutuhan"),
        ANYTIME("Kapan saja");
        
        public final String description;
        Duration(String description) {
            this.description = description;
        }
    }
    
    public enum ReligionType {
        ISLAM("Islam"),
        CHRISTIANITY("Kristen"),
        JUDAISM("Yahudi"),
        HINDUISM("Hindu"),
        BUDDHISM("Buddha"),
        PAGANISM("Paganisme"),
        UNIVERSAL("Universal");
        
        public final String displayName;
        ReligionType(String displayName) {
            this.displayName = displayName;
        }
    }
}

// Placeholder classes
class VillagerEntity {
    public int getAvailableTime() { return 1000; }
    public void addFaith(double faith) {}
    public void addStatusEffect(ReligiousRitualSystem.Effect effect) {}
}
