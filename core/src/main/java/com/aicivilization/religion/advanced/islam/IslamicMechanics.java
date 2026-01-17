package com.aicivilization.religion.advanced.islam;

import java.time.LocalDate;
import java.util.*;

/**
 * Komprehensif Islamic Mechanics System
 * Implementasi Five Pillars, Quran, dan Islamic Calendar
 * 
 * Lima Rukun Islam:
 * 1. Shahada (Testimony of Faith)
 * 2. Salah (Prayer - 5 times daily)
 * 3. Zakat (Alms - 2.5% of wealth)
 * 4. Sawm (Fasting - during Ramadan)
 * 5. Hajj (Pilgrimage - to Kaaba once in lifetime)
 */
public class IslamicMechanics {
    
    private final QuranSystem quran;
    private final IslamicCalendar islamicCalendar;
    private final PillarSystem[] fivePillars;
    private final MadhhabSystem madhabs;
    private final SectSystem sects;
    
    public IslamicMechanics() {
        this.quran = new QuranSystem();
        this.islamicCalendar = new IslamicCalendar();
        this.fivePillars = initializePillars();
        this.madhabs = new MadhhabSystem();
        this.sects = new SectSystem();
    }
    
    /**
     * Initialize all Five Pillars of Islam
     */
    private PillarSystem[] initializePillars() {
        return new PillarSystem[] {
            new ShahadaPillar(),      // 1. Declaration of Faith
            new SalahPillar(),        // 2. Prayer (5x daily)
            new ZakatPillar(),        // 3. Alms (2.5% wealth)
            new SawmPillar(),         // 4. Fasting (Ramadan)
            new HajjPillar()          // 5. Pilgrimage
        };
    }
    
    /**
     * RUKUN ISLAM #1: SHAHADA (TESTIMONY OF FAITH)
     * "There is no god but Allah, and Muhammad is His messenger"
     */
    public static class ShahadaPillar extends PillarSystem {
        public ShahadaPillar() {
            super("Shahada", "Testimony of Faith", 0);
            this.description = "Deklarasi iman dalam satu Tuhan (Allah) dan Nabi Muhammad sebagai utusan-Nya";
        }
        
        @Override
        public boolean completePillar(VillagerEntity villager) {
            // Shahada adalah deklarasi faith yang fundamental
            // Tidak perlu ritual fisik, hanya komitmen spiritual
            villager.setFaith(100);
            villager.addHappiness(20);
            return true;
        }
        
        @Override
        public String getIndonesianDescription() {
            return "Saya bersaksi bahwa tiada tuhan selain Allah, dan Muhammad adalah utusan-Nya";
        }
    }
    
    /**
     * RUKUN ISLAM #2: SALAH (PRAYER)
     * 5 mandatory prayers daily at specific times
     */
    public static class SalahPillar extends PillarSystem {
        private static final int PRAYERS_PER_DAY = 5;
        private static final String[] PRAYER_TIMES = {
            "Fajr (Subuh)",      // Before sunrise
            "Dhuhr (Dzuhur)",    // Midday
            "Asr (Ashar)",       // Late afternoon
            "Maghrib (Magrib)",  // Just after sunset
            "Isha (Isya)"        // Night
        };
        private static final int[] PRAYER_HOURS = {5, 12, 16, 18, 21};
        
        private Map<String, Integer> completedPrayers = new HashMap<>();
        private int qiblahDirection = 0; // Direction toward Mecca (can be customized per world)
        
        public SalahPillar() {
            super("Salah", "Five Daily Prayers", 0);
            this.description = "Melaksanakan shalat 5 waktu setiap hari menghadap kiblat";
            initializePrayerCount();
        }
        
        private void initializePrayerCount() {
            for (String prayerTime : PRAYER_TIMES) {
                completedPrayers.put(prayerTime, 0);
            }
        }
        
        @Override
        public boolean completePillar(VillagerEntity villager) {
            // Untuk menyelesaikan Salah, villager harus complete semua 5 prayers dalam satu hari
            int totalCompleted = completedPrayers.values().stream().mapToInt(Integer::intValue).sum();
            
            if (totalCompleted >= PRAYERS_PER_DAY) {
                villager.addFaith(5);  // +5 faith per complete day of prayers
                villager.addHappiness(10);
                resetDailyPrayers();
                return true;
            }
            return false;
        }
        
        public void performPrayer(VillagerEntity villager, String prayerTime) {
            if (completedPrayers.containsKey(prayerTime)) {
                int count = completedPrayers.getOrDefault(prayerTime, 0);
                completedPrayers.put(prayerTime, count + 1);
                
                villager.addFaith(2);
                villager.playSound("entity.villager.celebrate");
                
                // Spiritual buff selama prayer
                villager.addStatusEffect(new StatusEffect("Spiritual Peace", 5 * 60, 1));
            }
        }
        
