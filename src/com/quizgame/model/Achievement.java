package com.quizgame.model;

/**
 * Defines unlockable achievements with badge icons and unlock conditions.
 */
public class Achievement {
    private final String id;
    private final String title;
    private final String description;
    private final String badge;
    private boolean unlocked;

    public Achievement(String id, String title, String description, String badge) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.badge = badge;
        this.unlocked = false;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getBadge() {
        return badge;
    }

    public boolean isUnlocked() {
        return unlocked;
    }

    public void unlock() {
        this.unlocked = true;
    }

    @Override
    public String toString() {
        if (unlocked) {
            return badge + " " + title + " — " + description;
        }
        return "[LOCKED] " + title;
    }
}
