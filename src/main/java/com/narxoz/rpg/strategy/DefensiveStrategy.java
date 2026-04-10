// src/com/narxoz/rpg/strategy/DefensiveStrategy.java
package com.narxoz.rpg.strategy;

public class DefensiveStrategy implements CombatStrategy {

    @Override
    public int calculateDamage(int basePower) {
        // -30% damage, but +50% defense
        return (int)(basePower * 0.7);
    }

    @Override
    public int calculateDefense(int baseDefense) {
        // Enhanced defense for defensive stance
        return (int)(baseDefense * 1.5);
    }

    @Override
    public String getName() {
        return "🛡️ Defensive Stance";
    }
}