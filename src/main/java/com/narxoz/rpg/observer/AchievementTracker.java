package com.narxoz.rpg.observer;

import java.util.HashSet;
import java.util.Set;

public class AchievementTracker implements GameObserver {
    private Set<String> unlockedAchievements = new HashSet<>();
    private int totalDamage = 0;
    private int deathsCount = 0;

    @Override
    public void onEvent(GameEvent event) {
        switch (event.getType()) {
            case ATTACK_LANDED:
                totalDamage += event.getValue();
                if (totalDamage >= 500 && !unlockedAchievements.contains("BERSERKER")) {
                    unlockedAchievements.add("BERSERKER");
                    System.out.println("[ACHIEVEMENT] 🏅 BERSERKER - Нанесено 500+ урона!");
                }
                break;

            case HERO_DIED:
                deathsCount++;
                if (deathsCount >= 2 && !unlockedAchievements.contains("SACRIFICE")) {
                    unlockedAchievements.add("SACRIFICE");
                    System.out.println("[ACHIEVEMENT] 🏅 SACRIFICE - 2 героя пали в бою!");
                }
                break;

            case BOSS_DEFEATED:
                if (!unlockedAchievements.contains("DRAGON_SLAYER")) {
                    unlockedAchievements.add("DRAGON_SLAYER");
                    System.out.println("[ACHIEVEMENT] 🏅 DRAGON_SLAYER - Босс побежден!");
                }
                break;
        }
    }
}