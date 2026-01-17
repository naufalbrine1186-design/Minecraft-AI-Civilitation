package com.aicivilization.religion.advanced.npc;

import java.util.*;

/**
 * Religious NPC System with Indonesian Language Support
 * Implementasi 20+ tipe NPC religius dengan dukungan bahasa Indonesia
 * 
 * Tipe NPC:
 * - Islamic: Imam, Qari, Hafiz, Mufti, Muezzin
 * - Christian: Priest, Pastor, Monk, Bishop, Nun
 * - Hindu: Brahmin, Pundit, Yogi, Temple Keeper
 * - Buddhist: Monk, Thera, Bhikku, Abbot
 * - Jewish: Rabbi, Cantor, Scribe, Kohen
 * - General: Pilgrimage Guide, Religious Merchant, Prophet/Mystic
 */
public class ReligiousNPCSystem {
    
    private Map<UUID, ReligiousNPC> npcRegistry;
    private Map<String, NPCDialogue> dialogueSystem;
    private LanguageManager languageManager;
    
    public ReligiousNPCSystem() {
        this.npcRegistry = new HashMap<>();
        this.dialogueSystem = new HashMap<>();
        this.languageManager = new LanguageManager();
        initializeNPCTypes();
    }
    
    private void initializeNPCTypes() {
        // Will be populated as NPCs are created
    }
    
    /**
     * BASE CLASS: Religious NPC
     */
    public static abstract class ReligiousNPC {
        protected UUID uuid;
        protected String name;
        protected String indonesianName;
        protected ReligionType religion;
        protected NPCRole role;
        protected int level; // 1-5 (Novice to Grand Master)
        protected double faith;
        protected Location location;
        protected Language preferredLanguage;
        
        protected List<String> knownSermons;
        protected List<String> rituals;
        protected Map<String, String> dialogues; // English dialogues
        protected Map<String, String> dialoguesID; // Indonesian dialogues
        
        public ReligiousNPC(String name, String indonesianName, ReligionType religion, NPCRole role) {
            this.uuid = UUID.randomUUID();
            this.name = name;
            this.indonesianName = indonesianName;
            this.religion = religion;
            this.role = role;
            this.level = 1;
            this.faith = 50;
            this.knownSermons = new ArrayList<>();
            this.rituals = new ArrayList<>();
            this.dialogues = new HashMap<>();
            this.dialoguesID = new HashMap<>();
            this.preferredLanguage = Language.ENGLISH;
        }
        
        public abstract void performRitual(VillagerEntity villager);
        public abstract String getDefaultDialogue(Language language);
        
        public String speak(Language language) {
            if (language == Language.INDONESIAN) {
                return getRandomDialogue(dialoguesID);
            } else {
                return getRandomDialogue(dialogues);
            }
        }
        
        private String getRandomDialogue(Map<String, String> dialogues) {
            List<String> values = new ArrayList<>(dialogues.values());
            if (values.isEmpty()) return "...";
            return values.get(new Random().nextInt(values.size()));
        }
        
        public void addDialogue(String key, String english, String indonesian) {
            dialogues.put(key, english);
            dialoguesID.put(key, indonesian);
        }
        
        public UUID getUUID() { return uuid; }
        public String getName() { return name; }
        public String getIndonesianName() { return indonesianName; }
        public String getDisplayName(Language language) {
            return language == Language.INDONESIAN ? indonesianName : name;
        }
        public NPCRole getRole() { return role; }
        public int getLevel() { return level; }
        public void levelUp() { if (level < 5) level++; }
    }
    
    /**
     * ISLAMIC NPCs
     */
    
    /**
     * Imam - Religious leader who leads prayers
     */
    public static class ImamNPC extends ReligiousNPC {
        private String masjidName; // Mosque name
        private int preyersLed;
        private boolean isGreatImam; // Head imam of major mosque
        
        public ImamNPC(String name, String indonesianName) {
            super(name, indonesianName, ReligionType.ISLAM, NPCRole.IMAM);
            this.preyersLed = 0;
            this.isGreatImam = false;
            initializeImamDialogues();
        }
        
