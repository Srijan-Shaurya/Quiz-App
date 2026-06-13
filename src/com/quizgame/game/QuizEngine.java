package com.quizgame.game;

import com.quizgame.enums.Category;
import com.quizgame.enums.Difficulty;
import com.quizgame.enums.GameMode;
import com.quizgame.model.GameSession;
import com.quizgame.model.Player;
import com.quizgame.model.Question;
import com.quizgame.model.ScoreEntry;
import com.quizgame.service.AchievementService;
import com.quizgame.service.LeaderboardService;
import com.quizgame.service.QuestionBank;
import com.quizgame.ui.Animations;
import com.quizgame.ui.ConsoleUI;
import com.quizgame.ui.DisplayHelper;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.*;

/**
 * Core quiz engine: orchestrates gameplay, timer, scoring, and lifelines.
 */
public class QuizEngine {
    private static final int DAILY_CHALLENGE_COUNT = 10;

    private final ConsoleUI ui;
    private final QuestionBank questionBank;
    private final LeaderboardService leaderboardService;
    private final AchievementService achievementService;
    private int totalGamesPlayed;

    public QuizEngine(ConsoleUI ui, QuestionBank questionBank,
                      LeaderboardService leaderboardService,
                      AchievementService achievementService) {
        this.ui = ui;
        this.questionBank = questionBank;
        this.leaderboardService = leaderboardService;
        this.achievementService = achievementService;
    }

    /** Starts a complete quiz session from setup through end report. */
    public void startGame(Player player) {
        Difficulty difficulty = ui.selectDifficulty();
        Category category = ui.selectCategory();
        GameMode gameMode = ui.selectGameMode();

        List<Question> questions = prepareQuestions(difficulty, category, gameMode);
        if (questions.isEmpty()) {
            ui.showMessage("No questions available for this selection. Try a different category.");
            return;
        }

        Collections.shuffle(questions);
        GameSession session = new GameSession(player, difficulty, gameMode, category, questions);
        LifelineManager lifelines = new LifelineManager();

        Animations.showLoading("Preparing your quiz", 1500);
        Animations.showCountdown();

        runQuizLoop(session, lifelines);
        finalizeGame(session);
    }

    /** Prepares the question list based on mode and filters. */
    private List<Question> prepareQuestions(Difficulty difficulty, Category category, GameMode gameMode) {
        if (gameMode == GameMode.DAILY_CHALLENGE) {
            return questionBank.getDailyChallengeQuestions(DAILY_CHALLENGE_COUNT);
        }
        return questionBank.getQuestions(difficulty, category);
    }

    /** Main gameplay loop — one question at a time. */
    private void runQuizLoop(GameSession session, LifelineManager lifelines) {
        List<Question> questions = session.getQuestions();

        for (int i = 0; i < questions.size(); i++) {
            if (session.isSurvivalOver()) {
                ui.showMessage("Survival Mode: You've run out of lives! Game Over.");
                break;
            }

            Question question = questions.get(i);
            handleSingleQuestion(session, question, i + 1, lifelines);
        }
    }

