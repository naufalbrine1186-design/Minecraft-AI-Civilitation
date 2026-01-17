package com.aicivilization.religion.advanced.custom;

import java.util.*;

/**
 * Custom Religion Creator System
 * Memungkinkan pemain untuk membuat agama custom mereka sendiri
 * 
 * Features:
 * - Name dan description agama
 * - Deity/spiritual being customization
 * - Holy text creation
 * - Religious practice definition
 * - Ritual creation
 * - Doctrine and philosophy
 * - Sect/schism potential
 */
public class CustomReligionCreator {
    
    private Map<UUID, CustomReligion> userReligions;
    private ReligionValidator validator;
    private ReligionBalancer balancer;
    
    public CustomReligionCreator() {
        this.userReligions = new HashMap<>();
        this.validator = new ReligionValidator();
        this.balancer = new ReligionBalancer();
    }
    
    /**
     * Create new custom religion
     */
    public CustomReligion createNewReligion(UUID creatorUUID, String religionName) {
        CustomReligion religion = new CustomReligion(creatorUUID, religionName);
        userReligions.put(creatorUUID, religion);
        return religion;
    }
    
    /**
     * Main Custom Religion Class
     */
    public static class CustomReligion {
        public final UUID creatorUUID;
        public final String religionName;
        public String indonesianName;
        public String description;
        public CreationStatus status;
        
        // Core doctrine
        public String cosmology; // How universe began
        public String theology; // Nature of divine
        public String eschatology; // End times
        public String ethics; // Moral teachings
        
        // Spiritual entities
        public List<CustomDeity> deities;
        public List<String> spiritualBeings;
        public Map<String, String> mythologyStories;
        
        // Religious practices
        public List<ReligiousPractice> practices;
        public List<String> holyDays;
        public ReligiousCalendar calendar;
        
        // Holy texts
        public List<HolyText> holyTexts;
        
        // Followers and demographics
        public int followerCount;
        public String primaryRegion;
        public List<String> sects;
        
        // Scripture builder
        public ScriptureBuilder scriptureBuilder;
        
        // Game mechanics
        public double gameBalance; // 0-1 (how balanced for gameplay)
        public List<String> balanceIssues;
        
        public CustomReligion(UUID creatorUUID, String religionName) {
            this.creatorUUID = creatorUUID;
            this.religionName = religionName;
            this.indonesianName = religionName;
            this.status = CreationStatus.INCOMPLETE;
            
            this.deities = new ArrayList<>();
            this.spiritualBeings = new ArrayList<>();
            this.mythologyStories = new HashMap<>();
            
            this.practices = new ArrayList<>();
            this.holyDays = new ArrayList<>();
            this.calendar = new ReligiousCalendar();
            
            this.holyTexts = new ArrayList<>();
            this.sects = new ArrayList<>();
            this.scriptureBuilder = new ScriptureBuilder();
            this.balanceIssues = new ArrayList<>();
            this.followerCount = 0;
        }
        
        /**
         * Add deity to religion
         */
        public CustomDeity addDeity(String name, String indonesianName, String description, DeityDomain... domains) {
            CustomDeity deity = new CustomDeity(name, indonesianName, description, domains);
            deities.add(deity);
            return deity;
        }
        
        /**
         * Add spiritual being (angels, spirits, demons, etc)
         */
        public void addSpiritualBeing(String name, String type, String description) {
            spiritualBeings.add(String.format("%s (%s): %s", name, type, description));
        }
        
        /**
         * Add mythology/creation story
         */
        public void addMythologyStory(String storyName, String narrative) {
            mythologyStories.put(storyName, narrative);
        }
        
        /**
         * Add religious practice (prayer style, meditation, rituals, etc)
         */
        public void addPractice(String practiceName, String description, Frequency frequency) {
            practices.add(new ReligiousPractice(practiceName, description, frequency));
        }
        
        /**
         * Add holy day/celebration
         */
        public void addHolyDay(String dayName, String description, int monthOfYear, int dayOfMonth) {
            holyDays.add(String.format("%s (%d/%d): %s", dayName, monthOfYear, dayOfMonth, description));
        }
        
        /**
         * Add holy text to religion
         */
        public HolyText addHolyText(String textName, String indonesianName, String description) {
            HolyText text = new HolyText(textName, indonesianName, description);
            holyTexts.add(text);
            return text;
        }
        
        /**
         * Define core doctrine
         */
        public void setCosmology(String cosmology) {
            this.cosmology = cosmology;
        }
        
