package com.narxoz.rpg.combatant;

import com.narxoz.rpg.strategy.CombatStrategy;
import com.narxoz.rpg.observer.EventPublisher;
import com.narxoz.rpg.observer.GameEventType;

public class Hero {
    private String name;
    private int hp;
    private int maxHp;
    private int attackPower;
    private int defense;
    private CombatStrategy strategy;
    private EventPublisher eventPublisher;

    public Hero(String name, int hp, int attackPower, int defense, CombatStrategy strategy, EventPublisher eventPublisher) {
        this.name = name;
        this.hp = hp;
        this.maxHp = hp;
        this.attackPower = attackPower;
        this.defense = defense;
        this.strategy = strategy;
        this.eventPublisher = eventPublisher;
    }

    public String getName() { return name; }
    public int getHp() { return hp; }
    public int getMaxHp() { return maxHp; }
    public boolean isAlive() { return hp > 0; }
    public CombatStrategy getStrategy() { return strategy; }

    public void setStrategy(CombatStrategy strategy) {
        System.out.println("[⚔️ STRATEGY SWITCH] " + name + " switches to: " + strategy.getName());
        this.strategy = strategy;
    }

    public void takeDamage(int damage) {
        int oldHp = hp;
        hp = Math.max(0, hp - damage);

        if (hp <= 0) {
            eventPublisher.fireEvent(GameEventType.HERO_DIED, name, 0);
        } else if (hp < maxHp * 0.3 && oldHp >= maxHp * 0.3) {
            eventPublisher.fireEvent(GameEventType.HERO_LOW_HP, name, hp);
        }
    }

    public void heal(int amount) {
        hp = Math.min(maxHp, hp + amount);
    }

    public int calculateDamage() {
        return strategy.calculateDamage(attackPower);
    }

    public int calculateDefense() {
        return strategy.calculateDefense(defense);
    }
}