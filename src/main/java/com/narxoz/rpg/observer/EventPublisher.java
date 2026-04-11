package com.narxoz.rpg.observer;

import java.util.ArrayList;
import java.util.List;

public class EventPublisher {
    private List<GameObserver> observers = new ArrayList<>();

    public void register(GameObserver observer) {
        observers.add(observer);
    }

    public void fireEvent(GameEventType type, String sourceName, int value) {
        GameEvent event = new GameEvent(type, sourceName, value);
        for (GameObserver observer : observers) {
            observer.onEvent(event);
        }
    }
}