        public void setTheology(String theology) {
            this.theology = theology;
        }
        
        public void setEschatology(String eschatology) {
            this.eschatology = eschatology;
        }
        
        public void setEthics(String ethics) {
            this.ethics = ethics;
        }
        
        /**
         * Create sect/schism
         */
        public void createSect(String sectName, String theological Deviation) {
            sects.add(String.format("%s: %s", sectName, theological Deviation));
        }
        
        /**
         * Submit for validation and balancing
         */
        public boolean submitForValidation() {
            if (validator.validate(this)) {
                this.status = CreationStatus.PENDING_BALANCE;
                return true;
            }
            return false;
        }
        
        /**
         * Finalize religion (make it playable)
         */
        public void finalize() {
            this.status = CreationStatus.COMPLETE;
        }
        
        public String getSummary() {
            return String.format(
                "Religion: %s (%s)\n" +
                "Creator: %s\n" +
                "Deities: %d\n" +
                "Holy Texts: %d\n" +
                "Practices: %d\n" +
                "Status: %s",
                religionName, indonesianName,
                creatorUUID.toString().substring(0, 8),
                deities.size(), holyTexts.size(), practices.size(),
                status.description
            );
        }
    }
    
    /**
     * Custom Deity
     */
    public static class CustomDeity {
        public final String name;
        public final String indonesianName;
        public final String description;
        public final DeityDomain[] domains;
        public String alignment; // Chaotic, Neutral, Lawful / Good, Neutral, Evil
        public List<String> symbols;
        public String holySite;
        
        public CustomDeity(String name, String indonesianName, String description, DeityDomain... domains) {
            this.name = name;
            this.indonesianName = indonesianName;
            this.description = description;
            this.domains = domains;
            this.symbols = new ArrayList<>();
        }
        
        public void addSymbol(String symbol) {
            symbols.add(symbol);
        }
        
        public void setHolySite(String site) {
            this.holySite = site;
        }
    }
    
    /**
     * Holy Text
     */
    public static class HolyText {
        public final String name;
        public final String indonesianName;
        public final String description;
        public List<Chapter> chapters;
        
        public HolyText(String name, String indonesianName, String description) {
            this.name = name;
            this.indonesianName = indonesianName;
            this.description = description;
            this.chapters = new ArrayList<>();
        }
        
        public Chapter addChapter(String chapterName, String theme) {
            Chapter chapter = new Chapter(chapterName, theme);
            chapters.add(chapter);
            return chapter;
        }
        
        public static class Chapter {
            public final String name;
            public final String theme;
            public List<Verse> verses;
            
            public Chapter(String name, String theme) {
                this.name = name;
                this.theme = theme;
                this.verses = new ArrayList<>();
            }
            
            public Verse addVerse(int number, String englishText, String indonesianText) {
                Verse verse = new Verse(number, englishText, indonesianText);
                verses.add(verse);
                return verse;
            }
            
            public static class Verse {
                public final int number;
                public final String englishText;
                public final String indonesianText;
                public String interpretation;
                public List<String> theologicalCommentary;
                
                public Verse(int number, String englishText, String indonesianText) {
                    this.number = number;
                    this.englishText = englishText;
                    this.indonesianText = indonesianText;
                    this.theologicalCommentary = new ArrayList<>();
                }
                
                public void addInterpretation(String interpretation) {
                    this.interpretation = interpretation;
                }
                
                public void addCommentary(String commentary) {
                    theologicalCommentary.add(commentary);
                }
            }
        }
    }
    
    /**
     * Religious Practice
     */
    public static class ReligiousPractice {
        public final String name;
        public final String description;
        public final Frequency frequency;
        public String ritual; // How it's performed
        public double faithGain; // How much faith is gained
        public String indonesianName;
        
        public ReligiousPractice(String name, String description, Frequency frequency) {
            this.name = name;
            this.description = description;
            this.frequency = frequency;
            this.indonesianName = name;
        }
        
        public void setRitual(String ritual) {
            this.ritual = ritual;
        }
        
        public void setFaithGain(double faithGain) {
            this.faithGain = faithGain;
        }
    }
    
    /**
     * Religious Calendar
     */
    public static class ReligiousCalendar {
        public String calendarName;
        public int monthsPerYear;
        public int daysPerMonth;
        public List<String> monthNames;
        public List<String> specialPeriods;
        
