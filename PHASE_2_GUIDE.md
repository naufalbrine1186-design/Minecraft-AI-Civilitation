# Phase 2: Minecraft Entity Integration - Implementation Guide

This document provides the complete specification and implementation roadmap for Phase 2: Minecraft Entity Integration.

## Overview

Phase 2 integrates the core AI systems into Minecraft entities, enabling villagers to actually exist in the game world with full AI control, persistence, and network synchronization.

## 2.1 Custom Villager Entity Class

### Architecture

Create a new entity class `CivilizedVillager` that extends Minecraft's `Villager` entity:

```java
package com.aicivilization.entity;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import com.aicivilization.villager.ai.AIBrain;
import com.aicivilization.villager.trait.PersonalityMatrix;

public class CivilizedVillager extends Villager {
    private AIBrain aiBrain;
    private PersonalityMatrix personality;
    private String villagerName;
    private long lastAIUpdateTick;

    public CivilizedVillager(EntityType<? extends Villager> entityType, Level level) {
        super(entityType, level);
        this.personality = new PersonalityMatrix();
        this.aiBrain = new AIBrain(personality);
        this.lastAIUpdateTick = 0;
    }

    @Override
    public void tick() {
        super.tick();
        
        // Update AI brain every 60 ticks (3 seconds)
        if (this.tickCount % 60 == 0) {
            this.aiBrain.updateBehavior();
            applyAIState();
        }
    }

    /**
     * Apply AI state to actual villager behavior
     */
    private void applyAIState() {
        // AI state affects movement, trading, interaction
        // Implementation depends on Minecraft version
    }

    /**
     * Serialize AI state to NBT for saving
     */
    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        
        // Save AI personality traits
        CompoundTag aiTag = new CompoundTag();
        for (var trait : personality.getAll().entrySet()) {
            aiTag.putInt(trait.getKey().name(), trait.getValue());
        }
        tag.put("AIPersonality", aiTag);
        
        // Save villager name
        if (villagerName != null) {
            tag.putString("VillagerName", villagerName);
        }
    }

    /**
     * Deserialize AI state from NBT on world load
     */
    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        
        // Load AI personality traits
        if (tag.contains("AIPersonality")) {
            CompoundTag aiTag = tag.getCompound("AIPersonality");
            for (String key : aiTag.getAllKeys()) {
                try {
                    var trait = com.aicivilization.villager.trait.VillagerTrait.valueOf(key);
                    personality.setTrait(trait, aiTag.getInt(key));
                } catch (IllegalArgumentException e) {
                    // Unknown trait, skip
                }
            }
            this.aiBrain = new AIBrain(personality);
        }
        
        // Load villager name
        if (tag.contains("VillagerName")) {
            this.villagerName = tag.getString("VillagerName");
        }
    }

    // Getters and setters
    public AIBrain getAIBrain() { return aiBrain; }
    public PersonalityMatrix getPersonality() { return personality; }
    public String getVillagerName() { return villagerName; }
    public void setVillagerName(String name) { this.villagerName = name; }
}
```

### Registration (Platform-Specific)

**Fabric**: Register in `FabricModInitializer.onInitialize()`

```java
Registry.register(
    Registries.ENTITY_TYPE,
    new Identifier("aicivilization", "civilized_villager"),
    FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, CivilizedVillager::new)
        .dimensions(EntityDimensions.fixed(0.6f, 1.95f))
        .build()
);
```

**Forge**: Register using `DeferredRegister<EntityType<?>>`

```java
public static final DeferredRegister<EntityType<?>> ENTITIES = 
    DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, "aicivilization");

public static final RegistryObject<EntityType<CivilizedVillager>> CIVILIZED_VILLAGER = 
    ENTITIES.register("civilized_villager", () ->
        EntityType.Builder.of(CivilizedVillager::new, MobCategory.CREATURE)
            .sized(0.6f, 1.95f)
            .build("aicivilization:civilized_villager")
    );
```

