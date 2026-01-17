package com.aicivilization.test;

import com.aicivilization.civilization.CivilizationManager;
import com.aicivilization.civilization.Settlement;
import com.aicivilization.religion.Deity;
import com.aicivilization.religion.DeityDomain;
import com.aicivilization.religion.ReligionSystem;
import com.aicivilization.technology.TechnologyTree;
import com.aicivilization.villager.ai.AIBrain;
import com.aicivilization.villager.trait.PersonalityMatrix;
import com.aicivilization.villager.trait.VillagerTrait;

import java.util.HashMap;
import java.util.Map;

/**
 * Demonstrasi dan test untuk semua core systems
 */
public class SystemTest {
	public static void main(String[] args) {
		System.out.println("=== AI Civilization Core Systems Test ===\n");

		// Test 1: Villager AI System
		testVillagerAI();

		System.out.println("\n" + "=".repeat(50) + "\n");

		// Test 2: Religion System
		testReligionSystem();

		System.out.println("\n" + "=".repeat(50) + "\n");

		// Test 3: Civilization & Settlement System
		testCivilizationSystem();

		System.out.println("\n" + "=".repeat(50) + "\n");

		// Test 4: Technology Tree
		testTechnologyTree();
	}

	private static void testVillagerAI() {
		System.out.println("TEST 1: Villager AI System");
		System.out.println("-".repeat(40));

		// Create villager dengan custom personality
		Map<VillagerTrait, Integer> traits = new HashMap<>();
		traits.put(VillagerTrait.AGGRESSIVE, 75);
		traits.put(VillagerTrait.INNOVATIVE, 85);
		traits.put(VillagerTrait.RELIGIOUS, 40);
		traits.put(VillagerTrait.SOCIAL, 60);
		traits.put(VillagerTrait.AMBITIOUS, 80);

		PersonalityMatrix personality = new PersonalityMatrix(traits);
		AIBrain brain = new AIBrain(personality);

		System.out.println("\n1. Villager Personality:");
		System.out.println(personality);

		System.out.println("\n2. Villager Needs:");
		System.out.println(brain.getNeeds());

		System.out.println("\n3. Making decisions...");
		for (int i = 0; i < 5; i++) {
			brain.updateBehavior();
			System.out.println("Decision " + (i + 1) + ": " + brain.getCurrentState().getDisplayName());
		}

		System.out.println("\n4. Memory System:");
		brain.getMemory().rememberShortTerm("last_meal", "wheat_bread", 80);
		brain.getMemory().rememberLongTerm("birth_settlement", "Village A", 75);
		System.out.println("Total memories: " + brain.getMemory().getMemoryCount());
		System.out.println("Last meal memory: " + brain.getMemory().recall("last_meal"));
		System.out.println("Birth settlement: " + brain.getMemory().recall("birth_settlement"));

		System.out.println("\n5. Full AI Brain Status:");
		System.out.println(brain);
	}

	private static void testReligionSystem() {
		System.out.println("TEST 2: Religion & Deity System");
		System.out.println("-".repeat(40));

		// Create deity
		Deity deity = new Deity("Aethermoor", DeityDomain.NATURE);
		deity.setDescription("Goddess of the wild nature and growth");
		deity.addCommandment("Protect the forests");
		deity.addCommandment("Honor all living creatures");
		deity.addFollower(50);

		System.out.println("\n1. Created Deity:");
		System.out.println(deity);

		// Create religion system
		ReligionSystem religion = new ReligionSystem(deity);

		System.out.println("\n2. Available Miracles:");
		for (var miracle : religion.getAvailableMiracles().values()) {
			System.out.println("- " + miracle.getName() + " (Cost: " + miracle.getFaithCost() 
				+ " faith, Cooldown: " + miracle.getCooldownSeconds() + "s)");
		}

		System.out.println("\n3. Initial Faith: " + religion.getTotalFaith());
		religion.addFaith(100);
		System.out.println("After adding 100 faith: " + religion.getTotalFaith());

		System.out.println("\n4. Casting Miracle:");
		if (religion.castMiracle("bless_crops")) {
			System.out.println("Successfully cast 'Bless Crops'");
			System.out.println("Remaining faith: " + religion.getTotalFaith());
		}

		System.out.println("\n5. Full Religion System:");
		System.out.println(religion);
	}

	private static void testCivilizationSystem() {
		System.out.println("TEST 3: Civilization Management");
		System.out.println("-".repeat(40));

		CivilizationManager civilManager = new CivilizationManager();

		System.out.println("\n1. Creating settlements...");
		Settlement village1 = civilManager.createSettlement("Greenfield", 100, 64, 150);
		Settlement village2 = civilManager.createSettlement("Stonehold", -200, 70, 300);
		Settlement city1 = civilManager.createSettlement("Metropolis", 500, 75, 500);

		System.out.println("Village 1: " + village1);
		System.out.println("Village 2: " + village2);
		System.out.println("City 1: " + city1);

		System.out.println("\n2. Resource management:");
		village1.addResource("food", 150);
		village1.addResource("wood", 200);
		System.out.println("Greenfield resources: " + village1.getResources());

		System.out.println("\n3. Population growth:");
		village1.addPopulation(10);
		System.out.println("Greenfield population: " + village1.getPopulationCount());

		System.out.println("\n4. Technology discovery:");
		civilManager.discoverTech("fire_mastery");
		civilManager.discoverTech("agriculture");
		System.out.println("Global techs: " + civilManager.getGlobalTechs());

		System.out.println("\n5. Era progression:");
		System.out.println("Current era: " + civilManager.getGlobalEra().getDisplayName());

		System.out.println("\n6. Full Civilization Status:");
		System.out.println(civilManager);
	}

	private static void testTechnologyTree() {
		System.out.println("TEST 4: Technology Tree System");
		System.out.println("-".repeat(40));

		TechnologyTree techTree = new TechnologyTree();

		System.out.println("\n1. Total technologies: " + techTree.getTotalTechCount());

		System.out.println("\n2. Technologies by era:");
		for (var era : new com.aicivilization.civilization.CivilizationEra[]{
			com.aicivilization.civilization.CivilizationEra.PREHISTORIC,
			com.aicivilization.civilization.CivilizationEra.TRIBAL,
			com.aicivilization.civilization.CivilizationEra.CLASSICAL,
			com.aicivilization.civilization.CivilizationEra.MEDIEVAL
		}) {
			var techs = techTree.getTechsByEra(era);
			System.out.println(era.getDisplayName() + ": " + techs.size() + " techs");
			for (var tech : techs) {
				System.out.println("  - " + tech.getName() + " (" + tech.getResearchTimeHours() + "h)");
			}
		}

		System.out.println("\n3. Tech details (Agriculture):");
		techTree.getTech("agriculture").ifPresent(tech -> {
			System.out.println("Name: " + tech.getName());
			System.out.println("Description: " + tech.getDescription());
			System.out.println("Prerequisites: " + tech.getPrerequisites());
			System.out.println("Resources: " + tech.getResourceCost());
		});

		System.out.println("\n4. Accessible techs (at TRIBAL era, no tech discovered):");
		var accessible = techTree.getAccessibleTechs(
			java.util.Set.of(),
			com.aicivilization.civilization.CivilizationEra.TRIBAL
		);
		for (var tech : accessible) {
			System.out.println("- " + tech.getName());
		}
	}
}