        private void resetDailyPrayers() {
            for (String prayer : PRAYER_TIMES) {
                completedPrayers.put(prayer, 0);
            }
        }
        
        public String[] getPrayerTimes() {
            return PRAYER_TIMES;
        }
        
        public int getQiblahDirection() {
            return qiblahDirection;
        }
        
        public void setQiblahDirection(int direction) {
            this.qiblahDirection = direction;
        }
        
        @Override
        public String getIndonesianDescription() {
            return "Melaksanakan shalat lima waktu (Subuh, Dzuhur, Ashar, Magrib, Isya) setiap hari";
        }
    }
    
    /**
     * RUKUN ISLAM #3: ZAKAT (ALMS/CHARITY)
     * Give 2.5% of wealth annually
     */
    public static class ZakatPillar extends PillarSystem {
        private static final double ZAKAT_PERCENTAGE = 0.025; // 2.5%
        private static final int ZAKAT_THRESHOLD = 85; // Grams of gold equivalent (nisab)
        
        private Map<UUID, Long> lastZakatDate = new HashMap<>();
        private Map<UUID, Double> zakatDue = new HashMap<>();
        
        public ZakatPillar() {
            super("Zakat", "Annual Alms", 0);
            this.description = "Memberikan 2.5% dari kekayaan setiap tahun untuk membantu yang membutuhkan";
        }
        
        @Override
        public boolean completePillar(VillagerEntity villager) {
            UUID id = villager.getUUID();
            
            // Check if villager memiliki wealth minimal (nisab)
            if (villager.getWealth() < ZAKAT_THRESHOLD) {
                return false; // Tidak wajib zakat jika belum mencapai nisab
            }
            
            // Check if sudah setahun sejak zakat terakhir
            long lastZakat = lastZakatDate.getOrDefault(id, 0L);
            if (System.currentTimeMillis() - lastZakat < 365 * 24 * 60 * 60 * 1000) {
                return false;
            }
            
            // Calculate zakat amount
            double zakatAmount = villager.getWealth() * ZAKAT_PERCENTAGE;
            villager.removeWealth(zakatAmount);
            
            // Give zakat to poor (create "zakat pool")
            villager.addFaith(10);  // +10 faith untuk completing zakat
            villager.addHappiness(15);
            
            lastZakatDate.put(id, System.currentTimeMillis());
            return true;
        }
        
        public double calculateZakat(double wealth) {
            if (wealth < ZAKAT_THRESHOLD) return 0;
            return wealth * ZAKAT_PERCENTAGE;
        }
        
        @Override
        public String getIndonesianDescription() {
            return "Mengeluarkan zakat 2.5% dari kekayaan setiap tahun untuk fakir miskin";
        }
    }
    
    /**
     * RUKUN ISLAM #4: SAWM (FASTING)
     * Fast during Ramadan (Islamic month of fasting)
     */
    public static class SawmPillar extends PillarSystem {
        private final IslamicCalendar islamicCalendar;
        private static final int RAMADAN_MONTH = 9; // Bulan ke-9 dalam kalender Hijri
        
        private Map<UUID, Integer> fastingStreak = new HashMap<>();
        
        public SawmPillar() {
            super("Sawm", "Ramadan Fasting", 0);
            this.description = "Berpuasa selama bulan Ramadan dari subuh hingga maghrib";
            this.islamicCalendar = new IslamicCalendar();
        }
        
        @Override
        public boolean completePillar(VillagerEntity villager) {
            // Check if currently in Ramadan
            if (!isRamadan()) {
                return false;
            }
            
            // Villager harus berpuasa (no eating) selama periode Ramadan
            UUID id = villager.getUUID();
            
            if (villager.getHunger() > 0) {
                // Villager broke fast by eating
                fastingStreak.put(id, 0);
                return false;
            }
            
            // Increase fasting streak
            int streak = fastingStreak.getOrDefault(id, 0) + 1;
            fastingStreak.put(id, streak);
            
            // Give rewards
            villager.addFaith(3);  // +3 faith per day of fasting
            villager.addHappiness(5);
            
            return streak >= 30; // Complete Sawm after 30 days of fasting
        }
        
        public boolean isRamadan() {
            // Return true if current Minecraft date corresponds to Islamic month 9
            return islamicCalendar.getCurrentMonth() == RAMADAN_MONTH;
        }
        
