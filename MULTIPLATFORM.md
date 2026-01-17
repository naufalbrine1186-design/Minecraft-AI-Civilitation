# AI Civilization Mod - Multi-Platform Support

This project supports three popular Minecraft modding frameworks for versions **1.20.1 to 1.20.5**.

## Supported Platforms

### 1. Fabric
- **Framework**: Fabric Loader
- **Loader Version**: 0.14.24+
- **Minecraft Versions**: 1.20.1 - 1.20.5
- **Status**: ✅ Fully Supported

**Build Command**:
```bash
./gradlew :fabric:build
```

**Run Client**:
```bash
./gradlew :fabric:runClient
```

### 2. Forge
- **Framework**: Minecraft Forge
- **Forge Version**: 47.2.30+ (varies by MC version)
- **Minecraft Versions**: 1.20.1 - 1.20.5
- **Status**: ✅ Fully Supported

**Build Command**:
```bash
./gradlew :forge:build
```

**Run Client**:
```bash
./gradlew :forge:runClient
```

### 3. NeoForge
- **Framework**: NeoForge (successor to Forge)
- **NeoForge Version**: 20.4.157+ (varies by MC version)
- **Minecraft Versions**: 1.20.1 - 1.20.5
- **Status**: ✅ Fully Supported

**Build Command**:
```bash
./gradlew :neoforge:build
```

**Run Client**:
```bash
./gradlew :neoforge:runClient
```

---

## Project Structure

```
aicivilization/
├── core/                    # Shared core systems (all platforms)
│   ├── villager/           # AI, traits, needs, memory
│   ├── civilization/       # Settlements, eras, populations
│   ├── religion/           # Deity, miracles, faith
│   └── technology/         # Tech tree, progression
│
├── fabric/                  # Fabric-specific implementation
│   ├── src/main/java/      # Fabric entry points
│   ├── src/main/resources/ # fabric.mod.json
│   └── build.gradle        # Fabric build config
│
├── forge/                   # Forge-specific implementation
│   ├── src/main/java/      # Forge event handlers
│   ├── src/main/resources/ # mods.toml
│   └── build.gradle        # Forge build config
│
├── neoforge/               # NeoForge-specific implementation
│   ├── src/main/java/      # NeoForge event handlers
│   ├── src/main/resources/ # neoforge.mods.toml
│   └── build.gradle        # NeoForge build config
│
└── build.gradle            # Root multi-project config
```

---

## Building for Different Minecraft Versions

### Changing Minecraft Version

Edit `gradle.properties`:

```properties
# Change this line to target different versions
minecraft_version=1.20.1  # or 1.20.2, 1.20.3, 1.20.4, 1.20.5
```

Then update the corresponding versions for each framework from [VERSION_COMPATIBILITY.md](VERSION_COMPATIBILITY.md).

### Build All Platforms

```bash
# Build all three versions
./gradlew build

# Or build individual platforms
./gradlew :fabric:build
./gradlew :forge:build
./gradlew :neoforge:build
```

### Build Outputs

JAR files are generated in:
- Fabric: `fabric/build/libs/`
- Forge: `forge/build/libs/`
- NeoForge: `neoforge/build/libs/`

---

## Version Compatibility Matrix

| MC Version | Fabric | Forge | NeoForge |
|-----------|--------|-------|----------|
| 1.20.1    | ✅     | ✅    | ✅       |
| 1.20.2    | ✅     | ✅    | ✅       |
| 1.20.3    | ✅     | ✅    | ✅       |
| 1.20.4    | ✅     | ✅    | ✅       |
| 1.20.5    | ✅     | ✅    | ✅       |

See [VERSION_COMPATIBILITY.md](VERSION_COMPATIBILITY.md) for exact library versions.

---

## Platform-Specific Features

### Shared (All Platforms)
- ✅ Core AI Villager System
- ✅ Religion & Deity System
- ✅ Civilization Management
- ✅ Technology Tree (40+ techs)

### Fabric-Specific
- Uses Fabric Event API
- Fabric Mixin support (if needed)
- Custom item/block registration (upcoming)

### Forge-Specific
- Uses Forge Event Bus
- Forge Registry system
- Custom capabilities (upcoming)

### NeoForge-Specific
- NeoForge Event Bus
- NeoForge Registry
- Modern API design

---

## Development Workflow

### Setting Up Dev Environment

```bash
# Clone repository
git clone https://github.com/naufalbrine1186-design/Minecraft-AI-Civilitation.git
cd Minecraft-AI-Civilitation

# Generate IDE configuration
./gradlew genSources
./gradlew idea      # For IntelliJ IDEA
# or
./gradlew eclipse   # For Eclipse
```

### Running in IDE

**IntelliJ IDEA**:
1. Import as Gradle project
2. Right-click build.gradle → Load Gradle Project
3. Run configurations available in Gradle tool window

**Eclipse**:
1. File → Import → Gradle → Existing Gradle Project
2. Select repository root
3. Run as Gradle Build

### Testing All Platforms

```bash
# Test Fabric
./gradlew :fabric:test

# Test Forge
./gradlew :forge:test

# Test NeoForge
./gradlew :neoforge:test

# Test all
./gradlew test
```

---

## Architecture Notes

### Core Module (`core/`)
- Pure Java with no Minecraft dependencies
- Contains all game logic
- Used by all three framework implementations
- Easy to test independently

### Platform Modules (`fabric/`, `forge/`, `neoforge/`)
- Thin wrapper around core logic
- Handle framework-specific events
- Minimal framework-specific code
- Entry points and registration

### Benefits
- **Code Reuse**: 95% of code shared across platforms
- **Maintainability**: Bug fixes in core benefit all platforms
- **Testing**: Core logic testable without Minecraft
- **Flexibility**: Easy to add new platforms

---

## Troubleshooting

### Build Failures

**Gradle Sync Issues**:
```bash
./gradlew clean
./gradlew build
```

**Java Version Issues**:
Ensure Java 17+ is installed:
```bash
java -version
```

**Missing Dependencies**:
```bash
./gradlew build --refresh-dependencies
```

### Runtime Issues

**Forge won't launch**:
- Check `mods.toml` syntax
- Ensure Forge version matches MC version

**NeoForge crashes**:
- Verify `neoforge.mods.toml` formatting
- Check access transformer syntax

**Fabric errors**:
- Ensure `fabric.mod.json` is valid JSON
- Check mixin configurations

---

## Release Process

To release for all platforms:

```bash
# Update version in gradle.properties
# Update CHANGELOG

# Build all platforms
./gradlew clean build

# JAR files ready in build/libs directories
# Upload to respective platforms (Modrinth, CurseForge, etc.)
```

---

## Contributing

Contributions are welcome for:
- ✅ Core system improvements (shared by all)
- ✅ Bug fixes
- ✅ New features
- ✅ Documentation
- ✅ Platform-specific optimizations

See [CONTRIBUTING.md](CONTRIBUTING.md) for guidelines.

---

## License

MIT License - Free for all uses

---

## Helpful Links

- **Fabric Documentation**: https://fabricmc.net/wiki/
- **Forge Documentation**: https://docs.minecraftforge.net/
- **NeoForge Documentation**: https://docs.neoforged.net/
- **Minecraft Wiki**: https://minecraft.wiki/

---

**Multi-Platform AI Civilization - Build your world on any framework!**
