# Tic-Tac-Toe Game (Java Swing)

A simple Tic-Tac-Toe (naughts and crosses) desktop game implemented in Java using Swing. The game is a local, two-player application using a 3x3 grid of buttons. Player X starts first by default.

## Features
- 3x3 Tic-Tac-Toe board implemented with Swing `JButton`s.
- Alternating players: X (red) and O (blue).
- Win detection for rows, columns and diagonals.
- Draw detection.
- Automatic reset after a win or draw.
- Lightweight: no external libraries required (only the standard JDK).

## Prerequisites
- Java Development Kit (JDK) 8 or higher installed and `javac`/`java` available on your PATH.

## Files
- `TicTacToe.java` — main source containing the GUI and game logic (not included in this README).

Save your Java source into a file named `TicTacToe.java` in the project directory.

## Compile and Run

1. Open a terminal in the directory where `TicTacToe.java` is saved.

2. Compile:
```
javac TicTacToe.java
```

3. Run:
```
java TicTacToe
```

Alternatively, create a runnable JAR:
```
javac TicTacToe.java
jar cfe TicTacToe.jar TicTacToe TicTacToe.class
java -jar TicTacToe.jar
```

## Gameplay
- Click an empty cell to place your mark.
- X starts first, then players alternate.
- When a player wins or the board is full (draw), a dialog appears and the board resets.

## Customization ideas
- Allow selecting the starting player (X/O).
- Add a scoreboard to track wins/draws between rounds.
- Add an AI opponent (minimax or heuristics).
- Make board size configurable (e.g., 4x4 with adjustable win length).
- Improve UI: animations, themes, responsive resizing.

## Troubleshooting
- If the window does not appear, make sure you have a working GUI environment (not a headless server).
- Use a compatible JDK (Swing is provided in standard Oracle/OpenJDK distributions).

## License
You can add any open-source license you prefer. Example: MIT.

## Contributing
Feel free to fork, modify, and send PRs. Small, focused changes are easiest to review (bugfixes, UI improvements, AI opponent).

Enjoy the game!
```
