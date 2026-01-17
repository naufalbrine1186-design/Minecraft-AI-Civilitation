# Installation Guide - Multi-Platform

This guide covers installation for all three supported platforms: **Fabric, Forge, and NeoForge**.

## 📋 Requirements

- **Java**: Version 17 or higher
- **Minecraft Launcher**: Latest version
- **Minecraft Version**: 1.20.1 - 1.20.5

## 🎯 Quick Installation

### Step 1: Choose Your Platform

Decide which modding framework you want to use:
- **Fabric** - Lightweight, modular, fast development
- **Forge** - Feature-rich, most mods available
- **NeoForge** - Modern successor to Forge, improved design

### Step 2: Install Framework

#### Fabric Installation
1. Download [Fabric Installer](https://fabricmc.net/use/installer/)
2. Run installer, select Minecraft version (1.20.1 - 1.20.5)
3. Click "Install"
4. Done! Fabric Loader is installed

#### Forge Installation
1. Download [Forge Installer](https://files.minecraftforge.net/net/minecraftforge/forge/)
2. Select your Minecraft version
3. Run the installer with "Install client" selected
4. Done! Forge is installed

#### NeoForge Installation
1. Download [NeoForge](https://neoforged.net/)
2. Run installer, select Minecraft version
3. Select "Install client"
4. Done! NeoForge is installed

### Step 3: Install AI Civilization Mod

1. **Download JAR File**
   - Choose correct version for your platform and MC version
   - Download from Releases page

2. **Locate Mods Folder**
   - Windows: `%APPDATA%\.minecraft\mods`
   - macOS: `~/Library/Application Support/minecraft/mods`
   - Linux: `~/.minecraft/mods`

3. **Place JAR File**
   - Copy downloaded JAR to mods folder
   - No other installation needed!

4. **Launch Minecraft**
   - Open Minecraft Launcher
   - Select the installed profile (Fabric/Forge/NeoForge)
   - Click Play
   - Wait for mod to load

### Step 4: Verify Installation

In-game:
1. Open chat with `T` key
2. Type `/modinfo` or check mod list in pause menu
3. Look for "AI Civilization" in mod list
4. Green checkmark = Successfully installed ✅

## 🔧 Build from Source

If you prefer to compile the mod yourself:

### Prerequisites
- Git installed
- Java 17+ JDK
- Gradle (included via gradlew)

### Build Steps

```bash
# Clone repository
git clone https://github.com/naufalbrine1186-design/Minecraft-AI-Civilitation.git
cd Minecraft-AI-Civilitation

# Clean build
./gradlew clean

# Build specific platform
./gradlew :fabric:build      # For Fabric
./gradlew :forge:build       # For Forge
./gradlew :neoforge:build    # For NeoForge

# Or build all platforms
./gradlew build
```

JAR files will be in:
- Fabric: `fabric/build/libs/`
- Forge: `forge/build/libs/`
- NeoForge: `neoforge/build/libs/`

Copy the JAR to your mods folder as in Step 3 above.

## 🎮 Running in Development

To run the mod directly from IDE for development:

### Fabric
```bash
./gradlew :fabric:runClient
```

### Forge
```bash
./gradlew :forge:runClient
```

### NeoForge
```bash
./gradlew :neoforge:runClient
```

This launches Minecraft with the mod loaded for testing.

## 📦 Version Selection

The mod supports **5 Minecraft versions**. Choose based on your game version:

| Game Version | Mod Version | Download |
|-------------|------------|----------|
| Minecraft 1.20.1 | aicivilization-1.0-1.20.1 | Latest stable |
| Minecraft 1.20.2 | aicivilization-1.0-1.20.2 | Latest stable |
| Minecraft 1.20.3 | aicivilization-1.0-1.20.3 | Latest stable |
| Minecraft 1.20.4 | aicivilization-1.0-1.20.4 | Latest stable |
| Minecraft 1.20.5 | aicivilization-1.0-1.20.5 | Latest stable |

## ⚙️ Configuration (Optional)

Configuration files are located in:
```
.minecraft/config/aicivilization/
```

Currently no configuration needed - all systems work with defaults.

Future versions will support:
- AI difficulty levels
- Tech progression speed
- Civilization growth rates
- Deity miracle costs

## 🐛 Troubleshooting

### "Mod not loading"

**Fabric**:
- Check `fabric.mod.json` is in JAR
- Verify Fabric Loader version in `fabric.mod.json`
- Ensure Java 17+

**Forge**:
- Check `mods.toml` is valid
- Verify Forge version matches MC version
- Delete old mods, reinstall

**NeoForge**:
- Check `neoforge.mods.toml` syntax
- Verify NeoForge installation
- Check logs in `.minecraft/logs/`

### "Mod crashes on startup"

1. Check crash log: `.minecraft/logs/latest.log`
2. Look for error messages
3. Common issues:
   - Wrong Java version (need 17+)
   - Wrong Minecraft version
   - Conflicting mods

### "Cannot find mods folder"

Show hidden files/folders:
- Windows: View tab → Check "Hidden items"
- macOS: Press Cmd+Shift+. in Finder
- Linux: Should be visible in home directory

## 🌐 Platform Comparison

### Fabric
- ✅ Lightweight
- ✅ Fast development
- ✅ Good documentation
- ✅ Growing mod ecosystem
- ⚠️ Fewer mods than Forge (historically)

### Forge
- ✅ Most popular
- ✅ Largest mod ecosystem
- ✅ Many server hosting options
- ✅ Stable and reliable
- ⚠️ Heavier than Fabric
- ⚠️ Slower updates after MC releases

### NeoForge
- ✅ Modern codebase
- ✅ Better architecture
- ✅ Successor to Forge
- ✅ Active development
- ⚠️ Newer (smaller ecosystem)
- ⚠️ Less server support (growing)

## 💡 Which Platform Should I Choose?

- **Playing Singleplayer**: Fabric (lightweight)
- **Playing on Multiplayer Server**: Forge (most servers support)
- **Want Latest Tech**: NeoForge
- **Maximum Mods**: Forge
- **Want Lightweight**: Fabric

## 📝 Updating the Mod

When new versions released:

1. **Check Version**: Compare installed vs latest
2. **Back Up Worlds**: Save important worlds
3. **Remove Old JAR**: Delete old mod file from mods folder
4. **Install New JAR**: Add new version to mods folder
5. **Restart Launcher**: Minecraft will update

Most updates are backward compatible with existing worlds!

## 🆘 Getting Help

If you encounter issues:

1. **Check Logs**: Look in `.minecraft/logs/latest.log`
2. **Search Issues**: https://github.com/naufalbrine1186-design/Minecraft-AI-Civilitation/issues
3. **Create Issue**: Include:
   - Platform (Fabric/Forge/NeoForge)
   - Minecraft version
   - Java version
   - Full error log
   - Steps to reproduce

## 📚 Next Steps

Once installed:

1. **Explore the Systems**: Read documentation in `/docs`
2. **Experiment**: Create civilizations and test mechanics
3. **Report Bugs**: Help us improve
4. **Suggest Features**: Tell us what you'd like to see
5. **Share Creations**: Show your civilizations!

---

**Happy modding! Welcome to AI Civilization! 👑✨**
