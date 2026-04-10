package com.narxoz.rpg.strategy;

public class BalancedStrategy implements CombatStrategy {

    @Override
    public int calculateDamage(int basePower) {
        // No modification
        return basePower;
    }

    @Override
    public int calculateDefense(int baseDefense) {
        // No modification
        return baseDefense;
    }

    @Override
    public String getName() {
        return "⚖️ Balanced Stance";
    }
}