    /** Handles a single question including lifelines and timer. */
    private void handleSingleQuestion(GameSession session, Question question,
                                      int questionNum, LifelineManager lifelines) {
        int timeLimit = getTimeLimit(session, question);
        long deadlineMs = System.currentTimeMillis() + (timeLimit * 1000L);

        List<Character> visibleLetters = null;
        boolean hintShown = false;
        boolean skipped = false;
        String finalAnswer = null;
        boolean timedOut = false;

        while (System.currentTimeMillis() < deadlineMs) {
            int remaining = (int) ((deadlineMs - System.currentTimeMillis()) / 1000) + 1;
            if (remaining > timeLimit) {
                remaining = timeLimit;
            }

            DisplayHelper.clearScreen();
            ui.displayQuestion(question, session, questionNum, remaining, visibleLetters);
            if (hintShown) {
                ui.showMessage("Hint: " + question.getHint());
            }
            ui.showLifelineOptions(lifelines.isFiftyFiftyAvailable(),
                    lifelines.isSkipAvailable(), lifelines.isHintAvailable());

            int waitSeconds = Math.max(1, remaining);
            String input = promptWithTimeout(waitSeconds);

            if (input == null) {
                timedOut = true;
                break;
            }

            input = input.trim().toUpperCase();

            if (input.equals("F")) {
                if (lifelines.useFiftyFifty()) {
                    visibleLetters = question.getFiftyFiftyLetters();
                    ui.showMessage("50-50 activated! Two wrong options removed.");
                } else {
                    ui.showMessage("50-50 already used!");
                }
                continue;
            }
            if (input.equals("S")) {
                if (lifelines.useSkip()) {
                    ui.showMessage("Question skipped! No points awarded.");
                    skipped = true;
                } else {
                    ui.showMessage("Skip already used!");
                }
                break;
            }
            if (input.equals("H")) {
                if (lifelines.useHint()) {
                    hintShown = true;
                    ui.showMessage("Hint revealed!");
                } else {
                    ui.showMessage("Hint already used!");
                }
                continue;
            }
            if (input.equals("A") || input.equals("B") || input.equals("C") || input.equals("D")) {
                finalAnswer = input;
                break;
            }
            ui.showMessage("Invalid input! Enter A, B, C, D, F, S, or H.");
        }

        if (System.currentTimeMillis() >= deadlineMs && finalAnswer == null && !skipped) {
            timedOut = true;
        }

        session.incrementAttempted();

        if (skipped) {
            session.setSkippedCurrentQuestion(true);
            return;
        }

        if (timedOut) {
            session.recordWrong();
            ui.showAnswerResult(false, true, question, '?', 0);
            return;
        }

        char userAnswer = finalAnswer.charAt(0);
        boolean correct = question.isCorrect(userAnswer);
        int pointsEarned = 0;

        if (correct) {
            session.recordCorrect();
            pointsEarned = question.getDifficulty().getPoints();
            int streakBonus = session.calculateStreakBonus();
            if (streakBonus > 0) {
                pointsEarned += streakBonus;
                ui.showMessage("Streak bonus: +" + streakBonus + " points!");
            }
            session.addScore(pointsEarned);
            ui.showMessage(DisplayHelper.getEncouragementMessage(100));
        } else {
            session.recordWrong();
        }

        ui.showAnswerResult(correct, false, question, userAnswer, pointsEarned);
    }

    /** Gets time limit based on game mode and difficulty. */
    private int getTimeLimit(GameSession session, Question question) {
        if (session.getGameMode() == GameMode.PRACTICE) {
            return question.getDifficulty().getTimeLimitSeconds() + 15;
        }
        return question.getDifficulty().getTimeLimitSeconds();
    }

    /** Waits for user input with a timeout; returns null if time expires. */
    private String promptWithTimeout(int seconds) {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Future<String> future = executor.submit(() -> ui.promptAnswer());

        try {
            String result = future.get(seconds, TimeUnit.SECONDS);
            executor.shutdownNow();
            return result;
        } catch (TimeoutException e) {
            future.cancel(true);
            executor.shutdownNow();
            System.out.println();
            return null;
        } catch (InterruptedException e) {
            future.cancel(true);
            executor.shutdownNow();
            Thread.currentThread().interrupt();
            return null;
        } catch (ExecutionException e) {
            executor.shutdownNow();
            return null;
        }
    }

    /** Finalizes the game: leaderboard, achievements, and end report. */
    private void finalizeGame(GameSession session) {
        totalGamesPlayed++;
        session.getPlayer().incrementGamesPlayed();
        session.getPlayer().addToTotalScore(session.getCurrentScore());

        ScoreEntry entry = new ScoreEntry(
                session.getPlayer().getName(),
                session.getCurrentScore(),
                session.getCorrectAnswers(),
                session.getQuestionsAttempted(),
                session.getAccuracy(),
                session.getDifficulty(),
                session.getGameMode()
        );
        leaderboardService.addScore(entry);

        List<com.quizgame.model.Achievement> newAchievements =
                achievementService.evaluateSession(session, totalGamesPlayed);

        for (com.quizgame.model.Achievement a : newAchievements) {
            Animations.showAchievementUnlock(a.getBadge(), a.getTitle());
        }

        int maxPossible = session.getTotalQuestions() * session.getDifficulty().getPoints();
        String rank = DisplayHelper.getPerformanceRank(session.getCurrentScore(), maxPossible);
        int leaderboardRank = leaderboardService.getRank(session.getCurrentScore());

        ui.showEndGameReport(session, rank + " (Leaderboard #" + leaderboardRank + ")", newAchievements);
    }
}
