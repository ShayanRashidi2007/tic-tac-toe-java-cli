# Tic-Tac-Toe Java CLI

Play Tic-Tac-Toe with a friend on the same computer. Take turns placing X and O on a 3×3 board in the terminal.

## Installation and Usage

### Option 1 — Play on Windows (x64)

The Windows launcher includes the Java compiler and runtime. You can play without installing Git or a Java Development Kit (JDK).

1. Open the [GitHub repository](https://github.com/ShayanRashidi2007/tic-tac-toe-java-cli) and select **Code → Download ZIP**.
2. Right-click the downloaded ZIP file and select **Extract All**.
3. Open the extracted folder containing `TicTacToe.exe` and the `game` folder.
4. Double-click `TicTacToe.exe` and wait for Player X’s first turn.

**Keep `TicTacToe.exe` and the `game` folder together.** The launcher compiles `game/Main.java` and `game/TicTacToe.java` each time you open it. If you see a message about missing source files, check that both files are in `game` and that you extracted the entire ZIP.

### Option 2 — Compile and run from source (Windows, macOS, or Linux)

Install a JDK that provides both `javac` and `java`. Git is optional if you download and extract the ZIP.

If you have Git, clone the repository and enter the project directory.

```bash
git clone https://github.com/ShayanRashidi2007/tic-tac-toe-java-cli.git
cd tic-tac-toe-java-cli
```

If you downloaded the ZIP, open a terminal in the extracted folder containing `game`. From there, compile and run the game.

```bash
javac -encoding UTF-8 -d out game/Main.java game/TicTacToe.java
java -cp out game.Main
```

The compiler places the compiled classes in `out/`. To play again, run `java -cp out game.Main`. Recompile after editing either Java file.

## How to Play

1. Player X goes first.
2. Enter a move as `row,column` and press Enter. Rows run from top to bottom and columns from left to right, both numbered 1 through 3.
3. For example, enter `1,2` for the top-middle cell or `2,2` for the center.
4. Players switch turns after each valid move. If a move is invalid or the cell is occupied, the same player tries again.
5. The first player to fill a row, column, or diagonal with their mark wins. A full board with no winner is a draw.

## Example Output

After the moves `1,1`, `2,1`, `1,2`, `2,2`, and `1,3`, Player X wins across the top row.

```text
 X | X | X
---+---+---
 O | O |
---+---+---
   |   |

The winner is X!
```

## Project Purpose

I built this game to practice object-oriented programming in Java, represent a board with a two-dimensional array, and validate user input.

## Problem Statement

The game needs to enforce the rules for two players sharing a terminal. It must reject invalid moves without skipping a turn, prevent players from overwriting marks, and distinguish a win on the final move from a draw.

## Features

- Displays the board before each turn and at the end of the game.
- Checks the input format, coordinate range, and availability of the selected cell.
- Detects wins across all three rows, all three columns, and both diagonals.
- Checks for a winner before declaring a draw.

## Technologies Used

- **Java** and `java.util.Scanner` for game logic and terminal input.
- **Two-dimensional integer array** for the board. X is stored as `1`, O as `-1`, and an empty cell as `0`. A line totaling `3` or `-3` identifies the winner.
- **JDK tools** for compiling and running the game.
- **C# and .NET Framework** for the Windows launcher, with a reduced Java distribution built using `jlink`.

## Project Structure

| File | Description |
| --- | --- |
| `TicTacToe.exe` | Windows x64 launcher that compiles the Java source files and starts the game. |
| `game/Main.java` | Creates the `Scanner` and `TicTacToe` objects and starts the game. |
| `game/TicTacToe.java` | Displays the board, validates moves, manages turns, and detects wins and draws. |
| `.gitignore` | Lists files and directories Git should ignore. |
| `README.md` | Explains how to run and play the game. |
