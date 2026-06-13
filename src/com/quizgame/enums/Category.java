package com.quizgame.enums;

/**
 * Quiz question categories for topic-based filtering.
 */
public enum Category {
    JAVA("Java"),
    PROGRAMMING("Programming"),
    DATA_STRUCTURES("Data Structures"),
    GENERAL_KNOWLEDGE("General Knowledge"),
    COMPUTER_SCIENCE("Computer Science");

    private final String displayName;

    Category(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
