// src/com/narxoz/rpg/strategy/Phase1Strategy.java
package com.narxoz.rpg.strategy;

public class Phase1Strategy implements CombatStrategy {

    @Override
    public int calculateDamage(int basePower) {
        // Phase 1: Calculated, measured attacks
        return (int)(basePower * 0.8);
    }

    @Override
    public int calculateDefense(int baseDefense) {
        // Phase 1: Balanced defense
        return (int)(baseDefense * 0.9);
    }

    @Override
    public String getName() {
        return "👑 Phase 1 - Calculated";
    }
}