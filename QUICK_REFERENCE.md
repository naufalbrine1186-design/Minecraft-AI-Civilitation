# Quick Reference: Multi-Platform Mod Setup

This is a quick reference guide for the Minecraft AI Civilization Mod's multi-platform structure.

## 📋 Structure Overview

```
aicivilization/
├── core/                      # Shared core systems (ALL platforms use this)
│   ├── build.gradle
│   └── src/main/java/com/aicivilization/
│       ├── villager/          # AI, traits, needs, memory
│       ├── civilization/      # Settlements, eras, population
│       ├── religion/          # Deity, miracles, faith
│       └── technology/        # Tech tree, progression
│
├── fabric/                    # Fabric platform (MC 1.20.1-1.20.5)
│   ├── build.gradle
│   └── src/main/...
│
├── forge/                     # Forge platform (MC 1.20.1-1.20.5)
│   ├── build.gradle
│   └── src/main/...
│
└── neoforge/                  # NeoForge platform (MC 1.20.1-1.20.5)
    ├── build.gradle
    └── src/main/...
```

## 🔧 Build Commands

```bash
# Build ALL platforms (Fabric, Forge, NeoForge)
./gradlew build

# Build SPECIFIC platform only
./gradlew :fabric:build
./gradlew :forge:build
./gradlew :neoforge:build

# Run DEV CLIENT
./gradlew :fabric:runClient
./gradlew :forge:runClient
./gradlew :neoforge:runClient

# Clean and rebuild
./gradlew clean build

# Build with specific Minecraft version (edit gradle.properties first)
./gradlew build
```

## 🎯 Selecting Minecraft Version

Edit `gradle.properties` and change:

```properties
minecraft_version=1.20.1    # Change to 1.20.2, 1.20.3, 1.20.4, or 1.20.5

# For Fabric: automatically uses correct version from gradle.properties
fabric_version=0.84.0+1.20.1  # Will be handled by settings

# For Forge: update to version for your MC version
# 1.20.1 → 47.2.30
# 1.20.2 → 48.0.0
# 1.20.3 → 49.0.0
# 1.20.4 → 49.1.0
# 1.20.5 → 49.2.0

# For NeoForge: update to version for your MC version
# 1.20.1 → 20.4.157
# 1.20.2 → 20.4.190
# 1.20.3 → 20.4.227
# 1.20.4 → 20.5.0
# 1.20.5 → 20.5.55
```

## 🧪 Testing

```bash
# Test that core systems compile
./gradlew :core:build

# Test each platform individually
./gradlew :fabric:build --info
./gradlew :forge:build --info
./gradlew :neoforge:build --info

# Run live tests with dev client
./gradlew :forge:runClient

# Check for errors/warnings
./gradlew build --stacktrace
```

## 📁 Common Tasks

### Adding Code to Core Systems
- Add classes to: `core/src/main/java/com/aicivilization/[system]/`
- Automatically available to all 3 platforms
- No framework dependencies allowed

### Adding Platform-Specific Code
- Fabric: `fabric/src/main/java/com/aicivilization/...`
- Forge: `forge/src/main/java/com/aicivilization/forge/...`
- NeoForge: `neoforge/src/main/java/com/aicivilization/neoforge/...`

### Accessing Core from Platform Modules
All platform modules have `core` as a dependency:
```java
import com.aicivilization.villager.*;  // From core module
import com.aicivilization.religion.*;  // From core module
```

## 🎓 Gradle Multi-Project Basics

The project uses Gradle's multi-project build system:

**Benefits**:
- Shared code in `core` module (no duplication)
- Platform-specific code isolated (clean separation)
- Single build command builds all platforms
- Easy to add new platforms

**Dependency Flow**:
```
fabric → core
forge  → core
neoforge → core
```

All three platforms depend on `core`, so changes to core benefit all platforms.

## 📊 Output Artifacts

After building, find JARs in:

```
core/build/libs/
├── aicivilization-core-0.1.0.jar

fabric/build/libs/
├── aicivilization-fabric-0.1.0.jar
├── aicivilization-fabric-0.1.0-sources.jar

forge/build/libs/
├── aicivilization-forge-0.1.0.jar
├── aicivilization-forge-0.1.0-sources.jar

neoforge/build/libs/
├── aicivilization-neoforge-0.1.0.jar
├── aicivilization-neoforge-0.1.0-sources.jar
```

## ⚙️ Configuration Files

| File | Purpose |
|------|---------|
| `settings.gradle` | Defines all subprojects |
| `build.gradle` | Root config, repositories, versions |
| `gradle.properties` | Version numbers, base settings |
| `core/build.gradle` | Core module config |
| `fabric/build.gradle` | Fabric-specific config |
| `forge/build.gradle` | Forge-specific config |
| `neoforge/build.gradle` | NeoForge-specific config |

## 🔍 Troubleshooting

### Build fails with "Module X not found"
- Ensure `settings.gradle` includes all modules
- Check `build.gradle` dependencies

### Platform won't compile
- Check correct Minecraft/framework version in `gradle.properties`
- See [VERSION_COMPATIBILITY.md](VERSION_COMPATIBILITY.md)

### Tests failing
- Ensure Java 17+: `java -version`
- Clean rebuild: `./gradlew clean build`

### IDE not recognizing modules
- Refresh Gradle: Right-click project → Gradle → Refresh

## 📖 Full Documentation

- [MULTIPLATFORM.md](MULTIPLATFORM.md) - Detailed architecture guide
- [INSTALL.md](INSTALL.md) - Installation instructions
- [VERSION_COMPATIBILITY.md](VERSION_COMPATIBILITY.md) - Version matrix
- [IMPLEMENTATION_STATUS.md](IMPLEMENTATION_STATUS.md) - Feature status

## 🚀 Next Phase

After Phase 1 setup is complete, Phase 2 will add:
- Custom villager entity classes
- Packet synchronization
- GUI interfaces
- Command system
- NBT save/load

---

**For complete information, see**: [MULTIPLATFORM.md](MULTIPLATFORM.md)
