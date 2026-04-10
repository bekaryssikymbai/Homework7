package com.narxoz.rpg;

import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.boss.DungeonBoss;
import com.narxoz.rpg.strategy.*;

public class TestDay1 {
    public static void main(String[] args) {
        System.out.println("=== DAY 1 TEST ===\n");

        // Создаем героев
        Hero warrior = new Hero("Warrior", 100, 25, 15, new AggressiveStrategy());
        Hero paladin = new Hero("Paladin", 120, 20, 25, new DefensiveStrategy());
        Hero mage = new Hero("Mage", 80, 30, 10, new BalancedStrategy());

        System.out.println("Heroes:");
        System.out.println(warrior.getName() + " - " + warrior.getStrategy().getName() +
                " (DMG:" + warrior.calculateDamage() + ", DEF:" + warrior.calculateDefense() + ")");
        System.out.println(paladin.getName() + " - " + paladin.getStrategy().getName() +
                " (DMG:" + paladin.calculateDamage() + ", DEF:" + paladin.calculateDefense() + ")");
        System.out.println(mage.getName() + " - " + mage.getStrategy().getName() +
                " (DMG:" + mage.calculateDamage() + ", DEF:" + mage.calculateDefense() + ")");

        // Меняем стратегию
        System.out.println("\nChanging Mage strategy:");
        mage.setStrategy(new AggressiveStrategy());
        System.out.println(mage.getName() + " now - DMG:" + mage.calculateDamage() +
                ", DEF:" + mage.calculateDefense());

        // Создаем босса
        DungeonBoss boss = new DungeonBoss("Dark Dragon", 500, 30, 20);

        // !!! ВОТ ЭТО ВАЖНО - регистрируем босса как наблюдателя самого себя !!!
        boss.registerObserver(boss);

        System.out.println("\nBoss: " + boss.getName());
        System.out.println("Phase: " + boss.getCurrentPhase());
        System.out.println("Strategy: " + boss.getStrategy().getName());
        System.out.println("Damage: " + boss.calculateDamage());
        System.out.println("Defense: " + boss.calculateDefense());

        // Бьем босса
        System.out.println("\nAttacking boss...");
        boss.takeDamage(250);
        System.out.println("Boss HP: " + boss.getHp() + "/" + boss.getMaxHp());
        System.out.println("Phase: " + boss.getCurrentPhase());
        System.out.println("Strategy: " + boss.getStrategy().getName());
        System.out.println("Damage: " + boss.calculateDamage());

        System.out.println("\nAttacking again...");
        boss.takeDamage(200);
        System.out.println("Boss HP: " + boss.getHp() + "/" + boss.getMaxHp());
        System.out.println("Phase: " + boss.getCurrentPhase());
        System.out.println("Strategy: " + boss.getStrategy().getName());
        System.out.println("Damage: " + boss.calculateDamage());

        System.out.println("\n✅ DAY 1 COMPLETE!");
    }
}