package com.quizgame.model;

import com.quizgame.enums.Category;
import com.quizgame.enums.Difficulty;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Represents a multiple-choice quiz question with options, answer, and metadata.
 */
public class Question {
    private final int id;
    private final String text;
    private final List<String> options;
    private final char correctAnswer;
    private final String explanation;
    private final String hint;
    private final String funFact;
    private final Difficulty difficulty;
    private final Category category;

    public Question(int id, String text, String[] options, char correctAnswer,
                    String explanation, String hint, String funFact,
                    Difficulty difficulty, Category category) {
        this.id = id;
        this.text = text;
        this.options = new ArrayList<>(Arrays.asList(options));
        this.correctAnswer = Character.toUpperCase(correctAnswer);
        this.explanation = explanation;
        this.hint = hint;
        this.funFact = funFact;
        this.difficulty = difficulty;
        this.category = category;
    }

    public int getId() {
        return id;
    }

    public String getText() {
        return text;
    }

    public List<String> getOptions() {
        return Collections.unmodifiableList(options);
    }

    public char getCorrectAnswer() {
        return correctAnswer;
    }

    public String getExplanation() {
        return explanation;
    }

    public String getHint() {
        return hint;
    }

    public String getFunFact() {
        return funFact;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public Category getCategory() {
        return category;
    }

    public int getCorrectIndex() {
        return correctAnswer - 'A';
    }

    public String getOptionText(char letter) {
        int index = Character.toUpperCase(letter) - 'A';
        if (index < 0 || index >= options.size()) {
            return null;
        }
        return options.get(index);
    }

    public boolean isCorrect(char answer) {
        return Character.toUpperCase(answer) == correctAnswer;
    }

    /**
     * Returns a copy of options with only two incorrect choices removed (50-50 lifeline).
     */
    public List<String> getFiftyFiftyOptions() {
        List<Integer> incorrectIndices = new ArrayList<>();
        for (int i = 0; i < options.size(); i++) {
            if (i != getCorrectIndex()) {
                incorrectIndices.add(i);
            }
        }
        Collections.shuffle(incorrectIndices);
        int remove1 = incorrectIndices.get(0);
        int remove2 = incorrectIndices.get(1);

        List<String> reduced = new ArrayList<>();
        for (int i = 0; i < options.size(); i++) {
            if (i != remove1 && i != remove2) {
                reduced.add(options.get(i));
            }
        }
        return reduced;
    }

    /**
     * Returns the letters (A-D) still visible after applying 50-50.
     */
    public List<Character> getFiftyFiftyLetters() {
        List<Integer> incorrectIndices = new ArrayList<>();
        for (int i = 0; i < options.size(); i++) {
            if (i != getCorrectIndex()) {
                incorrectIndices.add(i);
            }
        }
        Collections.shuffle(incorrectIndices);
        int remove1 = incorrectIndices.get(0);
        int remove2 = incorrectIndices.get(1);

        List<Character> letters = new ArrayList<>();
        for (int i = 0; i < options.size(); i++) {
            if (i != remove1 && i != remove2) {
                letters.add((char) ('A' + i));
            }
        }
        return letters;
    }
}
