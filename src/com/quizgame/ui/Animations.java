package com.quizgame.ui;

/**
 * Console animations: loading spinners, countdowns, and decorative effects.
 */
public final class Animations {

    private Animations() {
    }

    /** Displays a loading animation with a custom message. */
    public static void showLoading(String message, int durationMs) {
        char[] frames = {'|', '/', '-', '\\'};
        long start = System.currentTimeMillis();
        int frame = 0;
        try {
            while (System.currentTimeMillis() - start < durationMs) {
                System.out.print("\r  " + frames[frame % frames.length] + " " + message);
                frame++;
                Thread.sleep(120);
            }
            System.out.print("\r  ✓ " + message + " Done!   \n");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println();
        }
    }

    /** Displays a 3-2-1-GO countdown before the quiz starts. */
    public static void showCountdown() {
        System.out.println();
        try {
            for (int i = 3; i >= 1; i--) {
                System.out.print("\r  Starting in... " + i + " ");
                Thread.sleep(800);
            }
            System.out.print("\r  GO! Let's Quiz! 🚀          \n\n");
            Thread.sleep(400);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /** Brief pulse animation when an achievement is unlocked. */
    public static void showAchievementUnlock(String badge, String title) {
        System.out.println();
        for (int i = 0; i < 3; i++) {
            System.out.print("\r  ★ ACHIEVEMENT UNLOCKED ★  ");
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
            System.out.print("\r                           ");
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        System.out.println("\r  " + badge + " Achievement Unlocked: " + title);
        System.out.println();
    }

    /** Typing effect for important messages. */
    public static void typeMessage(String message, int delayMs) {
        for (char c : message.toCharArray()) {
            System.out.print(c);
            try {
                Thread.sleep(delayMs);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        System.out.println();
    }
}
