package com.quizgame.enums;

/**
 * Represents quiz difficulty levels with associated point values and time limits.
 */
public enum Difficulty {
    EASY(10, 30),
    MEDIUM(20, 25),
    HARD(30, 20);

    private final int points;
    private final int timeLimitSeconds;

    Difficulty(int points, int timeLimitSeconds) {
        this.points = points;
        this.timeLimitSeconds = timeLimitSeconds;
    }

    public int getPoints() {
        return points;
    }

    public int getTimeLimitSeconds() {
        return timeLimitSeconds;
    }

    public String getDisplayName() {
        return name().charAt(0) + name().substring(1).toLowerCase();
    }
}
