package com.quizgame.service;

import com.quizgame.enums.Category;
import com.quizgame.enums.Difficulty;
import com.quizgame.model.Question;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

/**
 * Central repository of all quiz questions, organized by difficulty and category.
 */
public class QuestionBank {
    private final List<Question> allQuestions;

    public QuestionBank() {
        allQuestions = new ArrayList<>();
        loadAllQuestions();
    }

    /** Returns questions filtered by difficulty and optional category. */
    public List<Question> getQuestions(Difficulty difficulty, Category category) {
        return allQuestions.stream()
                .filter(q -> q.getDifficulty() == difficulty)
                .filter(q -> category == null || q.getCategory() == category)
                .collect(Collectors.toList());
    }

    /** Returns a shuffled set of questions for daily challenge based on today's date. */
    public List<Question> getDailyChallengeQuestions(int count) {
        long seed = LocalDate.now().toEpochDay();
        Random random = new Random(seed);
        List<Question> shuffled = new ArrayList<>(allQuestions);
        Collections.shuffle(shuffled, random);
        int limit = Math.min(count, shuffled.size());
        return new ArrayList<>(shuffled.subList(0, limit));
    }

    public int getTotalQuestionCount() {
        return allQuestions.size();
    }

    /** Initializes the question bank with 24+ questions across all categories and difficulties. */
    private void loadAllQuestions() {
        // ── EASY QUESTIONS (8) ──
        allQuestions.add(new Question(1,
                "Which keyword is used to create an object in Java?",
                new String[]{"new", "create", "object", "make"}, 'A',
                "The 'new' keyword allocates memory and invokes the constructor to create objects.",
                "Think about memory allocation...",
                "Java was originally called 'Oak' before being renamed in 1995.",
                Difficulty.EASY, Category.JAVA));

        allQuestions.add(new Question(2,
                "What does HTML stand for?",
                new String[]{"Hyper Text Markup Language", "High Tech Modern Language",
                        "Hyper Transfer Mark Language", "Home Tool Markup Language"}, 'A',
                "HTML is the standard markup language for creating web pages.",
                "It's a markup language, not a programming language.",
                "The first website ever created is still online at info.cern.ch.",
                Difficulty.EASY, Category.PROGRAMMING));

        allQuestions.add(new Question(3,
                "Which data structure uses FIFO (First In, First Out)?",
                new String[]{"Stack", "Queue", "Tree", "Graph"}, 'B',
                "A Queue processes elements in the order they arrive — first in, first out.",
                "Think of a line of people waiting...",
                "Queues are used in printer spooling and task scheduling.",
                Difficulty.EASY, Category.DATA_STRUCTURES));

        allQuestions.add(new Question(4,
                "What is the capital of France?",
                new String[]{"London", "Berlin", "Paris", "Madrid"}, 'C',
                "Paris has been the capital of France since 987 AD.",
                "Known as the City of Light...",
                "The Eiffel Tower was built for the 1889 World's Fair.",
                Difficulty.EASY, Category.GENERAL_KNOWLEDGE));

        allQuestions.add(new Question(5,
                "What does CPU stand for?",
                new String[]{"Central Processing Unit", "Computer Personal Unit",
                        "Central Program Utility", "Core Processing Utility"}, 'A',
                "The CPU is the brain of the computer, executing instructions.",
                "It's the main processor of a computer.",
                "Modern CPUs can execute billions of instructions per second.",
                Difficulty.EASY, Category.COMPUTER_SCIENCE));

        allQuestions.add(new Question(6,
                "Which method is the entry point of a Java application?",
                new String[]{"start()", "main()", "run()", "init()"}, 'B',
                "public static void main(String[] args) is the standard entry point.",
                "It's a four-letter method name...",
                "main() must be public, static, and void.",
                Difficulty.EASY, Category.JAVA));

        allQuestions.add(new Question(7,
                "Which loop is guaranteed to execute at least once?",
                new String[]{"for", "while", "do-while", "foreach"}, 'C',
                "do-while checks the condition after executing the body.",
                "The condition is checked at the bottom...",
                "do-while is useful for menu-driven programs.",
                Difficulty.EASY, Category.PROGRAMMING));

        allQuestions.add(new Question(8,
                "What is the time complexity of accessing an element in an array by index?",
                new String[]{"O(n)", "O(log n)", "O(1)", "O(n²)"}, 'C',
                "Array index access is constant time O(1) due to direct memory addressing.",
                "Direct access — no searching needed.",
                "Arrays store elements in contiguous memory locations.",
                Difficulty.EASY, Category.DATA_STRUCTURES));

        // ── MEDIUM QUESTIONS (8) ──
        allQuestions.add(new Question(9,
                "Which OOP principle restricts direct access to object fields?",
                new String[]{"Inheritance", "Polymorphism", "Encapsulation", "Abstraction"}, 'C',
                "Encapsulation hides internal state and requires access through methods.",
                "Think 'private fields, public getters/setters'...",
                "Encapsulation helps maintain data integrity and reduces coupling.",
                Difficulty.MEDIUM, Category.JAVA));

        allQuestions.add(new Question(10,
                "What is the output of: System.out.println(5 + \"5\");",
                new String[]{"10", "55", "5 5", "Error"}, 'B',
                "String concatenation occurs when one operand is a String: '5' + '5' = '55'.",
                "When a String is involved, + means concatenation.",
                "Java uses + for both addition and string concatenation.",
                Difficulty.MEDIUM, Category.JAVA));

        allQuestions.add(new Question(11,
                "Which sorting algorithm has average time complexity O(n log n)?",
                new String[]{"Bubble Sort", "Selection Sort", "Merge Sort", "Insertion Sort"}, 'C',
                "Merge Sort consistently achieves O(n log n) in all cases.",
                "It uses a divide-and-conquer approach.",
                "Merge Sort was invented by John von Neumann in 1945.",
                Difficulty.MEDIUM, Category.DATA_STRUCTURES));

        allQuestions.add(new Question(12,
                "What does the 'git commit' command do?",
                new String[]{"Uploads to remote", "Saves changes to local repository",
                        "Creates a new branch", "Merges branches"}, 'B',
                "git commit records staged changes to the local repository history.",
                "It creates a snapshot of your staged changes.",
                "Git was created by Linus Torvalds in 2005 for Linux development.",
                Difficulty.MEDIUM, Category.PROGRAMMING));

        allQuestions.add(new Question(13,
                "Which protocol is used for secure web browsing?",
                new String[]{"HTTP", "FTP", "HTTPS", "SMTP"}, 'C',
                "HTTPS encrypts data using TLS/SSL for secure communication.",
                "The 'S' stands for Secure.",
                "HTTPS uses port 443 by default.",
                Difficulty.MEDIUM, Category.COMPUTER_SCIENCE));

        allQuestions.add(new Question(14,
                "What is polymorphism in OOP?",
                new String[]{"Hiding data", "Multiple forms of a method",
                        "Creating objects", "Deleting objects"}, 'B',
                "Polymorphism allows objects of different types to respond to the same method call.",
                "Poly = many, morph = forms.",
                "Method overriding and overloading are forms of polymorphism.",
                Difficulty.MEDIUM, Category.PROGRAMMING));

        allQuestions.add(new Question(15,
                "Which planet is known as the Red Planet?",
                new String[]{"Venus", "Jupiter", "Mars", "Saturn"}, 'C',
                "Mars appears red due to iron oxide (rust) on its surface.",
                "Named after the Roman god of war.",
                "A day on Mars is about 24 hours and 37 minutes.",
                Difficulty.MEDIUM, Category.GENERAL_KNOWLEDGE));

        allQuestions.add(new Question(16,
                "What is a binary search tree property?",
                new String[]{"All nodes have two children", "Left < Root < Right",
                        "All leaves at same level", "Nodes sorted by insertion order"}, 'B',
                "In a BST, left subtree values are less than root, right subtree values are greater.",
                "Compare left and right relative to the root.",
                "BSTs enable efficient O(log n) search when balanced.",
                Difficulty.MEDIUM, Category.DATA_STRUCTURES));

        // ── HARD QUESTIONS (8) ──
        allQuestions.add(new Question(17,
                "Which design pattern ensures only one instance of a class exists?",
                new String[]{"Factory", "Singleton", "Observer", "Strategy"}, 'B',
                "Singleton restricts instantiation to a single object with global access.",
                "One instance to rule them all...",
                "Singleton is commonly used for database connections and loggers.",
                Difficulty.HARD, Category.JAVA));

        allQuestions.add(new Question(18,
                "What is the time complexity of Quick Sort in the average case?",
                new String[]{"O(n)", "O(n log n)", "O(n²)", "O(log n)"}, 'B',
                "Quick Sort averages O(n log n) but degrades to O(n²) in worst case.",
                "Same as Merge Sort on average.",
                "Quick Sort is often faster in practice due to cache efficiency.",
                Difficulty.HARD, Category.DATA_STRUCTURES));

        allQuestions.add(new Question(19,
                "Which Java collection does NOT allow duplicate elements?",
                new String[]{"ArrayList", "LinkedList", "HashSet", "PriorityQueue"}, 'C',
                "HashSet implements the Set interface and rejects duplicate entries.",
                "It's a Set implementation.",
                "HashSet uses hashCode() and equals() to detect duplicates.",
                Difficulty.HARD, Category.JAVA));

        allQuestions.add(new Question(20,
                "What is the halting problem?",
                new String[]{"A sorting algorithm", "An undecidable problem",
                        "A networking protocol", "A memory leak"}, 'B',
                "The halting problem proves no general algorithm can determine if any program will halt.",
                "Alan Turing proved this in 1936.",
                "The halting problem is a fundamental result in computability theory.",
                Difficulty.HARD, Category.COMPUTER_SCIENCE));

        allQuestions.add(new Question(21,
                "Which Big-O notation represents exponential time complexity?",
                new String[]{"O(n)", "O(n²)", "O(2ⁿ)", "O(log n)"}, 'C',
                "O(2ⁿ) grows exponentially — doubling input doubles computation time.",
                "Think of powers of 2.",
                "Brute-force solutions to the Traveling Salesman Problem are O(n!).",
                Difficulty.HARD, Category.COMPUTER_SCIENCE));

        allQuestions.add(new Question(22,
                "What is dependency injection?",
                new String[]{"Importing libraries", "Providing dependencies externally",
                        "Deleting unused code", "Compiling dependencies"}, 'B',
                "DI provides objects their dependencies rather than creating them internally.",
                "Dependencies are 'injected' from outside.",
                "DI improves testability and reduces coupling between classes.",
                Difficulty.HARD, Category.PROGRAMMING));

        allQuestions.add(new Question(23,
                "Who developed the theory of relativity?",
                new String[]{"Newton", "Einstein", "Tesla", "Bohr"}, 'B',
                "Albert Einstein published Special Relativity in 1905 and General Relativity in 1915.",
                "E = mc²",
                "Einstein won the Nobel Prize in Physics in 1921.",
                Difficulty.HARD, Category.GENERAL_KNOWLEDGE));

        allQuestions.add(new Question(24,
                "Which traversal visits root, left, then right?",
                new String[]{"Inorder", "Preorder", "Postorder", "Level-order"}, 'B',
                "Preorder: Root → Left → Right. Used to copy tree structure.",
                "Root comes first.",
                "Preorder is used to serialize and deserialize binary trees.",
                Difficulty.HARD, Category.DATA_STRUCTURES));

        // ── BONUS QUESTIONS for category variety (6 more) ──
        allQuestions.add(new Question(25,
                "Which access modifier allows access within the same package?",
                new String[]{"private", "protected", "default (package-private)", "public"}, 'C',
                "Package-private (no modifier) allows access within the same package only.",
                "It's the default when no modifier is specified.",
                "Java has four access levels: private, default, protected, public.",
                Difficulty.MEDIUM, Category.JAVA));

        allQuestions.add(new Question(26,
                "What is recursion?",
                new String[]{"A loop variant", "A function calling itself",
                        "A data type", "A compiler error"}, 'B',
                "Recursion occurs when a method invokes itself with a smaller subproblem.",
                "The function calls itself.",
                "Every recursive function needs a base case to prevent infinite loops.",
                Difficulty.EASY, Category.PROGRAMMING));

        allQuestions.add(new Question(27,
                "Which Nobel Prize did Marie Curie win twice?",
                new String[]{"Literature and Peace", "Physics and Chemistry",
                        "Medicine and Physics", "Chemistry and Peace"}, 'B',
                "Marie Curie won Physics (1903) and Chemistry (1911) — the only person with two science Nobels.",
                "She worked with radioactivity.",
                "She discovered polonium and radium.",
                Difficulty.HARD, Category.GENERAL_KNOWLEDGE));

        allQuestions.add(new Question(28,
                "What is the maximum value of a byte in Java?",
                new String[]{"255", "127", "256", "65535"}, 'B',
                "Java bytes are signed 8-bit integers ranging from -128 to 127.",
                "Signed integers — half positive, half negative.",
                "Java has 8 primitive types: byte, short, int, long, float, double, char, boolean.",
                Difficulty.MEDIUM, Category.JAVA));

        allQuestions.add(new Question(29,
                "Which data structure is used for implementing DFS?",
                new String[]{"Queue", "Stack", "Heap", "Hash Map"}, 'B',
                "Depth-First Search uses a Stack (explicit or via recursion call stack).",
                "LIFO structure for backtracking.",
                "BFS uses a Queue instead.",
                Difficulty.MEDIUM, Category.DATA_STRUCTURES));

        allQuestions.add(new Question(30,
                "What year was the first iPhone released?",
                new String[]{"2005", "2007", "2009", "2010"}, 'B',
                "Apple released the first iPhone on June 29, 2007.",
                "Steve Jobs announced it in January 2007.",
                "The first iPhone had no App Store — it came in 2008.",
                Difficulty.EASY, Category.GENERAL_KNOWLEDGE));
    }
}