        public ReligiousCalendar() {
            this.monthsPerYear = 12;
            this.daysPerMonth = 30;
            this.monthNames = new ArrayList<>();
            this.specialPeriods = new ArrayList<>();
        }
        
        public void setCalendarName(String name) {
            this.calendarName = name;
        }
        
        public void addMonth(String monthName) {
            monthNames.add(monthName);
        }
        
        public void addSpecialPeriod(String period) {
            specialPeriods.add(period);
        }
    }
    
    /**
     * Scripture Builder - Interactive scripture creation
     */
    public static class ScriptureBuilder {
        private List<String> narrativeElements;
        private List<String> teachings;
        private List<String> parables;
        
        public ScriptureBuilder() {
            this.narrativeElements = new ArrayList<>();
            this.teachings = new ArrayList<>();
            this.parables = new ArrayList<>();
        }
        
        public void addNarrativeElement(String narrative) {
            narrativeElements.add(narrative);
        }
        
        public void addTeaching(String teaching) {
            teachings.add(teaching);
        }
        
        public void addParable(String parable) {
            parables.add(parable);
        }
        
        public String buildFullScripture() {
            StringBuilder scripture = new StringBuilder();
            scripture.append("=== CREATION AND NARRATIVE ===\n");
            for (String element : narrativeElements) {
                scripture.append("- ").append(element).append("\n");
            }
            
            scripture.append("\n=== TEACHINGS ===\n");
            for (String teaching : teachings) {
                scripture.append("- ").append(teaching).append("\n");
            }
            
            scripture.append("\n=== PARABLES AND WISDOM ===\n");
            for (String parable : parables) {
                scripture.append("- ").append(parable).append("\n");
            }
            
            return scripture.toString();
        }
    }
    
    /**
     * Religion Validator
     */
    private static class ReligionValidator {
        public boolean validate(CustomReligion religion) {
            // Check basic requirements
            if (religion.religionName == null || religion.religionName.isEmpty()) {
                return false;
            }
            
            if (religion.deities.isEmpty()) {
                return false;
            }
            
            if (religion.practices.isEmpty()) {
                return false;
            }
            
            // Check for balance issues
            return true;
        }
    }
    
    /**
     * Religion Balancer - Ensure custom religions are balanced
     */
    private static class ReligionBalancer {
        public void balanceReligion(CustomReligion religion) {
            double baseBalance = 0.5;
            
            // Calculate balance based on various factors
            baseBalance += religion.deities.size() * 0.05;
            baseBalance += religion.practices.size() * 0.03;
            baseBalance += religion.holyTexts.size() * 0.02;
            
            // Clamp between 0-1
            religion.gameBalance = Math.min(1.0, baseBalance);
            
            // Check for imbalances
            if (religion.deities.isEmpty()) {
                religion.balanceIssues.add("No deities defined - religion will feel empty");
            }
            
            if (religion.practices.size() < 3) {
                religion.balanceIssues.add("Few practices defined - consider adding more");
            }
        }
    }
    
    /**
     * Enums
     */
    public enum CreationStatus {
        INCOMPLETE("Belum lengkap"),
        PENDING_VALIDATION("Menunggu validasi"),
        PENDING_BALANCE("Menunggu penyeimbangan"),
        COMPLETE("Selesai dan siap dimainkan");
        
        public final String description;
        CreationStatus(String description) {
            this.description = description;
        }
    }
    
    public enum DeityDomain {
        CREATION("Creation"),
        DESTRUCTION("Destruction"),
        WISDOM("Wisdom"),
        WAR("War"),
        LOVE("Love"),
        DEATH("Death"),
        MAGIC("Magic"),
        NATURE("Nature"),
        SKY("Sky"),
        UNDERWORLD("Underworld"),
        HARVEST("Harvest"),
        HEALING("Healing");
        
        public final String displayName;
        DeityDomain(String displayName) {
            this.displayName = displayName;
        }
    }
    
    public enum Frequency {
        DAILY("Setiap hari"),
        WEEKLY("Setiap minggu"),
        MONTHLY("Setiap bulan"),
        YEARLY("Setiap tahun"),
        ONCE_IN_LIFETIME("Sekali seumur hidup"),
        AS_NEEDED("Sesuai kebutuhan");
        
        public final String description;
        Frequency(String description) {
            this.description = description;
        }
    }
    
    // Getter methods
    public CustomReligion getReligion(UUID creatorUUID) {
        return userReligions.get(creatorUUID);
    }
    
    public Collection<CustomReligion> getAllUserReligions() {
        return userReligions.values();
    }
}
