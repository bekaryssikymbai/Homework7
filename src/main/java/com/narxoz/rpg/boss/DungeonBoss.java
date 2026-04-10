package com.narxoz.rpg.boss;

import com.narxoz.rpg.strategy.CombatStrategy;
import com.narxoz.rpg.strategy.Phase1Strategy;
import com.narxoz.rpg.strategy.Phase2Strategy;
import com.narxoz.rpg.strategy.Phase3Strategy;
import com.narxoz.rpg.observer.GameEvent;
import com.narxoz.rpg.observer.GameEventType;
import com.narxoz.rpg.observer.GameObserver;
import java.util.ArrayList;
import java.util.List;

public class DungeonBoss implements GameObserver {
    private String name;
    private int hp;
    private int maxHp;
    private int attackPower;
    private int defense;
    private CombatStrategy strategy;
    private int currentPhase;
    private List<GameObserver> observers;

    public DungeonBoss(String name, int hp, int attackPower, int defense) {
        this.name = name;
        this.hp = hp;
        this.maxHp = hp;
        this.attackPower = attackPower;
        this.defense = defense;
        this.currentPhase = 1;
        this.strategy = new Phase1Strategy();
        this.observers = new ArrayList<>();
    }

    public String getName() { return name; }
    public int getHp() { return hp; }
    public int getMaxHp() { return maxHp; }
    public int getAttackPower() { return attackPower; }
    public int getDefense() { return defense; }
    public boolean isAlive() { return hp > 0; }
    public CombatStrategy getStrategy() { return strategy; }
    public int getCurrentPhase() { return currentPhase; }

    public void registerObserver(GameObserver observer) {
        observers.add(observer);
    }

    private void fireEvent(GameEventType type, String sourceName, int value) {
        GameEvent event = new GameEvent(type, sourceName, value);
        for (GameObserver observer : observers) {
            observer.onEvent(event);
        }
    }

    public void takeDamage(int amount) {
        int oldHp = hp;
        hp = Math.max(0, hp - amount);
        int damageDealt = oldHp - hp;

        fireEvent(GameEventType.ATTACK_LANDED, name, damageDealt);
        checkPhaseChange();

        if (hp <= 0) {
            fireEvent(GameEventType.BOSS_DEFEATED, name, 0);
        }
    }

    private void checkPhaseChange() {
        double percent = (double) hp / maxHp * 100;
        int newPhase = currentPhase;

        if (percent <= 30 && currentPhase < 3) {
            newPhase = 3;
        } else if (percent <= 60 && currentPhase < 2) {
            newPhase = 2;
        }

        if (newPhase != currentPhase) {
            currentPhase = newPhase;
            fireEvent(GameEventType.BOSS_PHASE_CHANGED, name, currentPhase);
        }
    }

    public int calculateDamage() {
        return strategy.calculateDamage(attackPower);
    }

    public int calculateDefense() {
        return strategy.calculateDefense(defense);
    }

    public void onEvent(GameEvent event) {
        if (event.getType() == GameEventType.BOSS_PHASE_CHANGED &&
                event.getSourceName().equals(name)) {

            int phase = event.getValue();
            if (phase == 1) strategy = new Phase1Strategy();
            if (phase == 2) strategy = new Phase2Strategy();
            if (phase == 3) strategy = new Phase3Strategy();

            System.out.println(name + " enters " + strategy.getName() + "!");
        }
    }
}