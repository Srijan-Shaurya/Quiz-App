package com.quizgame.model;

import com.quizgame.enums.Difficulty;
import com.quizgame.enums.GameMode;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Represents a single leaderboard entry persisted to file.
 */
public class ScoreEntry implements Comparable<ScoreEntry> {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private final String playerName;
    private final int score;
    private final int correctAnswers;
    private final int totalQuestions;
    private final double accuracy;
    private final Difficulty difficulty;
    private final GameMode gameMode;
    private final LocalDateTime timestamp;

    public ScoreEntry(String playerName, int score, int correctAnswers, int totalQuestions,
                      double accuracy, Difficulty difficulty, GameMode gameMode) {
        this.playerName = playerName;
        this.score = score;
        this.correctAnswers = correctAnswers;
        this.totalQuestions = totalQuestions;
        this.accuracy = accuracy;
        this.difficulty = difficulty;
        this.gameMode = gameMode;
        this.timestamp = LocalDateTime.now();
    }

    public ScoreEntry(String playerName, int score, int correctAnswers, int totalQuestions,
                      double accuracy, Difficulty difficulty, GameMode gameMode,
                      LocalDateTime timestamp) {
        this.playerName = playerName;
        this.score = score;
        this.correctAnswers = correctAnswers;
        this.totalQuestions = totalQuestions;
        this.accuracy = accuracy;
        this.difficulty = difficulty;
        this.gameMode = gameMode;
        this.timestamp = timestamp;
    }

    public String getPlayerName() {
        return playerName;
    }

    public int getScore() {
        return score;
    }

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public double getAccuracy() {
        return accuracy;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public GameMode getGameMode() {
        return gameMode;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    /** Serializes entry for file storage. */
    public String toFileLine() {
        return String.format("%s|%d|%d|%d|%.1f|%s|%s|%s",
                playerName, score, correctAnswers, totalQuestions, accuracy,
                difficulty.name(), gameMode.name(), timestamp.format(FORMATTER));
    }

    /** Parses a line from the leaderboard file. */
    public static ScoreEntry fromFileLine(String line) {
        String[] parts = line.split("\\|");
        if (parts.length < 8) {
            throw new IllegalArgumentException("Invalid score entry: " + line);
        }
        return new ScoreEntry(
                parts[0],
                Integer.parseInt(parts[1]),
                Integer.parseInt(parts[2]),
                Integer.parseInt(parts[3]),
                Double.parseDouble(parts[4]),
                Difficulty.valueOf(parts[5]),
                GameMode.valueOf(parts[6]),
                LocalDateTime.parse(parts[7], FORMATTER)
        );
    }

    @Override
    public int compareTo(ScoreEntry other) {
        return Integer.compare(other.score, this.score);
    }
}
