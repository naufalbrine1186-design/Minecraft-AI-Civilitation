package com.aicivilization.religion.advanced;

/**
 * Comprehensive enumeration of world religions with detailed characteristics.
 * Includes preset religions and support for custom user-created religions.
 * 
 * Implementasi yang respectful dengan fokus pada mekanika gameplay.
 */
public enum ReligionType {
    
    // ============ MONOTHEISTIC RELIGIONS ============
    
    ISLAM(
        "Islam",
        "Agama Penutup",
        1800000000,
        new ReligionCharacteristics(
            5,              // Five Pillars
            114,            // 114 Surahs in Quran
            "Shahada",      // Primary belief
            true,           // Has holy calendar
            "Mecca",        // Holy site
            4,              // Major Madhabs
            10              // Major sects
        )
    ),
    
    CHRISTIANITY(
        "Christianity",
        "Agama Kristus",
        2400000000,
        new ReligionCharacteristics(
            7,              // Sacraments
            66,             // Bible books
            "Trinity",
            true,
            "Jerusalem",
            3,              // Main denominations
            50              // Many sects
        )
    ),
    
    JUDAISM(
        "Judaism",
        "Agama Yahudi",
        15000000,
        new ReligionCharacteristics(
            613,            // Commandments (Mitzvot)
            24,             // Hebrew Bible books
            "Torah",
            true,
            "Jerusalem",
            4,              // Main movements
            10
        )
    ),
    
    // ============ EASTERN RELIGIONS ============
    
    HINDUISM(
        "Hinduism",
        "Agama Hindu",
        1200000000,
        new ReligionCharacteristics(
            10,             // Main deities
            33000000,       // Total deities in tradition
            "Brahman",
            true,
            "Varanasi",
            6,              // Schools of philosophy
            100
        )
    ),
    
    BUDDHISM(
        "Buddhism",
        "Agama Buddha",
        520000000,
        new ReligionCharacteristics(
            8,              // Eightfold Path
            45,             // Buddhist texts
            "Enlightenment",
            true,
            "Bodh Gaya",
            3,              // Main schools
            20
        )
    ),
    
    SIKHISM(
        "Sikhism",
        "Agama Sikh",
        30000000,
        new ReligionCharacteristics(
            5,              // Ks of Sikhism
            1430,           // Hymns in Guru Granth Sahib
            "Oneness of God",
            true,
            "Amritsar",
            1,
            5
        )
    ),
    
    // ============ POLYTHEISTIC/PAGAN RELIGIONS ============
    
    GREEK_POLYTHEISM(
        "Greek Polytheism",
        "Kepercayaan Yunani Kuno",
        0,
        new ReligionCharacteristics(
            12,             // Olympian deities
            12,
            "Multiple Gods",
            false,
            "Mount Olympus",
            3,
            15
        )
    ),
    
    NORSE_POLYTHEISM(
        "Norse Polytheism",
        "Kepercayaan Norse",
        0,
        new ReligionCharacteristics(
            12,             // Aesir and Vanir
            12,
            "Multiple Gods",
            false,
            "Asgard",
            2,
            10
        )
    ),
    
    EGYPTIAN_POLYTHEISM(
        "Egyptian Polytheism",
        "Kepercayaan Mesir Kuno",
        0,
        new ReligionCharacteristics(
            9,              // Ennead deities
            9,
            "Multiple Gods",
            true,
            "Heliopolis",
            3,
            20
        )
    ),
    
    CELTIC_POLYTHEISM(
        "Celtic Polytheism",
        "Kepercayaan Celtic",
        0,
        new ReligionCharacteristics(
            20,             // Celtic deities
            20,
            "Multiple Gods",
            true,
            "Tír na nÓg",
            4,
            15
        )
    ),
    
    SHINTO(
        "Shinto",
        "Agama Shinto",
        100000000,
        new ReligionCharacteristics(
            8000000,        // Kami (spirits)
            8000000,
            "Kami Worship",
            true,
            "Ise Shrine",
            2,
            100
        )
    ),
    
    // ============ NATIVE/INDIGENOUS RELIGIONS ============
    
    ANIMISM(
        "Animism",
        "Kepercayaan Animisme",
        300000000,
        new ReligionCharacteristics(
            0,              // Varies
            0,
            "Spirit Worship",
            true,
            "Natural Sacred Sites",
            10,
            50
        )
    ),
    
    // ============ MODERN/SYNCRETIC RELIGIONS ============
    
    BAHAISM(
        "Bahaism",
        "Agama Baha'i",
        8000000,
        new ReligionCharacteristics(
            19,             // Baha'i principles
            3,              // Holy books
            "Unity of Humanity",
            true,
            "Haifa",
            0,
            5
        )
    ),
    
    ZOROASTRIANISM(
        "Zoroastrianism",
        "Agama Zoroaster",
        200000,
        new ReligionCharacteristics(
            1,              // Ahura Mazda
            1,
            "Good vs Evil",
            true,
            "Fire Temple",
            2,
            3
        )
    ),
    
    // ============ CUSTOM USER-CREATED RELIGIONS ============
    
    CUSTOM(
        "Custom Religion",
        "Agama Khusus",
        0,
        new ReligionCharacteristics(0, 0, "Player-defined", false, "Player-defined", 0, 0)
    );
    
    public final String englishName;
    public final String indonesianName;
    public final int worldFollowers;
    public final ReligionCharacteristics characteristics;
    
    ReligionType(String englishName, String indonesianName, int worldFollowers, 
                 ReligionCharacteristics characteristics) {
        this.englishName = englishName;
        this.indonesianName = indonesianName;
        this.worldFollowers = worldFollowers;
        this.characteristics = characteristics;
    }
    
    public String getDisplayName(boolean indonesian) {
        return indonesian ? indonesianName : englishName;
    }
    
    /**
     * Inner class untuk karakteristik detail setiap agama
     */
    public static class ReligionCharacteristics {
        public final int primaryBelievCount;
        public final int holyTextCount;
        public final String coreBeliefs;
        public final boolean hasHolyCalendar;
        public final String primaryHolySite;
        public final int mainDenominations;
        public final int totalSects;
        
        public ReligionCharacteristics(int primaryBelievCount, int holyTextCount, 
                                       String coreBeliefs, boolean hasHolyCalendar,
                                       String primaryHolySite, int mainDenominations,
                                       int totalSects) {
            this.primaryBelievCount = primaryBelievCount;
            this.holyTextCount = holyTextCount;
            this.coreBeliefs = coreBeliefs;
            this.hasHolyCalendar = hasHolyCalendar;
            this.primaryHolySite = primaryHolySite;
            this.mainDenominations = mainDenominations;
            this.totalSects = totalSects;
        }
    }
    
    /**
     * Periksa apakah ini agama real-world
     */
    public boolean isRealWorldReligion() {
        return this != CUSTOM;
    }
    
    /**
     * Ambil bahasa default agama
     */
    public String getDefaultLanguage() {
        if (this == ARABIC_VARIANT) {
            return "ar";
        }
        return "en"; // Default English
    }
    
    /**
     * Konstanta untuk varian spesifik
     */
    public static final String ARABIC_VARIANT = "ar";
    public static final String INDONESIAN_VARIANT = "id";
    public static final String ENGLISH_VARIANT = "en";
}
