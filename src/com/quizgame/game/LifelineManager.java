package com.quizgame.game;

/**
 * Manages lifeline availability and usage during a quiz session.
 */
public class LifelineManager {
    private boolean fiftyFiftyAvailable = true;
    private boolean skipAvailable = true;
    private boolean hintAvailable = true;

    public boolean isFiftyFiftyAvailable() {
        return fiftyFiftyAvailable;
    }

    public boolean isSkipAvailable() {
        return skipAvailable;
    }

    public boolean isHintAvailable() {
        return hintAvailable;
    }

    public boolean useFiftyFifty() {
        if (!fiftyFiftyAvailable) {
            return false;
        }
        fiftyFiftyAvailable = false;
        return true;
    }

    public boolean useSkip() {
        if (!skipAvailable) {
            return false;
        }
        skipAvailable = false;
        return true;
    }

    public boolean useHint() {
        if (!hintAvailable) {
            return false;
        }
        hintAvailable = false;
        return true;
    }

    public void displayStatus() {
        System.out.printf("  Lifelines — 50-50: %s | Skip: %s | Hint: %s%n",
                fiftyFiftyAvailable ? "✓" : "✗",
                skipAvailable ? "✓" : "✗",
                hintAvailable ? "✓" : "✗");
    }
}
