package com.quizgame.ui;

import com.quizgame.enums.Category;
import com.quizgame.enums.Difficulty;
import com.quizgame.enums.GameMode;
import com.quizgame.model.Achievement;
import com.quizgame.model.GameSession;
import com.quizgame.model.Question;
import com.quizgame.model.ScoreEntry;

import java.util.List;
import java.util.Scanner;

/**
 * Main console UI: menus, welcome screen, question display, and reports.
 */
public class ConsoleUI {
    private final Scanner scanner;

    public ConsoleUI(Scanner scanner) {
        this.scanner = scanner;
    }

    /** Displays ASCII art welcome screen with instructions. */
    public void showWelcome() {
        DisplayHelper.clearScreen();
        System.out.println();
        System.out.println(CYAN + BOLD);
        System.out.println("   ██████╗ ██╗   ██╗██╗███████╗    ██████╗  █████╗ ███╗   ███╗███████╗");
        System.out.println("  ██╔═══██╗██║   ██║██║╚══███╔╝   ██╔════╝ ██╔══██╗████╗ ████║██╔════╝");
        System.out.println("  ██║   ██║██║   ██║██║  ███╔╝    ██║  ███╗███████║██╔████╔██║█████╗  ");
        System.out.println("  ██║▄▄ ██║██║   ██║██║ ███╔╝     ██║   ██║██╔══██║██║╚██╔╝██║██╔══╝  ");
        System.out.println("  ╚██████╔╝╚██████╔╝██║███████╗   ╚██████╔╝██║  ██║██║ ╚═╝ ██║███████╗");
        System.out.println("   ╚══▀▀═╝  ╚═════╝ ╚═╝╚══════╝    ╚═════╝ ╚═╝  ╚═╝╚═╝     ╚═╝╚══════╝");
        System.out.println(RESET);
        DisplayHelper.printBorder();
        DisplayHelper.printCentered("Welcome to Quiz Game — Console Edition!");
        DisplayHelper.printCentered("Test your knowledge. Beat the clock. Climb the leaderboard!");
        DisplayHelper.printBorderBottom();
        System.out.println();
        System.out.println("  HOW TO PLAY:");
        System.out.println("  • Choose a difficulty, category, and game mode");
        System.out.println("  • Answer A, B, C, or D before time runs out");
        System.out.println("  • Use lifelines wisely — each can be used once per game");
        System.out.println("  • Earn streak bonuses for consecutive correct answers");
        System.out.println("  • Unlock achievements and badges as you play!");
        System.out.println();
    }

    /** Prompts the player to enter their name. */
    public String promptPlayerName() {
        System.out.print("  Enter your name: ");
        String name = scanner.nextLine().trim();
        while (name.isEmpty()) {
            System.out.print("  Name cannot be empty. Enter your name: ");
            name = scanner.nextLine().trim();
        }
        return name;
    }

    /** Displays the main menu and returns the user's choice. */
    public int showMainMenu() {
        System.out.println();
        DisplayHelper.printBorder();
        DisplayHelper.printCentered("MAIN MENU");
        DisplayHelper.printBorderBottom();
        System.out.println("  1. Start New Game");
        System.out.println("  2. View Leaderboard");
        System.out.println("  3. View Achievements");
        System.out.println("  4. How to Play");
        System.out.println("  5. Exit");
        System.out.println();
        return promptIntChoice("  Select an option (1-5): ", 1, 5);
    }

    /** Prompts for difficulty selection. */
    public Difficulty selectDifficulty() {
        System.out.println();
        DisplayHelper.printBorder();
        DisplayHelper.printCentered("SELECT DIFFICULTY");
        DisplayHelper.printBorderBottom();
        Difficulty[] levels = Difficulty.values();
        for (int i = 0; i < levels.length; i++) {
            Difficulty d = levels[i];
            System.out.printf("  %d. %s — %d pts/question, %ds timer%n",
                    i + 1, d.getDisplayName(), d.getPoints(), d.getTimeLimitSeconds());
        }
        int choice = promptIntChoice("  Select difficulty (1-3): ", 1, 3);
        return levels[choice - 1];
    }

