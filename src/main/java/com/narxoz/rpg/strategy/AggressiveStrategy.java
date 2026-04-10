// src/com/narxoz/rpg/strategy/AggressiveStrategy.java
package com.narxoz.rpg.strategy;

public class AggressiveStrategy implements CombatStrategy {

    @Override
    public int calculateDamage(int basePower) {
        // +50% damage, but -30% defense
        return (int)(basePower * 1.5);
    }

    @Override
    public int calculateDefense(int baseDefense) {
        // Reduced defense for aggressive stance
        return (int)(baseDefense * 0.7);
    }

    @Override
    public String getName() {
        return "🔥 Aggressive Stance";
    }
}