        public int getRamadanDaysRemaining() {
            if (!isRamadan()) return 0;
            return 30 - islamicCalendar.getDayOfMonth();
        }
        
        @Override
        public String getIndonesianDescription() {
            return "Berpuasa selama 30 hari di bulan Ramadan, dari terbit hingga terbenam matahari";
        }
    }
    
    /**
     * RUKUN ISLAM #5: HAJJ (PILGRIMAGE)
     * Pilgrimage to Kaaba at least once in lifetime (if able)
     */
    public static class HajjPillar extends PillarSystem {
        private Map<UUID, Boolean> completedHajj = new HashMap<>();
        private Location kaabaCenterLocation;
        private static final double HAJJ_RADIUS = 500; // Blocks from Kaaba center
        
        public HajjPillar() {
            super("Hajj", "Sacred Pilgrimage", 0);
            this.description = "Melakukan ibadah haji ke Kaaba minimal sekali seumur hidup";
        }
        
        @Override
        public boolean completePillar(VillagerEntity villager) {
            UUID id = villager.getUUID();
            
            // Check if already completed hajj
            if (completedHajj.getOrDefault(id, false)) {
                return true; // Already completed
            }
            
            // Check if villager is near Kaaba
            if (isNearKaaba(villager.getLocation())) {
                
                // Perform hajj rituals (circumambulation, standing, etc.)
                performHajjRituals(villager);
                
                villager.addFaith(25);  // +25 faith untuk completing hajj
                villager.addHappiness(50); // Major happiness boost
                
                completedHajj.put(id, true);
                return true;
            }
            return false;
        }
        
        private boolean isNearKaaba(Location villagerLocation) {
            if (kaabaCenterLocation == null) return false;
            return villagerLocation.distance(kaabaCenterLocation) < HAJJ_RADIUS;
        }
        
        private void performHajjRituals(VillagerEntity villager) {
            // Perform circumambulation (tawaf) - 7 circles around Kaaba
            villager.playAnimation("tawaf");
            
            // Standing at Arafat
            villager.addStatusEffect(new StatusEffect("Spiritual Enlightenment", 10 * 60, 2));
            
            // Stone throwing at Jamarat
            villager.playAnimation("stone_throwing");
        }
        
        public void setKaabaLocation(Location kaabaCenterLocation) {
            this.kaabaCenterLocation = kaabaCenterLocation;
        }
        
        @Override
        public String getIndonesianDescription() {
            return "Melakukan haji ke Kaaba minimal sekali dalam seumur hidup jika mampu";
        }
    }
    
    /**
     * Quran System - 114 Surah dengan detailed verses
     */
    public static class QuranSystem {
        private static final int TOTAL_SURAHS = 114;
        private static final int TOTAL_AYAHS = 6236;
        
        private Map<Integer, Surah> surahs = new HashMap<>();
        
        public QuranSystem() {
            initializeSurahs();
        }
        
        private void initializeSurahs() {
            // Initialize all 114 surahs with their names and characteristics
            surahs.put(1, new Surah("Al-Fatiha", "The Opening", 7, RevelationType.MAKKAH));
            surahs.put(2, new Surah("Al-Baqarah", "The Cow", 286, RevelationType.MADINAH));
            surahs.put(3, new Surah("Ali Imran", "The Family of Imran", 200, RevelationType.MADINAH));
            // ... (additional 111 surahs)
        }
        
        public Surah getSurah(int number) {
            return surahs.getOrDefault(number, null);
        }
        
        public Map<Integer, Surah> getAllSurahs() {
            return new HashMap<>(surahs);
        }
        
        /**
         * Inner class representing a Surah (Chapter)
         */
        public static class Surah {
            public final String arabicName;
            public final String englishName;
            public final int versesCount;
            public final RevelationType type;
            public final Map<Integer, String> verses = new HashMap<>();
            
            public Surah(String arabicName, String englishName, int versesCount, RevelationType type) {
                this.arabicName = arabicName;
                this.englishName = englishName;
                this.versesCount = versesCount;
                this.type = type;
            }
            
            public void addVerse(int number, String text) {
                verses.put(number, text);
            }
            
            public String getVerse(int number) {
                return verses.getOrDefault(number, "");
            }
        }
        
        public enum RevelationType {
            MAKKAH("Revealed in Makkah"),
            MADINAH("Revealed in Madinah");
            
            public final String description;
            RevelationType(String description) {
                this.description = description;
            }
        }
    }
    