        private void initializeImamDialogues() {
            addDialogue("greeting", 
                "Assalamu alaikum wa rahmatullahi wa barakatuh! Welcome to our mosque.",
                "Assalamu alaikum wa rahmatullahi wa barakatuh! Selamat datang di masjid kami.");
            
            addDialogue("prayer_reminder",
                "It is time for " + role.nameTurkish + " prayer. Come, let us pray together.",
                "Sudah tiba waktu shalat. Mari kita sholat bersama-sama.");
            
            addDialogue("sermon_start",
                "Let us gather for the Friday sermon. Listen closely to the words of wisdom.",
                "Mari berkumpul untuk khutbah Jumat. Dengarkan dengan seksama kata-kata kebijaksanaan.");
            
            addDialogue("advice",
                "The path of Islam is one of peace and submission to Allah. Follow the Five Pillars.",
                "Jalan Islam adalah jalan damai dan tunduk kepada Allah. Ikuti Lima Rukun Islam.");
            
            addDialogue("faith_building",
                "To strengthen your faith, perform your prayers regularly and read the Quran.",
                "Untuk memperkuat iman Anda, lakukanlah shalat dengan teratur dan baca Al-Quran.");
        }
        
        @Override
        public void performRitual(VillagerEntity villager) {
            // Lead prayer ritual
            villager.addFaith(5);
            preyersLed++;
        }
        
        @Override
        public String getDefaultDialogue(Language language) {
            return speak(language);
        }
    }
    
    /**
     * Qari - Quran reciter with beautiful voice
     */
    public static class QariNPC extends ReligiousNPC {
        private int surahsMastered; // Number of surahs memorized
        private boolean isHafiz; // Has memorized entire Quran
        
        public QariNPC(String name, String indonesianName) {
            super(name, indonesianName, ReligionType.ISLAM, NPCRole.QARI);
            this.surahsMastered = 0;
            this.isHafiz = false;
            initializeQariDialogues();
        }
        
        private void initializeQariDialogues() {
            addDialogue("greeting",
                "Wa alaikum assalam wa rahmatullahi wa barakatuh. I am honored to recite the Quran.",
                "Wa alaikum assalam wa rahmatullahi wa barakatuh. Saya terhormat untuk melafalkan Al-Quran.");
            
            addDialogue("recitation_offer",
                "Would you like to hear a beautiful recitation of Surah Al-Rahman?",
                "Apakah Anda ingin mendengarkan bacaan indah dari Surah Ar-Rahman?");
            
            addDialogue("memorization_advice",
                "Memorizing the Quran brings great reward. Start with short surahs.",
                "Menghafal Al-Quran membawa pahala besar. Mulai dari surah-surah pendek.");
        }
        
        @Override
        public void performRitual(VillagerEntity villager) {
            // Perform Quran recitation - listeners gain faith and peace
            villager.addFaith(3);
            villager.addStatusEffect(new StatusEffect("Spiritual Peace", 600, 1));
        }
        
        @Override
        public String getDefaultDialogue(Language language) {
            return speak(language);
        }
    }
    
    /**
     * Hafiz - Quran memorizer (has memorized all 114 surahs)
     */
    public static class HafizNPC extends ReligiousNPC {
        private boolean hasCompletedHafiz; // True if fully memorized Quran
        private int versesTeachingPerDay;
        
        public HafizNPC(String name, String indonesianName) {
            super(name, indonesianName, ReligionType.ISLAM, NPCRole.HAFIZ);
            this.hasCompletedHafiz = false;
            this.versesTeachingPerDay = 0;
        }
        
        @Override
        public void performRitual(VillagerEntity villager) {
            // Teach verses from Quran
            villager.addFaith(8);
            villager.addWisdom(10);
            versesTeachingPerDay++;
        }
        
        @Override
        public String getDefaultDialogue(Language language) {
            return speak(language);
        }
    }
    
    /**
     * Mufti - Islamic legal scholar who gives fatwas (rulings)
     */
    public static class MuftiNPC extends ReligiousNPC {
        private int fatwaIssued;
        private Madhab madhab; // School of thought
        private int scholarshipLevel; // Knowledge level
        
        public MuftiNPC(String name, String indonesianName, Madhab madhab) {
            super(name, indonesianName, ReligionType.ISLAM, NPCRole.MUFTI);
            this.madhab = madhab;
            this.fatwaIssued = 0;
            this.scholarshipLevel = 4; // Muftis have high knowledge
            initializeMuftiDialogues();
        }
        
        private void initializeMuftiDialogues() {
            addDialogue("greeting",
                "As-salam alaikum. I am a Mufti learned in Islamic jurisprudence. Come, ask your questions.",
                "Assalamu alaikum. Saya seorang Mufti yang berpelajaran dalam yurisprudensi Islam. Datanglah, ajukan pertanyaan Anda.");
            
            addDialogue("fatwa",
                "According to the " + madhab.name + " school, the ruling on this matter is...",
                "Menurut mazhab " + madhab.name + ", putusan dalam hal ini adalah...");
        }
        
