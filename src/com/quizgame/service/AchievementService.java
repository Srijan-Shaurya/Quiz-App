package com.quizgame.service;

import com.quizgame.model.Achievement;
import com.quizgame.model.GameSession;

import java.util.ArrayList;
import java.util.List;

/**
 * Tracks and evaluates achievement unlock conditions after each game.
 */
public class AchievementService {
    private final List<Achievement> achievements;

    public AchievementService() {
        achievements = new ArrayList<>();
        initializeAchievements();
    }

    private void initializeAchievements() {
        achievements.add(new Achievement("first_game", "First Steps",
                "Complete your first quiz game", "🎯"));
        achievements.add(new Achievement("perfect_score", "Perfectionist",
                "Answer all questions correctly in a game", "💯"));
        achievements.add(new Achievement("streak_master", "Streak Master",
                "Achieve a 5-answer streak in one game", "🔥"));
        achievements.add(new Achievement("high_scorer", "High Scorer",
                "Score 200+ points in a single game", "⭐"));
        achievements.add(new Achievement("survivor", "Survivor",
                "Complete Survival Mode without losing all lives", "🛡️"));
        achievements.add(new Achievement("speed_demon", "Speed Demon",
                "Complete Timed Challenge with 80%+ accuracy", "⚡"));
        achievements.add(new Achievement("knowledge_seeker", "Knowledge Seeker",
                "Play 5 games total", "📚"));
        achievements.add(new Achievement("daily_warrior", "Daily Warrior",
                "Complete a Daily Challenge", "📅"));
    }

    public List<Achievement> getAllAchievements() {
        return achievements;
    }

    /** Evaluates session results and returns newly unlocked achievements. */
    public List<Achievement> evaluateSession(GameSession session, int totalGamesPlayed) {
        List<Achievement> newlyUnlocked = new ArrayList<>();

        checkAndUnlock("first_game", totalGamesPlayed >= 1, newlyUnlocked);
        checkAndUnlock("perfect_score",
                session.getCorrectAnswers() == session.getTotalQuestions()
                        && session.getTotalQuestions() > 0, newlyUnlocked);
        checkAndUnlock("streak_master", session.getBestStreak() >= 5, newlyUnlocked);
        checkAndUnlock("high_scorer", session.getCurrentScore() >= 200, newlyUnlocked);
        checkAndUnlock("survivor",
                session.getGameMode() == com.quizgame.enums.GameMode.SURVIVAL
                        && !session.isSurvivalOver()
                        && session.getQuestionsAttempted() == session.getTotalQuestions(),
                newlyUnlocked);
        checkAndUnlock("speed_demon",
                session.getGameMode() == com.quizgame.enums.GameMode.TIMED_CHALLENGE
                        && session.getAccuracy() >= 80, newlyUnlocked);
        checkAndUnlock("knowledge_seeker", totalGamesPlayed >= 5, newlyUnlocked);
        checkAndUnlock("daily_warrior",
                session.getGameMode() == com.quizgame.enums.GameMode.DAILY_CHALLENGE
                        && session.getQuestionsAttempted() > 0, newlyUnlocked);

        return newlyUnlocked;
    }

    private void checkAndUnlock(String id, boolean condition, List<Achievement> newlyUnlocked) {
        Achievement achievement = findById(id);
        if (achievement != null && !achievement.isUnlocked() && condition) {
            achievement.unlock();
            newlyUnlocked.add(achievement);
        }
    }

    private Achievement findById(String id) {
        for (Achievement a : achievements) {
            if (a.getId().equals(id)) {
                return a;
            }
        }
        return null;
    }
}