    /**
     * Islamic Calendar System (Hijri/Lunar Calendar)
     */
    public static class IslamicCalendar {
        private static final int ISLAMIC_MONTHS = 12;
        private static final String[] MONTH_NAMES = {
            "Muharram",    // 1
            "Safar",       // 2
            "Rabi' al-awwal",
            "Rabi' al-thani",
            "Jumada al-awwal",
            "Jumada al-thani",
            "Rajab",
            "Sha'ban",
            "Ramadan",     // 9 - Fasting month
            "Shawwal",
            "Dhu al-Qi'dah",
            "Dhu al-Hijjah"  // 12 - Hajj month
        };
        
        private int currentMonth = 1;
        private int currentDay = 1;
        private int currentYear = 1445; // Islamic year
        
        private Map<String, IslamicEvent> importantEvents = new HashMap<>();
        
        public IslamicCalendar() {
            initializeImportantDates();
        }
        
        private void initializeImportantDates() {
            // Ramadan: Month 9
            importantEvents.put("Ramadan", new IslamicEvent("Ramadan", 9, "Month of Fasting", EventSignificance.MAJOR));
            
            // Eid al-Fitr: 1 Shawwal (Month 10, Day 1)
            importantEvents.put("Eid al-Fitr", new IslamicEvent("Eid al-Fitr", 10, "Festival of Breaking Fast", EventSignificance.MAJOR));
            
            // Arafah: 9 Dhu al-Hijjah (Month 12, Day 9)
            importantEvents.put("Arafah", new IslamicEvent("Day of Arafah", 12, "Standing at Mount Arafat", EventSignificance.MAJOR));
            
            // Eid al-Adha: 10 Dhu al-Hijjah
            importantEvents.put("Eid al-Adha", new IslamicEvent("Eid al-Adha", 12, "Festival of Sacrifice", EventSignificance.MAJOR));
            
            // Laylat al-Qadr: 27 Ramadan (estimated, actually unknown)
            importantEvents.put("Laylat al-Qadr", new IslamicEvent("Night of Power", 9, "Night of Revelation", EventSignificance.MAJOR));
            
            // Islamic New Year: 1 Muharram
            importantEvents.put("Islamic New Year", new IslamicEvent("Hijri New Year", 1, "Islamic New Year", EventSignificance.MINOR));
        }
        
        public int getCurrentMonth() {
            return currentMonth;
        }
        
        public int getCurrentYear() {
            return currentYear;
        }
        
        public int getDayOfMonth() {
            return currentDay;
        }
        
        public String getCurrentMonthName() {
            return MONTH_NAMES[currentMonth - 1];
        }
        
        public void advanceDay() {
            currentDay++;
            if (currentDay > 30) {
                currentDay = 1;
                currentMonth++;
                if (currentMonth > ISLAMIC_MONTHS) {
                    currentMonth = 1;
                    currentYear++;
                }
            }
        }
        
        public Map<String, IslamicEvent> getImportantEvents() {
            return importantEvents;
        }
        
        /**
         * Get current important event if any
         */
        public IslamicEvent getCurrentEvent() {
            for (IslamicEvent event : importantEvents.values()) {
                if (event.month == currentMonth) {
                    return event;
                }
            }
            return null;
        }
        
        public static class IslamicEvent {
            public final String name;
            public final int month;
            public final String description;
            public final EventSignificance significance;
            
            public IslamicEvent(String name, int month, String description, EventSignificance significance) {
                this.name = name;
                this.month = month;
                this.description = description;
                this.significance = significance;
            }
        }
        
        public enum EventSignificance {
            MAJOR("Peristiwa Utama"),
            MINOR("Peristiwa Kecil");
            
            public final String description;
            EventSignificance(String description) {
                this.description = description;
            }
        }
    }
    
    /**
     * Madhab System (4 Main Schools of Islamic Jurisprudence)
     */
    public static class MadhhabSystem {
        private Map<String, Madhab> madhabs = new HashMap<>();
        
        public MadhhabSystem() {
            initializeMadhabs();
        }
        
        private void initializeMadhabs() {
            madhabs.put("Hanafi", new Madhab(
                "Hanafi",
                "Abu Hanifa",
                "Iraq/Persia",
                "Fokus pada reasoning (qiyas) dan jurisprudential analysis",
                "Moderat, mengikuti pendapat imam terkemuka"
            ));
            
            madhabs.put("Maliki", new Madhab(
                "Maliki",
                "Malik ibn Anas",
                "Arabia/North Africa",
                "Mengandalkan Muwatta dan praktik Madinah",
                "Konservatif, mengutamakan adat kebiasaan yang baik"
            ));
            
            madhabs.put("Shafi'i", new Madhab(
                "Shafi'i",
                "Muhammad al-Shafi'i",
                "Arabia/Egypt",
                "Metodologi analisis sistematis hukum Islam",
                "Seimbang antara teks dan reasoning"
            ));
            
            madhabs.put("Hanbali", new Madhab(
                "Hanbali",
                "Ahmad ibn Hanbal",
                "Iraq",
                "Ketat mengikuti Quran dan Sunnah",
                "Konservat if dan literalis dalam interpretasi"
            ));
        }
        
