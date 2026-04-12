package com.narxoz.rpg;

import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.boss.DungeonBoss;
import com.narxoz.rpg.engine.DungeonEngine;
import com.narxoz.rpg.engine.EncounterResult;
import com.narxoz.rpg.strategy.*;
import com.narxoz.rpg.observer.*;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║     THE CURSED DUNGEON - BOSS ENCOUNTER SYSTEM          ║");
        System.out.println("║     Strategy Pattern + Observer Pattern                 ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝\n");

        // Create Event Publisher
        EventPublisher publisher = new EventPublisher();

        // Create heroes with different strategies (Requirement 1)
        List<Hero> heroes = new ArrayList<>();
        Hero warrior = new Hero("Sir Arthur", 150, 45, 20, new AggressiveStrategy(), publisher);
        Hero paladin = new Hero("Lady Elara", 200, 30, 35, new DefensiveStrategy(), publisher);
        Hero mage = new Hero("Merlin", 100, 55, 10, new BalancedStrategy(), publisher);
        heroes.add(warrior);
        heroes.add(paladin);
        heroes.add(mage);

        System.out.println("📋 HEROES:");
        System.out.println("  • " + warrior.getName() + " - " + warrior.getStrategy().getName() +
                " (DMG:" + warrior.calculateDamage() + ", DEF:" + warrior.calculateDefense() + ")");
        System.out.println("  • " + paladin.getName() + " - " + paladin.getStrategy().getName() +
                " (DMG:" + paladin.calculateDamage() + ", DEF:" + paladin.calculateDefense() + ")");
        System.out.println("  • " + mage.getName() + " - " + mage.getStrategy().getName() +
                " (DMG:" + mage.calculateDamage() + ", DEF:" + mage.calculateDefense() + ")");

        // Create boss with high HP to see all 3 phases (Requirement 2)
        DungeonBoss boss = new DungeonBoss("THE ANCIENT DRAGON", 600, 45, 20, publisher);
        System.out.println("\n👾 BOSS:");
        System.out.println("  • " + boss.getName() + " - HP: " + boss.getMaxHp() +
                ", DMG:" + boss.calculateDamage() + ", DEF:" + boss.calculateDefense() + ")");

        // Create all 5 observers (Requirement 3)
        BattleLogger logger = new BattleLogger();
        AchievementTracker achievements = new AchievementTracker();
        PartySupport partySupport = new PartySupport(heroes);
        HeroStatusMonitor statusMonitor = new HeroStatusMonitor(heroes);
        LootDropper loot = new LootDropper();

        // Register all observers (Requirement 3)
        publisher.register(logger);
        publisher.register(achievements);
        publisher.register(partySupport);
        publisher.register(statusMonitor);
        publisher.register(loot);

        System.out.println("\n👁️ OBSERVERS REGISTERED: BattleLogger, AchievementTracker, PartySupport, HeroStatusMonitor, LootDropper");

        // Switch hero strategy during battle (Requirement 5)
        System.out.println("\n🔄 STRATEGY CHANGE DEMO:");
        System.out.println("  " + mage.getName() + " switches from " + mage.getStrategy().getName() + " to Aggressive!");
        mage.setStrategy(new AggressiveStrategy());
        System.out.println("  Now " + mage.getName() + " - DMG:" + mage.calculateDamage() +
                ", DEF:" + mage.calculateDefense());

        System.out.println("\n" + "=".repeat(60));

        // Run the encounter
        DungeonEngine engine = new DungeonEngine(heroes, boss, publisher, 20);
        EncounterResult result = engine.runEncounter();

        // Print final result (Requirement 7)
        System.out.println("\n" + "=".repeat(60));
        System.out.println("📊 FINAL ENCOUNTER RESULT:");
        System.out.println("  • Heroes Won: " + (result.isHeroesWon() ? "YES 🎉" : "NO 💀"));
        System.out.println("  • Rounds Played: " + result.getRoundsPlayed());
        System.out.println("  • Surviving Heroes: " + result.getSurvivingHeroes());
        System.out.println("=".repeat(60));

        System.out.println("\n✅ DEMO COMPLETE - All requirements satisfied!");
    }
}