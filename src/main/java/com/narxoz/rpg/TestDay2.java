package com.narxoz.rpg;

import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.boss.DungeonBoss;
import com.narxoz.rpg.strategy.*;
import com.narxoz.rpg.observer.*;
import java.util.ArrayList;
import java.util.List;

public class TestDay2 {
    public static void main(String[] args) {
        System.out.println("=== DAY 2: Observer Pattern Demo ===\n");

        EventPublisher publisher = new EventPublisher();

        // Создаем героев с БОЛЬШИМ уроном
        List<Hero> heroes = new ArrayList<>();
        Hero warrior = new Hero("Warrior", 150, 40, 15, new AggressiveStrategy(), publisher);
        Hero paladin = new Hero("Paladin", 180, 30, 30, new BalancedStrategy(), publisher);
        Hero mage = new Hero("Mage", 100, 50, 10, new AggressiveStrategy(), publisher);
        heroes.add(warrior);
        heroes.add(paladin);
        heroes.add(mage);

        // Босс с МЕНЬШИМ HP чтобы увидеть фазу 3
        DungeonBoss boss = new DungeonBoss("Dark Dragon", 400, 40, 15, publisher);

        // Наблюдатели
        BattleLogger logger = new BattleLogger();
        AchievementTracker achievements = new AchievementTracker();
        PartySupport partySupport = new PartySupport(heroes);
        HeroStatusMonitor statusMonitor = new HeroStatusMonitor(heroes);
        LootDropper loot = new LootDropper();

        publisher.register(logger);
        publisher.register(achievements);
        publisher.register(partySupport);
        publisher.register(statusMonitor);
        publisher.register(loot);

        System.out.println("Все наблюдатели зарегистрированы!\n");
        System.out.println("=== БОЙ НАЧИНАЕТСЯ ===\n");

        int round = 1;
        int totalDamageDealt = 0;

        while (boss.isAlive() && (warrior.isAlive() || paladin.isAlive() || mage.isAlive())) {
            System.out.println("\n--- РАУНД " + round + " ---");

            // Герои атакуют
            System.out.println("⚔️ Герои атакуют!");
            for (Hero hero : heroes) {
                if (hero.isAlive()) {
                    int damage = hero.calculateDamage();
                    int defense = boss.calculateDefense();
                    int finalDamage = Math.max(1, damage - defense);
                    boss.takeDamage(finalDamage);
                    totalDamageDealt += finalDamage;
                    System.out.println("  " + hero.getName() + " нанес " + finalDamage + " урона (всего: " + totalDamageDealt + ")");
                }
            }

            if (!boss.isAlive()) {
                System.out.println("\n🏆 БОСС ПОВЕРЖЕН! ПОБЕДА! 🏆");
                break;
            }

            // Босс атакует
            System.out.println("\n👾 Босс атакует!");
            for (Hero hero : heroes) {
                if (hero.isAlive()) {
                    int bossDamage = boss.calculateDamage();
                    int heroDefense = hero.calculateDefense();
                    int finalDamage = Math.max(1, bossDamage - heroDefense);
                    hero.takeDamage(finalDamage);
                    System.out.println("  " + boss.getName() + " нанес " + finalDamage + " урона " + hero.getName());
                }
            }

            round++;
            if (round > 15) {
                System.out.println("\n⚠️ Бой слишком долгий! Прерывание!");
                break;
            }
        }

        if (!boss.isAlive()) {
            System.out.println("\n✨ ПОБЕДА! Герои одолели босса! ✨");
        } else {
            System.out.println("\n💀 ПОРАЖЕНИЕ! Все герои пали... 💀");
        }

        System.out.println("\n=== БОЙ ОКОНЧЕН ===\n");
        System.out.println("✅ DAY 2 COMPLETE!");
    }
}