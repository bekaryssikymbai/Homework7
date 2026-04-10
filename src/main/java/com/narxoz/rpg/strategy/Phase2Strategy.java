package com.narxoz.rpg.strategy;



public class Phase2Strategy implements CombatStrategy {

    @Override
    public int calculateDamage(int basePower) {
        // Phase 2: Aggressive, more damage
        return (int)(basePower * 1.3);
    }

    @Override
    public int calculateDefense(int baseDefense) {
        // Phase 2: Slightly reduced defense
        return (int)(baseDefense * 0.8);
    }

    @Override
    public String getName() {
        return "💢 Phase 2 - Aggressive";
    }
}