        public Madhab getMadhab(String name) {
            return madhabs.get(name);
        }
        
        public Collection<Madhab> getAllMadhabs() {
            return madhabs.values();
        }
        
        public static class Madhab {
            public final String name;
            public final String founder;
            public final String originRegion;
            public final String characteristics;
            public final String jurisprudenceStyle;
            
            public Madhab(String name, String founder, String originRegion, 
                         String characteristics, String jurisprudenceStyle) {
                this.name = name;
                this.founder = founder;
                this.originRegion = originRegion;
                this.characteristics = characteristics;
                this.jurisprudenceStyle = jurisprudenceStyle;
            }
        }
    }
    
    /**
     * Sect System (Pembagian dalam Islam)
     */
    public static class SectSystem {
        private Map<String, Sect> sects = new HashMap<>();
        
        public SectSystem() {
            initializeSects();
        }
        
        private void initializeSects() {
            sects.put("Sunni", new Sect(
                "Sunni",
                "Pengikut Sunnah dan mayoritas umat Islam",
                0.85,
                "Mengikuti 4 madhab utama, tradisional"
            ));
            
            sects.put("Shia", new Sect(
                "Shia",
                "Pengikut Ali ibn Abi Talib",
                0.15,
                "Percaya pada Imamat sebagai pemimpin spiritual"
            ));
        }
        
        public Sect getSect(String name) {
            return sects.get(name);
        }
        
        public Collection<Sect> getAllSects() {
            return sects.values();
        }
        
        public static class Sect {
            public final String name;
            public final String description;
            public final double worldPercentage;
            public final String characteristics;
            
            public Sect(String name, String description, double worldPercentage, String characteristics) {
                this.name = name;
                this.description = description;
                this.worldPercentage = worldPercentage;
                this.characteristics = characteristics;
            }
        }
    }
    
    /**
     * Abstract base class untuk semua Pillar systems
     */
    public static abstract class PillarSystem {
        protected String name;
        protected String englishName;
        protected int completionProgress;
        protected String description;
        
        public PillarSystem(String name, String englishName, int progress) {
            this.name = name;
            this.englishName = englishName;
            this.completionProgress = progress;
        }
        
        public abstract boolean completePillar(VillagerEntity villager);
        public abstract String getIndonesianDescription();
        
        public String getName() { return name; }
        public String getEnglishName() { return englishName; }
        public int getProgress() { return completionProgress; }
    }
    
    /**
     * Getter methods
     */
    public QuranSystem getQuran() { return quran; }
    public IslamicCalendar getIslamicCalendar() { return islamicCalendar; }
    public PillarSystem[] getFivePillars() { return fivePillars; }
    public MadhhabSystem getMadhabs() { return madhabs; }
    public SectSystem getSects() { return sects; }
}

// Placeholder classes untuk demo purposes
class VillagerEntity {
    private UUID uuid;
    private double faith;
    private double happiness;
    private double wealth;
    private int hunger;
    private Location location;
    
    public VillagerEntity(UUID uuid) {
        this.uuid = uuid;
        this.faith = 0;
        this.happiness = 50;
        this.wealth = 0;
        this.hunger = 0;
    }
    
    public UUID getUUID() { return uuid; }
    public void setFaith(double faith) { this.faith = faith; }
    public void addFaith(double faith) { this.faith += faith; }
    public void addHappiness(double happiness) { this.happiness += happiness; }
    public void removeWealth(double wealth) { this.wealth -= wealth; }
    public double getWealth() { return wealth; }
    public int getHunger() { return hunger; }
    public Location getLocation() { return location; }
    public void playSound(String sound) {}
    public void playAnimation(String animation) {}
    public void addStatusEffect(StatusEffect effect) {}
}

class Location {
    public double x, y, z;
    public double distance(Location other) {
        return Math.sqrt((x-other.x)*(x-other.x) + (y-other.y)*(y-other.y) + (z-other.z)*(z-other.z));
    }
}

class StatusEffect {
    public String name;
    public int duration;
    public int amplifier;
    
    public StatusEffect(String name, int duration, int amplifier) {
        this.name = name;
        this.duration = duration;
        this.amplifier = amplifier;
    }
}