    /** Prompts for category selection. */
    public Category selectCategory() {
        System.out.println();
        DisplayHelper.printBorder();
        DisplayHelper.printCentered("SELECT CATEGORY");
        DisplayHelper.printBorderBottom();
        Category[] categories = Category.values();
        for (int i = 0; i < categories.length; i++) {
            System.out.printf("  %d. %s%n", i + 1, categories[i].getDisplayName());
        }
        System.out.println("  6. All Categories (Mixed)");
        int choice = promptIntChoice("  Select category (1-6): ", 1, 6);
        if (choice == 6) {
            return null;
        }
        return categories[choice - 1];
    }

    /** Prompts for game mode selection. */
    public GameMode selectGameMode() {
        System.out.println();
        DisplayHelper.printBorder();
        DisplayHelper.printCentered("SELECT GAME MODE");
        DisplayHelper.printBorderBottom();
        GameMode[] modes = GameMode.values();
        for (int i = 0; i < modes.length; i++) {
            GameMode m = modes[i];
            System.out.printf("  %d. %s%n     %s%n", i + 1, m.getDisplayName(), m.getDescription());
        }
        int choice = promptIntChoice("  Select mode (1-4): ", 1, 4);
        return modes[choice - 1];
    }

    /** Displays a question with options and session stats. */
    public void displayQuestion(Question question, GameSession session, int questionNum,
                                int timeRemaining, List<Character> visibleLetters) {
        System.out.println();
        DisplayHelper.printBorder();
        DisplayHelper.printLine(String.format("Question %d/%d  |  %s  |  %s",
                questionNum, session.getTotalQuestions(),
                question.getCategory().getDisplayName(),
                question.getDifficulty().getDisplayName()));
        DisplayHelper.printBorderBottom();

        System.out.println();
        System.out.println("  " + BOLD + question.getText() + RESET);
        System.out.println();

        if (visibleLetters == null) {
            char letter = 'A';
            for (String option : question.getOptions()) {
                System.out.println("    " + CYAN + letter + RESET + ") " + option);
                letter++;
            }
        } else {
            for (char letter : visibleLetters) {
                System.out.println("    " + CYAN + letter + RESET + ") " + question.getOptionText(letter));
            }
        }

        System.out.println();
        System.out.printf("  ⏱  Time Remaining: %s%d seconds%s%n",
                timeRemaining <= 5 ? RED : YELLOW, timeRemaining, RESET);
        System.out.println("  " + DisplayHelper.createProgressBar(questionNum - 1, session.getTotalQuestions()));
        displaySessionStats(session);
    }

    /** Shows current score and accuracy during gameplay. */
    public void displaySessionStats(GameSession session) {
        System.out.println();
        System.out.printf("  Score: %s%d%s  |  Attempted: %d  |  Correct: %d  |  Accuracy: %.1f%%%n",
                GREEN, session.getCurrentScore(), RESET,
                session.getQuestionsAttempted(),
                session.getCorrectAnswers(),
                session.getAccuracy());
        if (session.getGameMode() == GameMode.SURVIVAL) {
            System.out.printf("  Lives Remaining: %s%d%s%n",
                    session.getSurvivalLives() <= 1 ? RED : GREEN,
                    session.getSurvivalLives(), RESET);
        }
        if (session.getCurrentStreak() >= 2) {
            System.out.printf("  🔥 Streak: %d consecutive correct!%n", session.getCurrentStreak());
        }
    }

    /** Displays lifeline menu options. */
    public void showLifelineOptions(boolean fiftyFifty, boolean skip, boolean hint) {
        System.out.println();
        System.out.println("  LIFELINES (once per game):");
        System.out.printf("    F - 50-50 %s%n", fiftyFifty ? "[Available]" : "[Used]");
        System.out.printf("    S - Skip Question %s%n", skip ? "[Available]" : "[Used]");
        System.out.printf("    H - Hint %s%n", hint ? "[Available]" : "[Used]");
        System.out.println("    (Enter F, S, or H before your answer, or just answer A-D)");
    }