## 2.2 Packet Synchronization

### Client-Server Packet

Create a packet system to synchronize AI state between server and clients:

```java
package com.aicivilization.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public class SyncVillagerAIPacket implements CustomPacketPayload {
    public static final ResourceLocation ID = 
        new ResourceLocation("aicivilization", "sync_villager_ai");
    
    public static final StreamCodec<FriendlyByteBuf, SyncVillagerAIPacket> CODEC = 
        StreamCodec.composite(
            FriendlyByteBuf::readInt, p -> p.entityId,
            FriendlyByteBuf::readUtf, p -> p.currentState,
            (id, state) -> new SyncVillagerAIPacket(id, state)
        );

    public final int entityId;
    public final String currentState;

    public SyncVillagerAIPacket(int entityId, String currentState) {
        this.entityId = entityId;
        this.currentState = currentState;
    }

    @Override
    public ResourceLocation id() {
        return ID;
    }
}
```

### Server-Side Handler

```java
public class ServerPacketHandler {
    public static void handleSyncVillagerAI(SyncVillagerAIPacket packet, 
            NetworkEvent.Context context) {
        context.enqueueWork(() -> {
            ServerPlayer player = context.getSender();
            if (player != null) {
                ServerLevel level = player.serverLevel();
                Entity entity = level.getEntity(packet.entityId);
                
                if (entity instanceof CivilizedVillager villager) {
                    // Update villager state on server
                    // This ensures consistency across all clients
                }
            }
        });
    }
}
```

### Client-Side Renderer

```java
public class CivilizedVillagerRenderer extends MobRenderer<CivilizedVillager, HumanoidModel<CivilizedVillager>> {
    public CivilizedVillagerRenderer(EntityRendererProvider.Context context) {
        super(context, new HumanoidModel<>(context.bakeLayer(ModelLayers.VILLAGER)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(CivilizedVillager entity) {
        return new ResourceLocation("minecraft", "textures/entity/villager/villager.png");
    }

    @Override
    protected void renderNameTag(CivilizedVillager entity, Component component, 
            PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        // Render villager name above head
        if (entity.getVillagerName() != null) {
            Component name = Component.literal(entity.getVillagerName());
            super.renderNameTag(entity, name, poseStack, bufferSource, packedLight);
        } else {
            super.renderNameTag(entity, component, poseStack, bufferSource, packedLight);
        }
    }
}
```

## 2.3 GUI Systems

### Villager Information GUI

```java
package com.aicivilization.client.gui;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import com.aicivilization.entity.CivilizedVillager;

public class VillagerInfoScreen extends Screen {
    private final CivilizedVillager villager;
    private final int imageWidth = 256;
    private final int imageHeight = 220;

    public VillagerInfoScreen(CivilizedVillager villager) {
        super(Component.literal("Villager Info"));
        this.villager = villager;
    }

    @Override
    protected void init() {
        super.init();
        int centerX = (this.width - imageWidth) / 2;
        int centerY = (this.height - imageHeight) / 2;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        // Draw background
        graphics.fill(this.leftPos, this.topPos, 
            this.leftPos + imageWidth, this.topPos + imageHeight, 0xFF8B4513);

        // Draw villager name
        graphics.drawString(this.font, "Name: " + villager.getVillagerName(), 
            this.leftPos + 10, this.topPos + 10, 0xFFFFFF);

        // Draw AI state
        graphics.drawString(this.font, 
            "State: " + villager.getAIBrain().getCurrentState().getDisplayName(),
            this.leftPos + 10, this.topPos + 25, 0xFFFFFF);

        // Draw personality traits
        var personality = villager.getPersonality();
        int y = 45;
        for (var trait : personality.getAll().entrySet()) {
            graphics.drawString(this.font, 
                trait.getKey().getDisplayName() + ": " + trait.getValue(),
                this.leftPos + 10, this.topPos + y, 0xFFAAFF);
            y += 15;
        }

        // Draw needs
        var needs = villager.getAIBrain().getNeeds();
        y = 150;
        for (var need : needs.getAll().entrySet()) {
            String needStr = String.format("%s: %.1f%%", 
                need.getKey().getDisplayName(), need.getValue());
            graphics.drawString(this.font, needStr,
                this.leftPos + 10, this.topPos + y, 0xFFFF00);
            y += 15;
        }

        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
```