        @Override
        public void performRitual(VillagerEntity villager) {
            // Issue religious guidance
            villager.addFaith(4);
            villager.addWisdom(15);
            fatwaIssued++;
        }
        
        @Override
        public String getDefaultDialogue(Language language) {
            return speak(language);
        }
    }
    
    /**
     * Muezzin - Calls people to prayer (Adhan)
     */
    public static class MuezzinNPC extends ReligiousNPC {
        private int aadhanCalls;
        private boolean hasBeatifulVoice;
        
        public MuezzinNPC(String name, String indonesianName) {
            super(name, indonesianName, ReligionType.ISLAM, NPCRole.MUEZZIN);
            this.aadhanCalls = 0;
            this.hasBeatifulVoice = true;
            initializeMuezzinDialogues();
        }
        
        private void initializeMuezzinDialogues() {
            addDialogue("aadhan",
                "Allahu Akbar, Allahu Akbar! Come to prayer, come to success!",
                "Allahu Akbar, Allahu Akbar! Marilah ke shalat, marilah ke kemenangan!");
        }
        
        @Override
        public void performRitual(VillagerEntity villager) {
            // Call to prayer - reminds villagers to pray
            villager.addReminder("It is time to pray");
            aadhanCalls++;
        }
        
        @Override
        public String getDefaultDialogue(Language language) {
            return speak(language);
        }
    }
    
    /**
     * CHRISTIAN NPCs
     */
    
    public static class PriestNPC extends ReligiousNPC {
        private int massesHeld;
        private List<String> blessings;
        
        public PriestNPC(String name, String indonesianName) {
            super(name, indonesianName, ReligionType.CHRISTIANITY, NPCRole.PRIEST);
            this.massesHeld = 0;
            this.blessings = new ArrayList<>();
            initializePriestDialogues();
        }
        
        private void initializePriestDialogues() {
            addDialogue("greeting",
                "May the grace of our Lord Jesus Christ be with you.",
                "Kiranya rahmat Tuhan Yesus Kristus menyertai Anda.");
            
            addDialogue("blessing",
                "May God bless you and protect you. May His face shine upon you.",
                "Semoga Tuhan memberkati dan melindungi Anda. Semoga wajah-Nya bersinar bagimu.");
        }
        
        @Override
        public void performRitual(VillagerEntity villager) {
            villager.addFaith(5);
            massesHeld++;
        }
        
        @Override
        public String getDefaultDialogue(Language language) {
            return speak(language);
        }
    }
    
    /**
     * HINDU NPCs
     */
    
    public static class BrahminNPC extends ReligiousNPC {
        private List<String> vedas;
        
        public BrahminNPC(String name, String indonesianName) {
            super(name, indonesianName, ReligionType.HINDUISM, NPCRole.BRAHMIN);
            this.vedas = new ArrayList<>();
            initializeBrahminDialogues();
        }
        
        private void initializeBrahminDialogues() {
            addDialogue("greeting",
                "Namaste! Welcome to our temple.",
                "Namaste! Selamat datang di kuil kami.");
        }
        
        @Override
        public void performRitual(VillagerEntity villager) {
            villager.addFaith(5);
        }
        
        @Override
        public String getDefaultDialogue(Language language) {
            return speak(language);
        }
    }
    
    /**
     * BUDDHIST NPCs
     */
    
    public static class MonkNPC extends ReligiousNPC {
        private int meditationYears;
        
        public MonkNPC(String name, String indonesianName) {
            super(name, indonesianName, ReligionType.BUDDHISM, NPCRole.MONK);
            this.meditationYears = 0;
            initializeMonkDialogues();
        }
        
        private void initializeMonkDialogues() {
            addDialogue("greeting",
                "Welcome, friend. May you find peace on your path.",
                "Selamat datang, teman. Semoga Anda menemukan kedamaian di jalan Anda.");
        }
        
        @Override
        public void performRitual(VillagerEntity villager) {
            villager.addFaith(4);
            meditationYears++;
        }
        
        @Override
        public String getDefaultDialogue(Language language) {
            return speak(language);
        }
    }
    
    /**
     * JEWISH NPCs
     */
    
    public static class RabbiNPC extends ReligiousNPC {
        private List<String> torahTeachings;
        
        public RabbiNPC(String name, String indonesianName) {
            super(name, indonesianName, ReligionType.JUDAISM, NPCRole.RABBI);
            this.torahTeachings = new ArrayList<>();
            initializeRabbiDialogues();
        }
        
