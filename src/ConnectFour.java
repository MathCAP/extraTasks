import java.util.Random;
import java.util.Scanner;

public class ConnectFour {
    static int rows = 6;
    static int cols = 7;
    static char[][] board = new char[rows][cols];
    static Random rand = new Random();

    static void clearBoard() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                board[r][c] = '.';
            }
        }
    }

    static void printBoard() {
        System.out.println();
        for (int c = 0; c < cols; c++) {
            System.out.print((c + 1) + " ");
        }
        System.out.println();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                System.out.print(board[r][c] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    static int dropRow(int col) {
        for (int r = rows - 1; r >= 0; r--) {
            if (board[r][col] == '.') {
                return r;
            }
        }
        return -1;
    }

    static boolean checkWin(char p) {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (c + 3 < cols && board[r][c] == p && board[r][c + 1] == p
                        && board[r][c + 2] == p && board[r][c + 3] == p) {
                    return true;
                }
                if (r + 3 < rows && board[r][c] == p && board[r + 1][c] == p
                        && board[r + 2][c] == p && board[r + 3][c] == p) {
                    return true;
                }
                if (r + 3 < rows && c + 3 < cols && board[r][c] == p && board[r + 1][c + 1] == p
                        && board[r + 2][c + 2] == p && board[r + 3][c + 3] == p) {
                    return true;
                }
                if (r - 3 >= 0 && c + 3 < cols && board[r][c] == p && board[r - 1][c + 1] == p
                        && board[r - 2][c + 2] == p && board[r - 3][c + 3] == p) {
                    return true;
                }
            }
        }
        return false;
    }

    static boolean givesWin(int col) {
        int r = dropRow(col);
        if (r <= 0) {
            return false;
        }
        board[r][col] = 'O';
        board[r - 1][col] = 'X';
        boolean win = checkWin('X');
        board[r][col] = '.';
        board[r - 1][col] = '.';
        return win;
    }

    static int computerMove() {
        for (int c = 0; c < cols; c++) {
            int r = dropRow(c);
            if (r >= 0) {
                board[r][c] = 'O';
                boolean win = checkWin('O');
                board[r][c] = '.';
                if (win) {
                    return c;
                }
            }
        }

        for (int c = 0; c < cols; c++) {
            int r = dropRow(c);
            if (r >= 0) {
                board[r][c] = 'X';
                boolean win = checkWin('X');
                board[r][c] = '.';
                if (win) {
                    return c;
                }
            }
        }

        int[] order = {3, 2, 4, 1, 5, 0, 6};

        if (rand.nextInt(2) == 0) {
            for (int tries = 0; tries < 30; tries++) {
                int t = rand.nextInt(cols);
                if (dropRow(t) >= 0 && !givesWin(t)) {
                    return t;
                }
            }
        }

        for (int t : order) {
            if (dropRow(t) >= 0 && !givesWin(t)) {
                return t;
            }
        }
        for (int t : order) {
            if (dropRow(t) >= 0) {
                return t;
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int moves = 0;

        clearBoard();

        System.out.println("Connect Four. You are X, the computer is O.");
        System.out.println("Get four in a row: horizontal, vertical or diagonal.");

        while (true) {
            printBoard();
            System.out.print("Your move (column 1-7): ");
            int col = sc.nextInt() - 1;

            if (col < 0 || col >= cols) {
                System.out.println("No such column");
                continue;
            }

            int r = dropRow(col);
            if (r < 0) {
                System.out.println("That column is full");
                continue;
            }

            board[r][col] = 'X';
            moves++;

            if (checkWin('X')) {
                printBoard();
                System.out.println("You win!");
                break;
            }
            if (moves == rows * cols) {
                printBoard();
                System.out.println("It's a draw!");
                break;
            }

            int cc = computerMove();
            int cr = dropRow(cc);
            board[cr][cc] = 'O';
            moves++;
            System.out.println("Computer plays column " + (cc + 1));

            if (checkWin('O')) {
                printBoard();
                System.out.println("The computer wins!");
                break;
            }
            if (moves == rows * cols) {
                printBoard();
                System.out.println("It's a draw!");
                break;
            }
        }
    }
}