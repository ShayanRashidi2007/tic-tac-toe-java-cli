package game;
import java.util.Scanner;

public class TicTacToe {
    // Make the instance variables
    private int[][] board;
    private String currentPlayer;
    private String winnerPlayer;
    private Scanner scanner;

    // Constructor
    public TicTacToe(int[][] board, Scanner scanner) {
        this.board = board;
        this.currentPlayer = "";
        this.winnerPlayer = "";
        this.scanner = scanner;
    }

    // Method for starting the game
    public void startGame() {
        // First fill the board with empty spaces
        fillBoard();
        while (true) {
            // Then display board and ask user
            displayAndAsk();

            // Check the game results. If it has ended, stop the game
            boolean gameEnded = determineGameResult();
            if (gameEnded)
                return;
        }
    }

    // Method for filling the board at the beginning of each game
    private void fillBoard() {
        // Fill the board with zeros, and set the current player as X
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                board[i][j] = 0;
            }
        }

        currentPlayer = "X";
    }

    // Method for displaying the board
    private void displayBoard() {
        // Add blank lines before and after for increased readability
        System.out.println();

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                // Make a temporary variable to show in the board
                String elementToShow = "";

                // First consider if the number is -1, 0 or 1
                if (board[i][j] == 1)
                    elementToShow = "X";
                else if (board[i][j] == -1)
                    elementToShow = "O";
                else
                    elementToShow = " ";

                // If it's the last element, don't add the vertical line, otherwise add it
                if (j == board[i].length - 1)
                    System.out.print(String.format(" %s ", elementToShow));
                else
                    System.out.print(String.format(" %s |", elementToShow));
            }

            // Go to a new line, and add the horizontal line only if it isn't the last row
            if (i != board.length - 1) {
                System.out.println("\n---+---+---");
            } else
                System.out.println();
        }

        System.out.println();
    }

    // Method for asking the user to add something
    private boolean askUser() {
        // Inform the current players turn, and remove whitespaces from it
        System.out.println("Player " + currentPlayer + " takes a turn.");
        System.out.print("Enter the numbers to insert to cell (Insert row and col, separated by a comma): ");
        String userInput = scanner.nextLine().trim();

        // If the input is empty, show an error and try again
        if (userInput.isEmpty()) {
            System.out.println("\nError: Input cannot be empty for cell.\n");
            return false;
        }

        // First make sure there is comma in the user input, if it isn't, show a message
        // and exit
        if (!userInput.contains(",")) {
            System.out.println("\nError: Row and column must be separated by comma.\n");
            return false;
        }

        // Then split the user input by the comma
        String[] parts = userInput.split(",");

        // If the parts isn't equal to 2, display an error message
        if (parts.length != 2) {
            System.out.println("\nError: Input must have exactly 2 numbers separated by a comma.\n");
            return false;
        }

        // Remove any trailing whitespaces for the row and col
        for (int i = 0; i < parts.length; i++) {
            parts[i] = parts[i].trim();
        }

        // Try to convert the input into an integer. If it isn't, show an error
        try {
            int row = Integer.parseInt(parts[0]), col = Integer.parseInt(parts[1]);

            // Make sure the numbers are within the range of 1 to 3 (1 ≤ number ≤ 3)
            if (!((1 <= row && row <= 3) && (1 <= col && col <= 3))) {
                System.out.println("\nError: Numbers are out of bound for game, try again.\n");
                return false;
            }

            // Decrease the row and col by 1, find the row and col it would be in, and
            // insert it only if the board is zero
            row--;
            col--;

            if (board[row][col] != 0) {
                System.out.println("\nError: Cell is already filled.\n");
                return false;
            }

            // Determine whether the current Player is X or O
            int numberToAdd = 0;
            if (currentPlayer.equals("X"))
                numberToAdd = 1;
            else
                numberToAdd = -1;

            board[row][col] = numberToAdd;

            // Then switch the current player and return true
            if (currentPlayer.equals("X"))
                currentPlayer = "O";
            else
                currentPlayer = "X";
            return true;

        } catch (NumberFormatException e) {
            System.out.println("\nError: Inputs must be whole numbers.\n");
            return false;
        }
    }

    // Method for displaying and asking user
    private void displayAndAsk() {
        while (true) {
            displayBoard();
            boolean returnedInput = askUser();
            // Repeat if returnedInput is not valid. Otherwise exit the loop
            if (!returnedInput)
                continue;
            else
                break;
        }
    }

    // Method for checking for winner
    // Check the horizontal ones using a method
    private boolean checkHorizontal() {
        for (int i = 0; i < board.length; i++) {
            int sum = 0;
            for (int j = 0; j < board.length; j++) {
                sum += board[i][j];
            }

            // If a single row is filled with X, X is the winner
            if (sum == 3) {
                winnerPlayer = "X";
                return true;
            }

            // Otherwise if it's O, then O is the winner
            else if (sum == -3) {
                winnerPlayer = "O";
                return true;
            }
        }

        // If there are no rows filled by the same player, return false
        return false;
    }

    // Method for checking for vertical ones
    private boolean checkVertical() {
        // Check for the vertical ones
        for (int i = 0; i < board.length; i++) {
            int sum = 0;
            for (int j = 0; j < board.length; j++) {
                sum += board[j][i];
            }

            // If the sum is 3, mark the current Winner as X and return true
            if (sum == 3) {
                winnerPlayer = "X";
                return true;
            }

            // Otherwise if the sum is -3, mark the current winner as O and return true
            else if (sum == -3) {
                winnerPlayer = "O";
                return true;
            }
        }

        return false;
    }

    // Method for checking the diagonals
    private boolean checkDiagonals() {
        // Finally check the diagonal ones
        int firstDiagonalSum = 0;
        for (int i = 0; i < board.length; i++) {
            firstDiagonalSum += board[i][i];
        }

        // If the sum is 3, mark the current Winner as X and return true
        if (firstDiagonalSum == 3) {
            winnerPlayer = "X";
            return true;
        }

        // Otherwise if the sum is -3, mark the current winner as O and return true
        else if (firstDiagonalSum == -3) {
            winnerPlayer = "O";
            return true;
        }

        // Second diagonal sum
        int secondDiagonalSum = 0;
        for (int i = 0; i < board.length; i++) {
            secondDiagonalSum += board[i][2 - i];
        }

        // If the sum is 3, mark the current Winner as X and return true
        if (secondDiagonalSum == 3) {
            winnerPlayer = "X";
            return true;
        }

        // Otherwise if the sum is -3, mark the current winner as O and return true
        else if (secondDiagonalSum == -3) {
            winnerPlayer = "O";
            return true;
        }

        // If none of the above happened, then there is no winner currently
        return false;
    }

    // Method for checking the winner
    private boolean isWinner() {
        // If a player has won in the horizontal line, return true
        boolean rowWinner = checkHorizontal();
        if (rowWinner) return true;

        // Now check for the vertical ones
        boolean colWinner = checkVertical();
        if (colWinner) return true;

        // Finally check the diagonal ones
        boolean diagonalWinner = checkDiagonals();
        if (diagonalWinner) return true;

        // If none of the above happened, then there is no winner currently
        return false;
    }

    // Method for checking game result
    private boolean hasEmptyCells() {
        // First check for valid moves
        // Moves are valid if the board has at least 1 cell that is 0
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] == 0)
                    return true;
            }
        }

        return false;
    }

    private boolean determineGameResult() {
        // Check for a winner
        boolean checkWinner = isWinner();
        // If there isn't a winner, check if there are any valid moves left
        if (!checkWinner) {
            boolean canContinue = hasEmptyCells();
            // If there are no valid moves, inform that it's a draw and end the game
            if (!canContinue) {
                displayBoard();
                System.out.println("It's a draw!\n");
                return true;
            }
        }
        // Otherwise if there is a winner, print it and end the game
        else {
            displayBoard();
            System.out.println("The winner is " + winnerPlayer + "!\n");
            return true;
        }

        return false;
    }
}
