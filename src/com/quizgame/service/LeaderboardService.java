package com.quizgame.service;

import com.quizgame.model.ScoreEntry;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Handles loading and saving high scores to a persistent file.
 */
public class LeaderboardService {
    private static final int TOP_N = 10;
    private static final String LEADERBOARD_FILE = "data/leaderboard.txt";

    private final List<ScoreEntry> scores;
    private final Path filePath;

    public LeaderboardService() {
        this.filePath = Paths.get(LEADERBOARD_FILE);
        this.scores = new ArrayList<>();
        loadScores();
    }

    /** Loads previous scores from file on startup. */
    public void loadScores() {
        scores.clear();
        try {
            if (!Files.exists(filePath)) {
                Files.createDirectories(filePath.getParent());
                Files.createFile(filePath);
                return;
            }
            List<String> lines = Files.readAllLines(filePath);
            for (String line : lines) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                try {
                    scores.add(ScoreEntry.fromFileLine(line.trim()));
                } catch (Exception e) {
                    System.err.println("  Warning: Skipping invalid leaderboard entry.");
                }
            }
            Collections.sort(scores);
        } catch (IOException e) {
            System.err.println("  Error loading leaderboard: " + e.getMessage());
        }
    }

    /** Adds a new score and persists to file. */
    public void addScore(ScoreEntry entry) {
        scores.add(entry);
        Collections.sort(scores);
        saveScores();
    }

    /** Returns the top 10 scores. */
    public List<ScoreEntry> getTopScores() {
        List<ScoreEntry> top = new ArrayList<>(scores);
        Collections.sort(top);
        if (top.size() > TOP_N) {
            return top.subList(0, TOP_N);
        }
        return top;
    }

    /** Calculates the player's rank based on their score. */
    public int getRank(int score) {
        int rank = 1;
        for (ScoreEntry entry : scores) {
            if (entry.getScore() > score) {
                rank++;
            }
        }
        return rank;
    }

    private void saveScores() {
        try {
            Files.createDirectories(filePath.getParent());
            try (BufferedWriter writer = Files.newBufferedWriter(filePath)) {
                for (ScoreEntry entry : scores) {
                    writer.write(entry.toFileLine());
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            System.err.println("  Error saving leaderboard: " + e.getMessage());
        }
    }
}
