# Quiz Game — Console Edition

A feature-rich, menu-driven Java console quiz application inspired by Kahoot and Quizizz. Built with Object-Oriented Programming principles, clean code practices, and an engaging user experience.

## Features

- **30 multiple-choice questions** across 5 categories (Java, Programming, Data Structures, General Knowledge, Computer Science)
- **3 difficulty levels** (Easy / Medium / Hard) with distinct question sets and scoring
- **4 game modes**: Practice, Timed Challenge, Survival, Daily Challenge
- **Lifelines**: 50-50, Skip Question, Hint (one use each per game)
- **Timer system** with per-question countdown
- **Streak bonuses** for consecutive correct answers
- **Achievement system** with 8 unlockable badges
- **Leaderboard** with persistent file storage (Top 10)
- **ASCII art**, progress bars, loading animations, and countdown effects

## Project Structure

```
quiz-game/
├── src/com/quizgame/
│   ├── Main.java                  # Entry point
│   ├── QuizApplication.java       # Application controller & menu loop
│   ├── enums/
│   │   ├── Difficulty.java        # Easy, Medium, Hard with points & timers
│   │   ├── Category.java          # Question categories
│   │   └── GameMode.java          # Practice, Timed, Survival, Daily
│   ├── model/
│   │   ├── Question.java          # Question data model
│   │   ├── Player.java            # Player identity & stats
│   │   ├── GameSession.java       # Active session state
│   │   ├── ScoreEntry.java        # Leaderboard entry
│   │   └── Achievement.java       # Achievement/badge model
│   ├── service/
│   │   ├── QuestionBank.java      # Question repository (30 questions)
│   │   ├── LeaderboardService.java # File-based leaderboard
│   │   └── AchievementService.java # Achievement tracking
│   ├── game/
│   │   ├── QuizEngine.java        # Core gameplay logic
│   │   └── LifelineManager.java   # Lifeline state management
│   └── ui/
│       ├── ConsoleUI.java         # Menus, displays, input
│       ├── DisplayHelper.java     # Borders, progress bars, colors
│       └── Animations.java        # Loading & countdown animations
├── data/
│   └── leaderboard.txt            # Auto-created at runtime
├── run.sh                         # Compile & run script
└── README.md
```

## How to Run

**Requirements:** Java 11 or higher

```bash
cd ~/IdeaProjects/quiz-game
chmod +x run.sh
./run.sh
```

Or compile manually:

```bash
mkdir -p out data
find src -name "*.java" > out/sources.txt
javac -d out @out/sources.txt
java -cp out com.quizgame.Main
```

## How It Works

1. **Startup** — Loads the leaderboard from `data/leaderboard.txt`, shows welcome ASCII art, and prompts for the player's name.

2. **Main Menu** — Choose to start a game, view leaderboard, check achievements, read instructions, or exit.

3. **Game Setup** — Select difficulty, category (or mixed), and game mode. Questions are shuffled randomly.

4. **Gameplay Loop** — For each question:
   - Display question, options, timer, progress bar, and live stats
   - Accept answer (A-D) or lifeline (F/S/H) within the time limit
   - Show correct/incorrect result with explanation and fun fact
   - Award points with streak bonuses

5. **End Report** — Shows final score, accuracy, rank, performance message, and any new achievements. Score is saved to the leaderboard.

## Scoring

| Difficulty | Points | Timer |
|------------|--------|-------|
| Easy       | 10     | 30s   |
| Medium     | 20     | 25s   |
| Hard       | 30     | 20s   |

**Streak Bonuses:** 3+ correct in a row = +10 pts | 5+ correct = +25 pts

## Sample Output

```
   ██████╗ ██╗   ██╗██╗███████╗    ██████╗  █████╗ ███╗   ███╗███████╗
  ██╔═══██╗██║   ██║██║╚══███╔╝   ██╔════╝ ██╔══██╗████╗ ████║██╔════╝
  ...

╔════════════════════════════════════════════════════════════╗
║              Welcome to Quiz Game — Console Edition!       ║
╚════════════════════════════════════════════════════════════╝

  Enter your name: Alice
  Welcome, Alice! Let's play!

╔════════════════════════════════════════════════════════════╗
║                        MAIN MENU                           ║
╚════════════════════════════════════════════════════════════╝
  1. Start New Game
  2. View Leaderboard
  ...

╔════════════════════════════════════════════════════════════╗
║ Question 4/8  |  Java  |  Medium                           ║
╚════════════════════════════════════════════════════════════╝

  Which OOP principle restricts direct access to object fields?

    A) Inheritance
    B) Polymorphism
    C) Encapsulation
    D) Abstraction

  ⏱  Time Remaining: 22 seconds
  [##########--------------------] 38%

  Score: 40  |  Attempted: 3  |  Correct: 2  |  Accuracy: 66.7%
  🔥 Streak: 2 consecutive correct!

  ✓ CORRECT!  (+20 points)
  Explanation: Encapsulation hides internal state...
  Fun Fact: Encapsulation helps maintain data integrity...
```

## Future Improvements

- **GUI version** using JavaFX or Swing for richer visuals
- **Database backend** (SQLite/MySQL) instead of flat-file leaderboard
- **Multiplayer mode** with socket networking for live competitions
- **Question import** from JSON/CSV files for easy content management
- **Sound effects** using Java AudioSystem for correct/wrong/timer sounds
- **Difficulty adaptation** that adjusts question difficulty based on performance
- **More question packs** downloadable as expansion modules
- **Unit tests** with JUnit for game logic and scoring validation
- **Internationalization** (i18n) for multi-language support
- **REST API** to serve questions to web/mobile clients

## License

Educational project — free to use and modify.
