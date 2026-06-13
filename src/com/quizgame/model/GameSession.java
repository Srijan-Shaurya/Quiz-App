package com.quizgame.model;

import com.quizgame.enums.Category;
import com.quizgame.enums.Difficulty;
import com.quizgame.enums.GameMode;

import java.util.ArrayList;
import java.util.List;

/**
 * Tracks state and statistics for an active quiz session.
 */
public class GameSession {
    private final Player player;
    private final Difficulty difficulty;
    private final GameMode gameMode;
    private final Category category;
    private final List<Question> questions;

    private int currentScore;
    private int questionsAttempted;
    private int correctAnswers;
    private int wrongAnswers;
    private int currentStreak;
    private int bestStreak;
    private int survivalLives;
    private boolean skippedCurrentQuestion;

    public GameSession(Player player, Difficulty difficulty, GameMode gameMode,
                       Category category, List<Question> questions) {
        this.player = player;
        this.difficulty = difficulty;
        this.gameMode = gameMode;
        this.category = category;
        this.questions = new ArrayList<>(questions);
        this.survivalLives = gameMode == GameMode.SURVIVAL ? 3 : Integer.MAX_VALUE;
    }

    public Player getPlayer() {
        return player;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public GameMode getGameMode() {
        return gameMode;
    }

    public Category getCategory() {
        return category;
    }

    public List<Question> getQuestions() {
        return questions;
    }

    public int getTotalQuestions() {
        return questions.size();
    }

    public int getCurrentScore() {
        return currentScore;
    }

    public void addScore(int points) {
        currentScore += points;
    }

    public int getQuestionsAttempted() {
        return questionsAttempted;
    }

    public void incrementAttempted() {
        questionsAttempted++;
    }

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    public int getWrongAnswers() {
        return wrongAnswers;
    }

    public void recordCorrect() {
        correctAnswers++;
        currentStreak++;
        if (currentStreak > bestStreak) {
            bestStreak = currentStreak;
        }
    }

    public void recordWrong() {
        wrongAnswers++;
        currentStreak = 0;
        if (gameMode == GameMode.SURVIVAL) {
            survivalLives--;
        }
    }

    public int getCurrentStreak() {
        return currentStreak;
    }

    public int getBestStreak() {
        return bestStreak;
    }

    public int getSurvivalLives() {
        return survivalLives;
    }

    public boolean isSurvivalOver() {
        return gameMode == GameMode.SURVIVAL && survivalLives <= 0;
    }

    public double getAccuracy() {
        if (questionsAttempted == 0) {
            return 0.0;
        }
        return (correctAnswers * 100.0) / questionsAttempted;
    }

    public double getProgressPercent() {
        if (questions.isEmpty()) {
            return 0.0;
        }
        return (questionsAttempted * 100.0) / questions.size();
    }

    public boolean isSkippedCurrentQuestion() {
        return skippedCurrentQuestion;
    }

    public void setSkippedCurrentQuestion(boolean skipped) {
        this.skippedCurrentQuestion = skipped;
    }

    /** Calculates streak bonus points for consecutive correct answers. */
    public int calculateStreakBonus() {
        if (currentStreak >= 5) {
            return 25;
        } else if (currentStreak >= 3) {
            return 10;
        }
        return 0;
    }
}
