// src/com/narxoz/rpg/strategy/Phase3Strategy.java
package com.narxoz.rpg.strategy;

public class Phase3Strategy implements CombatStrategy {

    @Override
    public int calculateDamage(int basePower) {
        // Phase 3: Desperate, massive damage, no defense
        return (int)(basePower * 2.0);
    }

    @Override
    public int calculateDefense(int baseDefense) {
        // Phase 3: Ignores defense completely
        return 0;
    }

    @Override
    public String getName() {
        return "💀 Phase 3 - Desperate";
    }
}