    /** Prompts for answer with validation. Returns uppercase letter or lifeline command. */
    public String promptAnswer() {
        System.out.print("  Your answer (A/B/C/D) or lifeline (F/S/H): ");
        String input = scanner.nextLine().trim().toUpperCase();
        while (!isValidInput(input)) {
            System.out.print("  Invalid input! Enter A, B, C, D, F, S, or H: ");
            input = scanner.nextLine().trim().toUpperCase();
        }
        return input;
    }

    private boolean isValidInput(String input) {
        return input.equals("A") || input.equals("B") || input.equals("C")
                || input.equals("D") || input.equals("F") || input.equals("S")
                || input.equals("H");
    }

    /** Shows whether the answer was correct or incorrect. */
    public void showAnswerResult(boolean correct, boolean timedOut, Question question,
                                 char userAnswer, int pointsEarned) {
        System.out.println();
        if (timedOut) {
            System.out.println("  " + RED + BOLD + "⏰ TIME'S UP! The question is marked incorrect." + RESET);
        } else if (correct) {
            System.out.println("  " + GREEN + BOLD + "✓ CORRECT!" + RESET
                    + "  (+" + pointsEarned + " points)");
        } else {
            System.out.println("  " + RED + BOLD + "✗ INCORRECT!" + RESET
                    + "  Your answer: " + userAnswer
                    + "  |  Correct: " + question.getCorrectAnswer());
        }
        System.out.println();
        System.out.println("  " + CYAN + "Explanation: " + RESET + question.getExplanation());
        System.out.println();
        System.out.println("  " + MAGENTA + "Fun Fact: " + RESET + question.getFunFact());
        System.out.println();
        pause("  Press Enter to continue...");
    }

    /** Displays the end-of-game report. */
    public void showEndGameReport(GameSession session, String rank, List<Achievement> newAchievements) {
        DisplayHelper.clearScreen();
        System.out.println();
        DisplayHelper.printBorder();
        DisplayHelper.printCentered("GAME OVER — FINAL REPORT");
        DisplayHelper.printBorderBottom();
        System.out.println();
        System.out.printf("  Player:          %s%n", session.getPlayer().getName());
        System.out.printf("  Final Score:     %s%d%s%n", GREEN, session.getCurrentScore(), RESET);
        System.out.printf("  Total Questions: %d%n", session.getTotalQuestions());
        System.out.printf("  Correct:         %s%d%s%n", GREEN, session.getCorrectAnswers(), RESET);
        System.out.printf("  Wrong:           %s%d%s%n", RED, session.getWrongAnswers(), RESET);
        System.out.printf("  Accuracy:        %.1f%%%n", session.getAccuracy());
        System.out.printf("  Best Streak:     %d%n", session.getBestStreak());
        System.out.printf("  Rank:            %s%s%s%n", YELLOW, rank, RESET);
        System.out.printf("  Performance:     %s%n", DisplayHelper.getEncouragementMessage(session.getAccuracy()));
        System.out.println();

        if (!newAchievements.isEmpty()) {
            System.out.println("  NEW ACHIEVEMENTS:");
            for (Achievement a : newAchievements) {
                System.out.println("    " + a.getBadge() + " " + a.getTitle());
            }
            System.out.println();
        }

        DisplayHelper.printBorder();
        DisplayHelper.printCentered("Thanks for playing, " + session.getPlayer().getName() + "!");
        DisplayHelper.printBorderBottom();
        System.out.println();
    }

