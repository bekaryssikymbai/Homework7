package com.narxoz.rpg.engine;

public class EncounterResult {
    private boolean heroesWon;
    private int roundsPlayed;
    private int survivingHeroes;

    public EncounterResult(boolean heroesWon, int roundsPlayed, int survivingHeroes) {
        this.heroesWon = heroesWon;
        this.roundsPlayed = roundsPlayed;
        this.survivingHeroes = survivingHeroes;
    }

    public boolean isHeroesWon() { return heroesWon; }
    public int getRoundsPlayed() { return roundsPlayed; }
    public int getSurvivingHeroes() { return survivingHeroes; }
}