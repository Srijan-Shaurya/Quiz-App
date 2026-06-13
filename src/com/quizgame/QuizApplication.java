package com.quizgame;

import com.quizgame.game.QuizEngine;
import com.quizgame.model.Player;
import com.quizgame.service.AchievementService;
import com.quizgame.service.LeaderboardService;
import com.quizgame.service.QuestionBank;
import com.quizgame.ui.Animations;
import com.quizgame.ui.ConsoleUI;

import java.util.Scanner;

/**
 * Main application controller — menu-driven flow and session management.
 */
public class QuizApplication {
    private final ConsoleUI ui;
    private final QuizEngine quizEngine;
    private final LeaderboardService leaderboardService;
    private final AchievementService achievementService;
    private final Player player;

    public QuizApplication() {
        Scanner scanner = new Scanner(System.in);
        this.ui = new ConsoleUI(scanner);
        this.leaderboardService = new LeaderboardService();
        this.achievementService = new AchievementService();
        QuestionBank questionBank = new QuestionBank();
        this.quizEngine = new QuizEngine(ui, questionBank, leaderboardService,
                achievementService);
        this.player = new Player();
    }

    /** Starts the application with welcome screen and main menu loop. */
    public void run() {
        try {
            Animations.showLoading("Loading Quiz Game", 1200);
            ui.showWelcome();
            player.setName(ui.promptPlayerName());
            ui.showMessage("Welcome, " + player.getName() + "! Let's play!");

            boolean running = true;
            while (running) {
                int choice = ui.showMainMenu();
                switch (choice) {
                    case 1 -> quizEngine.startGame(player);
                    case 2 -> ui.showLeaderboard(leaderboardService.getTopScores());
                    case 3 -> ui.showAchievements(achievementService.getAllAchievements());
                    case 4 -> ui.showHowToPlay();
                    case 5 -> {
                        ui.showMessage("Goodbye, " + player.getName() + "! See you next time! 👋");
                        running = false;
                    }
                    default -> ui.showMessage("Invalid option.");
                }
            }
        } catch (Exception e) {
            System.err.println("An unexpected error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