    /** Displays the top 10 leaderboard entries. */
    public void showLeaderboard(List<ScoreEntry> entries) {
        System.out.println();
        DisplayHelper.printBorder();
        DisplayHelper.printCentered("🏆 LEADERBOARD — TOP 10 🏆");
        DisplayHelper.printBorderBottom();
        if (entries.isEmpty()) {
            System.out.println("  No scores yet. Be the first to play!");
        } else {
            System.out.printf("  %-4s %-15s %-8s %-8s %-10s %-10s %s%n",
                    "Rank", "Player", "Score", "Accuracy", "Difficulty", "Mode", "Date");
            System.out.println("  " + "-".repeat(56));
            int rank = 1;
            for (ScoreEntry entry : entries) {
                String medal = rank == 1 ? "🥇" : rank == 2 ? "🥈" : rank == 3 ? "🥉" : "  ";
                System.out.printf("  %s%-2d %-15s %-8d %-7.1f%% %-10s %-10s %s%n",
                        medal, rank, truncate(entry.getPlayerName(), 15),
                        entry.getScore(), entry.getAccuracy(),
                        entry.getDifficulty().getDisplayName(),
                        truncate(entry.getGameMode().getDisplayName(), 10),
                        entry.getTimestamp().toLocalDate());
                rank++;
            }
        }
        System.out.println();
        pause("  Press Enter to return to menu...");
    }

    /** Displays all achievements and their unlock status. */
    public void showAchievements(List<Achievement> achievements) {
        System.out.println();
        DisplayHelper.printBorder();
        DisplayHelper.printCentered("ACHIEVEMENTS & BADGES");
        DisplayHelper.printBorderBottom();
        for (Achievement a : achievements) {
            if (a.isUnlocked()) {
                System.out.println("  " + GREEN + a + RESET);
            } else {
                System.out.println("  " + a.getTitle() + " — ???");
            }
        }
        System.out.println();
        pause("  Press Enter to return to menu...");
    }

    /** Shows detailed how-to-play instructions. */
    public void showHowToPlay() {
        System.out.println();
        DisplayHelper.printBorder();
        DisplayHelper.printCentered("HOW TO PLAY");
        DisplayHelper.printBorderBottom();
        System.out.println("""
          SCORING:
            Easy = 10 pts | Medium = 20 pts | Hard = 30 pts
            Streak bonus: 3+ correct = +10 pts | 5+ correct = +25 pts

          LIFELINES (one use each per game):
            50-50  — Removes two wrong answers
            Skip   — Skip the current question (no points)
            Hint   — Reveals a helpful clue

          GAME MODES:
            Practice       — Relaxed learning mode
            Timed Challenge — Strict per-question timer
            Survival       — Game ends after 3 wrong answers
            Daily Challenge — Unique questions each day

          TIPS:
            • Read explanations carefully to learn
            • Use lifelines on hard questions
            • Build streaks for bonus points!
        """);
        pause("  Press Enter to return to menu...");
    }

    public void showMessage(String message) {
        System.out.println("  " + message);
    }

    public void pause(String message) {
        System.out.print(message);
        scanner.nextLine();
    }

    public int promptIntChoice(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.printf("  Please enter a number between %d and %d.%n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("  Invalid number. Try again.");
            }
        }
    }

    public boolean confirm(String prompt) {
        System.out.print(prompt + " (Y/N): ");
        String input = scanner.nextLine().trim().toUpperCase();
        return input.equals("Y") || input.equals("YES");
    }

    private String truncate(String text, int maxLen) {
        if (text.length() <= maxLen) {
            return text;
        }
        return text.substring(0, maxLen - 2) + "..";
    }

    // ANSI color shortcuts
    private static final String RESET = DisplayHelper.RESET;
    private static final String BOLD = DisplayHelper.BOLD;
    private static final String GREEN = DisplayHelper.GREEN;
    private static final String RED = DisplayHelper.RED;
    private static final String YELLOW = DisplayHelper.YELLOW;
    private static final String CYAN = DisplayHelper.CYAN;
    private static final String MAGENTA = DisplayHelper.MAGENTA;
}
