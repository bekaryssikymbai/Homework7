package com.narxoz.rpg.observer;

public class BattleLogger implements GameObserver {
    @Override
    public void onEvent(GameEvent event) {
        switch (event.getType()) {
            case ATTACK_LANDED:
                System.out.println("[LOG] ⚔️ " + event.getSourceName() + " нанес " + event.getValue() + " урона!");
                break;
            case HERO_LOW_HP:
                System.out.println("[LOG] ❗ " + event.getSourceName() + " при смерти! Осталось HP: " + event.getValue());
                break;
            case HERO_DIED:
                System.out.println("[LOG] 💀 " + event.getSourceName() + " пал в бою!");
                break;
            case BOSS_PHASE_CHANGED:
                System.out.println("[LOG] 🔄 " + event.getSourceName() + " перешел в фазу " + event.getValue());
                break;
            case BOSS_DEFEATED:
                System.out.println("[LOG] 🏆 " + event.getSourceName() + " ПОВЕРЖЕН! Победа!");
                break;
        }
    }
}