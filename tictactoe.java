import java.util.Random;

public class tictactoe {

    static char[][] board = new char[3][3];
    static boolean isHumanTurn;
    static char humanSymbol;
    public static void main(String[] args) {
        initializeBoard();
        printBoard();
        tossAndAssignSymbols();
        displayTossResult();
    }

    static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
    }

    static void printBoard() {
        System.out.println("_____");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    static void tossAndAssignSymbols() {
        Random rand = new Random();
        isHumanTurn = rand.nextBoolean();
        if (isHumanTurn) {
            humanSymbol = 'X';
        } else {
            humanSymbol = 'O';
        }
    }

    static void displayTossResult() {
        if (isHumanTurn) {
            System.out.println("You won the toss! You are '" + humanSymbol + "'.");
        } else {
            System.out.println("Computer won the toss! You are '" + humanSymbol + "'.");
        }
    }

    public static char getHumanSymbol() {
        return humanSymbol;
    }
}