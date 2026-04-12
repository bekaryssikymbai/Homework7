package com.narxoz.rpg.engine;

import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.boss.DungeonBoss;
import com.narxoz.rpg.observer.EventPublisher;
import com.narxoz.rpg.observer.GameEventType;
import java.util.List;

public class DungeonEngine {
    private List<Hero> heroes;
    private DungeonBoss boss;
    private EventPublisher publisher;
    private int maxRounds;

    public DungeonEngine(List<Hero> heroes, DungeonBoss boss, EventPublisher publisher, int maxRounds) {
        this.heroes = heroes;
        this.boss = boss;
        this.publisher = publisher;
        this.maxRounds = maxRounds;
    }

    public EncounterResult runEncounter() {
        int round = 1;
        int heroesAlive = countAliveHeroes();

        System.out.println("\n🔥🔥🔥 THE CURSED DUNGEON BOSS ENCOUNTER 🔥🔥🔥\n");

        while (round <= maxRounds && boss.isAlive() && heroesAlive > 0) {
            System.out.println("\n═══════════════════════════════════════");
            System.out.println("            ROUND " + round);
            System.out.println("═══════════════════════════════════════");

            // Heroes attack boss
            System.out.println("\n⚔️ HEROES ATTACK!");
            for (Hero hero : heroes) {
                if (hero.isAlive()) {
                    int damage = hero.calculateDamage();
                    int defense = boss.calculateDefense();
                    int finalDamage = Math.max(1, damage - defense);
                    boss.takeDamage(finalDamage);
                    System.out.println("  " + hero.getName() + " deals " + finalDamage + " damage to " + boss.getName());

                    if (!boss.isAlive()) {
                        System.out.println("\n💀 " + boss.getName() + " HAS BEEN DEFEATED! 💀");
                        break;
                    }
                }
            }

            if (!boss.isAlive()) {
                break;
            }

            // Boss attacks heroes
            System.out.println("\n👾 BOSS ATTACKS!");
            for (Hero hero : heroes) {
                if (hero.isAlive()) {
                    int bossDamage = boss.calculateDamage();
                    int heroDefense = hero.calculateDefense();
                    int finalDamage = Math.max(1, bossDamage - heroDefense);
                    hero.takeDamage(finalDamage);
                    System.out.println("  " + boss.getName() + " deals " + finalDamage + " damage to " + hero.getName());

                    // Check for low HP
                    if (hero.getHp() < hero.getMaxHp() * 0.3 && hero.getHp() > 0) {
                        publisher.fireEvent(GameEventType.HERO_LOW_HP, hero.getName(), hero.getHp());
                    }
                }
            }

            heroesAlive = countAliveHeroes();
            round++;
        }

        boolean heroesWon = boss.isAlive() == false && heroesAlive > 0;
        int survivingHeroes = countAliveHeroes();

        System.out.println("\n═══════════════════════════════════════");
        System.out.println("            ENCOUNTER END");
        System.out.println("═══════════════════════════════════════");

        if (heroesWon) {
            System.out.println("\n🎉 VICTORY! The heroes have triumphed! 🎉");
        } else {
            System.out.println("\n💀 DEFEAT! The heroes have fallen... 💀");
        }

        return new EncounterResult(heroesWon, round - 1, survivingHeroes);
    }

    private int countAliveHeroes() {
        int count = 0;
        for (Hero hero : heroes) {
            if (hero.isAlive()) {
                count++;
            }
        }
        return count;
    }
}