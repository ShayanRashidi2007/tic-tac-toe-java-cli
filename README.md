# Tic-Tac-Toe Java CLI

A two-player Tic-Tac-Toe game implemented in Java using a command-line interface (CLI).

## Project Purpose

The purpose of this project is to implement the classic Tic-Tac-Toe game in Java while gaining practical experience with object-oriented programming, two-dimensional arrays, game logic, and user input validation.

## Problem Statement

This project allows two players to play Tic-Tac-Toe directly in the terminal. The program manages the game board, handles player turns, validates moves, and automatically determines whether the game has ended in a win or a draw.

## Features

- Two-player gameplay on a 3×3 board.
- Interactive command-line interface.
- Automatic player turn management.
- Horizontal, vertical, and diagonal win detection.
- Draw detection.
- User input validation and error handling.
- Prevention of moves in occupied cells.

## Technologies Used

- Java
- Java Development Kit (JDK)
- Java Scanner for user input
- Object-Oriented Programming (OOP)
- Two-dimensional arrays

## Installation and Usage

### Prerequisites

Make sure that Git and the Java Development Kit (JDK) are installed on your computer.

### 1. Clone the repository

```bash
git clone https://github.com/ShayanRashidi2007/tic-tac-toe-java-cli.git
```

### 2. Navigate to the project directory

```bash
cd tic-tac-toe-java-cli
```

### 3. Compile the Java source files

```bash
javac -d out game/Main.java game/TicTacToe.java
```

### 4. Run the application

```bash
java -cp out game.Main
```

## How to Play

1. Player X starts the game.
2. Enter the row and column numbers separated by a comma.
3. Both numbers must be between 1 and 3.
4. Players alternate turns after each valid move.
5. The first player to place three matching symbols in a row,
column, or diagonal wins.
6. If all cells are occupied without a winner, the game ends in a draw.

For example, entering `1,2` places the current player's symbol
in the first row and second column.

## Project Structure

```text
tic-tac-toe-java-cli/
├── game/
│   ├── Main.java
│   └── TicTacToe.java
├── .gitignore
└── README.md
```

| File | Description |
| --- | --- |
| `game/Main.java` | Entry point of the application. Initializes the Scanner and TicTacToe object and starts the game. |
| `game/TicTacToe.java` | Contains the game logic, board management, input validation, and result detection. |
| `.gitignore` | Specifies files and directories that should be excluded from Git. |
| `README.md` | Provides project documentation and usage instructions. |

## Example Output

An example of a completed game in which Player X wins:

```text
 X | X | X
---+---+---
 O | O |
---+---+---
   |   |

The winner is X!
```