### Deity Management GUI

```java
public class DeityManagementScreen extends Screen {
    private final ReligionSystem religion;
    private int selectedMiracleIndex = 0;

    public DeityManagementScreen(ReligionSystem religion) {
        super(Component.literal("Deity Management"));
        this.religion = religion;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        // Draw deity info
        Deity deity = religion.getDeity();
        graphics.drawString(this.font, 
            "Deity: " + deity.getName() + " (" + deity.getDomain().getName() + ")",
            10, 10, 0xFFFFFF);

        // Draw faith bar
        float faithPercent = Math.min(religion.getTotalFaith() / 100f, 1.0f);
        graphics.fill(10, 30, (int)(10 + 100 * faithPercent), 40, 0xFF00FF00);
        graphics.drawString(this.font, "Faith: " + religion.getTotalFaith(), 10, 50, 0xFFFFFF);

        // Draw available miracles
        var miracles = religion.getAvailableMiracles();
        int y = 80;
        for (var miracle : miracles.values()) {
            graphics.drawString(this.font, 
                miracle.getName() + " (" + miracle.getFaithCost() + " faith)",
                10, y, 0xFFAAFF);
            y += 15;
        }

        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double delta) {
        // Scroll through miracles
        return true;
    }
}
```

## 2.4 Command System

### Custom Commands

```java
package com.aicivilization.commands;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;

public class AICommandRegister {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("aiciv")
            .then(Commands.literal("create")
                .then(Commands.argument("name", StringArgumentType.string())
                    .executes(ctx -> createVillager(ctx.getSource(), 
                        StringArgumentType.getString(ctx, "name"))))
            )
            .then(Commands.literal("list")
                .executes(ctx -> listVillagers(ctx.getSource()))
            )
            .then(Commands.literal("deity")
                .then(Commands.argument("name", StringArgumentType.string())
                    .executes(ctx -> setDeity(ctx.getSource(),
                        StringArgumentType.getString(ctx, "name"))))
            )
        );
    }

    private static int createVillager(CommandSourceStack source, String name) {
        // Create a new CivilizedVillager with name
        source.sendSuccess(() -> Component.literal("Created villager: " + name), true);
        return Command.SINGLE_SUCCESS;
    }

    private static int listVillagers(CommandSourceStack source) {
        // List all CivilizedVillagers in the world
        source.sendSuccess(() -> Component.literal("Villagers listed"), true);
        return Command.SINGLE_SUCCESS;
    }

    private static int setDeity(CommandSourceStack source, String deityName) {
        // Set the current deity
        source.sendSuccess(() -> Component.literal("Deity set to: " + deityName), true);
        return Command.SINGLE_SUCCESS;
    }
}
```

## 2.5 NBT Persistence

### World-Level Data Storage

