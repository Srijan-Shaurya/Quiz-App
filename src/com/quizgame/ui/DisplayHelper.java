package com.quizgame.ui;

/**
 * Helper methods for formatting console output: borders, progress bars, and colors via ANSI.
 */
public final class DisplayHelper {

    public static final String RESET = "\u001B[0m";
    public static final String BOLD = "\u001B[1m";
    public static final String GREEN = "\u001B[32m";
    public static final String RED = "\u001B[31m";
    public static final String YELLOW = "\u001B[33m";
    public static final String CYAN = "\u001B[36m";
    public static final String MAGENTA = "\u001B[35m";
    public static final String BLUE = "\u001B[34m";

    private static final int BORDER_WIDTH = 60;

    private DisplayHelper() {
    }

    /** Prints a horizontal decorative border. */
    public static void printBorder() {
        System.out.println("╔" + "═".repeat(BORDER_WIDTH) + "╗");
    }

    public static void printBorderBottom() {
        System.out.println("╚" + "═".repeat(BORDER_WIDTH) + "╝");
    }

    /** Centers text within the border width. */
    public static void printCentered(String text) {
        int padding = (BORDER_WIDTH - text.length()) / 2;
        if (padding < 0) {
            padding = 0;
        }
        System.out.println("║" + " ".repeat(padding) + text
                + " ".repeat(BORDER_WIDTH - padding - text.length()) + "║");
    }

    /** Prints a line with left-aligned content inside borders. */
    public static void printLine(String text) {
        if (text.length() > BORDER_WIDTH) {
            text = text.substring(0, BORDER_WIDTH);
        }
        System.out.println("║ " + text + " ".repeat(Math.max(0, BORDER_WIDTH - 1 - text.length())) + "║");
    }

    /** Renders a progress bar with percentage. */
    public static String createProgressBar(int current, int total) {
        int barWidth = 30;
        double percent = total == 0 ? 0 : (current * 100.0) / total;
        int filled = (int) ((percent / 100.0) * barWidth);
        StringBuilder bar = new StringBuilder("[");
        for (int i = 0; i < barWidth; i++) {
            bar.append(i < filled ? '#' : '-');
        }
        bar.append("] ").append(String.format("%.0f%%", percent));
        return bar.toString();
    }

    /** Returns an encouraging message based on accuracy percentage. */
    public static String getEncouragementMessage(double accuracy) {
        if (accuracy >= 90) {
            return GREEN + BOLD + "★ Excellent! ★" + RESET;
        } else if (accuracy >= 75) {
            return GREEN + "Great Job!" + RESET;
        } else if (accuracy >= 50) {
            return YELLOW + "Keep Going!" + RESET;
        } else {
            return CYAN + "Almost There! Practice makes perfect!" + RESET;
        }
    }

    /** Returns a performance rank label based on final score. */
    public static String getPerformanceRank(int score, int maxPossible) {
        double ratio = maxPossible == 0 ? 0 : (double) score / maxPossible;
        if (ratio >= 0.9) {
            return "S — Quiz Master";
        } else if (ratio >= 0.75) {
            return "A — Expert";
        } else if (ratio >= 0.6) {
            return "B — Skilled";
        } else if (ratio >= 0.4) {
            return "C — Learner";
        }
        return "D — Beginner";
    }

    /** Clears the console (cross-platform best effort). */
    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
