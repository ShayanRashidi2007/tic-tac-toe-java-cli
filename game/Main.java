package game;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Make a scanner variable as well as an object for TicTacToe
        Scanner scanner = new Scanner(System.in);
        TicTacToe game = new TicTacToe(new int[3][3], scanner);

        // Then start the game
        game.startGame();
    }
}