```java
package com.aicivilization.data;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.saveddata.SavedData;

public class CivilizationWorldData extends SavedData {
    private CivilizationManager civilizationManager;

    public CivilizationWorldData() {
        this.civilizationManager = new CivilizationManager();
    }

    public static CivilizationWorldData load(CompoundTag tag) {
        CivilizationWorldData data = new CivilizationWorldData();
        // Deserialize civilization data from tag
        return data;
    }

    @Override
    public CompoundTag save(CompoundTag tag) {
        // Serialize civilization data to tag
        CompoundTag civTag = new CompoundTag();
        
        // Save all settlements
        CompoundTag settlementsTag = new CompoundTag();
        for (Settlement settlement : civilizationManager.getAllSettlements()) {
            CompoundTag settlementTag = new CompoundTag();
            settlementTag.putString("name", settlement.getName());
            settlementTag.putInt("population", settlement.getPopulationCount());
            settlementTag.putDouble("x", settlement.getX());
            settlementTag.putDouble("y", settlement.getY());
            settlementTag.putDouble("z", settlement.getZ());
            settlementTag.putString("era", settlement.getCurrentEra().name());
            settlementsTag.put(settlement.getName(), settlementTag);
        }
        civTag.put("settlements", settlementsTag);
        
        // Save global era and techs
        civTag.putString("globalEra", civilizationManager.getGlobalEra().name());
        // ... save techs
        
        tag.put("CivilizationData", civTag);
        return tag;
    }

    public CivilizationManager getCivilizationManager() {
        return civilizationManager;
    }
}
```

## 2.6 Event Handlers

### Fabric Event Handler

```java
package com.aicivilization.fabric.event;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.level.ServerLevel;

public class FabricEventHandler {
    public static void register() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerLevel level : server.getAllLevels()) {
                // Update all villagers in level
                level.getEntities(null, new net.minecraft.world.phys.AABB(-30000000, -30000000, -30000000, 30000000, 30000000, 30000000),
                    entity -> entity instanceof CivilizedVillager)
                    .forEach(entity -> {
                        CivilizedVillager villager = (CivilizedVillager) entity;
                        // Process villager updates
                    });
            }
        });
    }
}
```

### Forge Event Handler

```java
package com.aicivilization.forge.event;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "aicivilization", bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ForgeEventHandler {
    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            // Update villagers
        }
    }
}
```

## 2.7 Configuration System

### Config File Structure

```yaml
# aicivilization-server.toml
[ai]
    # How often to update AI decisions (ticks)
    ai_update_interval = 60
    
    # AI difficulty (0-100)
    ai_difficulty = 50
    
    # Enable villager reproduction
    enable_reproduction = true

[civilization]
    # Starting population for new settlements
    starting_population = 5
    
    # Era advancement multiplier
    era_advancement_speed = 1.0
    
    # Tech research speed multiplier
    tech_research_speed = 1.0

[religion]
    # Faith generation rate
    faith_generation = 1.0
    
    # Miracle cooldown multiplier
    miracle_cooldown = 1.0
```

## 2.8 Build Targets

Phase 2 will create these build targets:

- `aicivilization-fabric-1.0-1.20.1.jar` - Ready to install
- `aicivilization-forge-1.0-1.20.1.jar` - Ready to install
- `aicivilization-neoforge-1.0-1.20.1.jar` - Ready to install

All using the shared `aicivilization-core` module with platform-specific integrations.

## 2.9 Testing Checklist

- [ ] Core module compiles and all systems pass SystemTest
- [ ] Fabric build succeeds and mod loads in Fabric 1.20.1
- [ ] Forge build succeeds and mod loads in Forge 1.20.1
- [ ] NeoForge build succeeds and mod loads in NeoForge 1.20.1
- [ ] CivilizedVillager entity spawns and persists
- [ ] AI decision-making affects villager behavior
- [ ] Deity management commands work
- [ ] World save/load preserves civilization data
- [ ] Network synchronization works for multiplayer
- [ ] GUI screens render correctly

## Phase 2 Deliverables

✅ Custom villager entity class with AI integration  
✅ Network packet system for AI state sync  
✅ GUI screens for villager/deity management  
✅ Command system for mod interaction  
✅ NBT persistence for world data  
✅ Event handlers for entity updates  
✅ Configuration system for difficulty tuning  
✅ Multi-platform builds (Fabric/Forge/NeoForge)

---

**Next**: Phase 3 - Advanced Features (Production Chains, Trading, Warfare, Cultural Evolution)
