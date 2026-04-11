package com.narxoz.rpg.observer;

import com.narxoz.rpg.combatant.Hero;
import java.util.List;

public class HeroStatusMonitor implements GameObserver {
    private List<Hero> heroes;

    public HeroStatusMonitor(List<Hero> heroes) {
        this.heroes = heroes;
    }

    @Override
    public void onEvent(GameEvent event) {
        if (event.getType() == GameEventType.HERO_LOW_HP ||
                event.getType() == GameEventType.HERO_DIED) {

            System.out.println("[STATUS] 📊 Статус отряда:");
            for (Hero hero : heroes) {
                String status = hero.isAlive() ? "❤️ " + hero.getHp() + "/" + hero.getMaxHp() : "💀 Погиб";
                System.out.println("   " + hero.getName() + ": " + status);
            }
        }
    }
}