package com.quizgame.model;


public class Player {
    private String name;
    private int totalGamesPlayed;
    private int totalScore;

    public Player() {
        this.name = "Guest";
    }

    public Player(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getTotalGamesPlayed() {
        return totalGamesPlayed;
    }

    public void incrementGamesPlayed() {
        totalGamesPlayed++;
    }

    public int getTotalScore() {
        return totalScore;
    }

    public void addToTotalScore(int score) {
        totalScore += score;
    }
}