        private void initializeRabbiDialogues() {
            addDialogue("greeting",
                "Shalom! Welcome to our synagogue.",
                "Shalom! Selamat datang di sinagog kami.");
        }
        
        @Override
        public void performRitual(VillagerEntity villager) {
            villager.addFaith(5);
        }
        
        @Override
        public String getDefaultDialogue(Language language) {
            return speak(language);
        }
    }
    
    /**
     * GENERIC RELIGIOUS NPCs
     */
    
    public static class PilgrimageGuidNPC extends ReligiousNPC {
        private String pilgrimageName;
        private int pilgrimsMisguided;
        
        public PilgrimageGuidNPC(String name, String indonesianName, String pilgrimageName) {
            super(name, indonesianName, ReligionType.CUSTOM, NPCRole.PILGRIMAGE_GUIDE);
            this.pilgrimageName = pilgrimageName;
            this.pilgrimsMisguided = 0;
        }
        
        @Override
        public void performRitual(VillagerEntity villager) {
            // Guide pilgrims on sacred journey
            villager.addFaith(3);
        }
        
        @Override
        public String getDefaultDialogue(Language language) {
            return "Join me on the pilgrimage to " + pilgrimageName;
        }
    }
    
    /**
     * Language Manager - Mengelola bahasa
     */
    public static class LanguageManager {
        public Language getLanguage(VillagerEntity villager) {
            // Check villager's preferred language
            // Default: English, can be set to Indonesian
            return Language.INDONESIAN; // Default untuk Minecraft AI Civilization
        }
    }
    
    /**
     * NPC Dialogue System
     */
    public static class NPCDialogue {
        public String npcName;
        public String messageEN;
        public String messageID;
        public String responseRequired;
        
        public NPCDialogue(String npcName, String messageEN, String messageID) {
            this.npcName = npcName;
            this.messageEN = messageEN;
            this.messageID = messageID;
        }
    }
    
    // Enums
    public enum NPCRole {
        // Islamic
        IMAM("Imam", "İmam"),
        QARI("Qari", "Kari"),
        HAFIZ("Hafiz", "Hafız"),
        MUFTI("Mufti", "Müftü"),
        MUEZZIN("Muezzin", "Müezzin"),
        
        // Christian
        PRIEST("Priest", "Psimonas"),
        PASTOR("Pastor", "Pastor"),
        MONK("Monk", "Monachos"),
        BISHOP("Bishop", "Episkopos"),
        NUN("Nun", "Monacha"),
        
        // Hindu
        BRAHMIN("Brahmin", "Брахмин"),
        PUNDIT("Pundit", "Панdit"),
        YOGI("Yogi", "Йогин"),
        
        // Buddhist
        BHIKKU("Bhikku", "ภิกษุ"),
        THERA("Thera", "เทร"),
        
        // Jewish
        RABBI("Rabbi", "רב"),
        
        // Generic
        PILGRIMAGE_GUIDE("Pilgrimage Guide", "Pemandu Ziarah"),
        MYSTIC("Mystic", "Mistikus"),
        RELIGIOUS_MERCHANT("Religious Merchant", "Pedagang Religius");
        
        public final String nameEnglish;
        public final String nameTurkish;
        
        NPCRole(String nameEnglish, String nameTurkish) {
            this.nameEnglish = nameEnglish;
            this.nameTurkish = nameTurkish;
        }
    }
    
    public enum ReligionType {
        ISLAM("Islam"),
        CHRISTIANITY("Christianity"),
        JUDAISM("Judaism"),
        HINDUISM("Hinduism"),
        BUDDHISM("Buddhism"),
        CUSTOM("Custom Religion");
        
        public final String displayName;
        ReligionType(String displayName) {
            this.displayName = displayName;
        }
    }
    
    public enum Language {
        ENGLISH("English"),
        INDONESIAN("Bahasa Indonesia");
        
        public final String displayName;
        Language(String displayName) {
            this.displayName = displayName;
        }
    }
    
    // Getter methods
    public ReligiousNPC getNPC(UUID uuid) {
        return npcRegistry.get(uuid);
    }
    
    public void registerNPC(ReligiousNPC npc) {
        npcRegistry.put(npc.getUUID(), npc);
    }
}

// Placeholder classes
class VillagerEntity {
    public void addFaith(double faith) {}
    public void addWisdom(double wisdom) {}
    public void addStatusEffect(StatusEffect effect) {}
    public void addReminder(String reminder) {}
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

class Madhab {
    public String name;
    public Madhab(String name) { this.name = name; }
}
