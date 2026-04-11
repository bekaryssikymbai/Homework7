package com.narxoz.rpg.observer;

import java.util.Random;

public class LootDropper implements GameObserver {
    private Random random = new Random();
    private String[] lootTable = {
            "Золото (100 монет)", "Зелье здоровья", "Свиток телепортации",
            "Магический меч", "Алмаз", "Легендарный шлем", "Кристалл души"
    };

    @Override
    public void onEvent(GameEvent event) {
        if (event.getType() == GameEventType.BOSS_PHASE_CHANGED) {
            String loot = lootTable[random.nextInt(lootTable.length)];
            System.out.println("[LOOT] 🎁 Фаза " + event.getValue() + " - Выпал лут: " + loot);
        }

        if (event.getType() == GameEventType.BOSS_DEFEATED) {
            System.out.println("[LOOT] 💎✨ ГЛАВНЫЙ ЛУТ ✨💎");
            System.out.println("[LOOT] 🏆 Легендарный артефакт 'Сердце Дракона'");
            System.out.println("[LOOT] 🗡️ Эпический меч 'Каратель'");
            System.out.println("[LOOT] 💰 5000 золотых монет");
        }
    }
}