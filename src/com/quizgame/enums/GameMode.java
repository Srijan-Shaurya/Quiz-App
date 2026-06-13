package com.quizgame.enums;

/**
 * Available game modes with distinct rules and descriptions.
 */
public enum GameMode {
    PRACTICE("Practice Mode", "No pressure — learn at your own pace with full explanations."),
    TIMED_CHALLENGE("Timed Challenge", "Race against the clock! Every second counts."),
    SURVIVAL("Survival Mode", "Three strikes and you're out. How long can you survive?"),
    DAILY_CHALLENGE("Daily Challenge", "A unique set of questions that changes every day.");

    private final String displayName;
    private final String description;

    GameMode(String displayName, String description) {
        this.displayName = displayName;
        this.description = description;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getDescription() {
        return description;
    }
}
