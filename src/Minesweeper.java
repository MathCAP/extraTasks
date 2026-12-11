import java.util.Random;
import java.util.Scanner;

public class Minesweeper {
    static int size = 9;
    static int mines = 10;
    static boolean[][] mine = new boolean[size][size];
    static boolean[][] open = new boolean[size][size];
    static boolean[][] flag = new boolean[size][size];
    static int[][] near = new int[size][size];

    static void openCell(int r, int c) {
        if (r < 0 || r >= size || c < 0 || c >= size) {
            return;
        }
        if (open[r][c] || flag[r][c]) {
            return;
        }
        open[r][c] = true;
        if (near[r][c] == 0) {
            for (int dr = -1; dr <= 1; dr++) {
                for (int dc = -1; dc <= 1; dc++) {
                    openCell(r + dr, c + dc);
                }
            }
        }
    }

    static void printBoard(boolean showAll) {
        System.out.println();
        System.out.print("  ");
        for (int c = 0; c < size; c++) {
            System.out.print((c + 1) + " ");
        }
        System.out.println();
        for (int r = 0; r < size; r++) {
            System.out.print((r + 1) + " ");
            for (int c = 0; c < size; c++) {
                char ch;
                if (showAll && mine[r][c]) {
                    ch = '*';
                } else if (flag[r][c]) {
                    ch = 'F';
                } else if (!open[r][c]) {
                    ch = '#';
                } else if (near[r][c] == 0) {
                    ch = '.';
                } else {
                    ch = (char) ('0' + near[r][c]);
                }
                System.out.print(ch + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int placed = 0;
        while (placed < mines) {
            int r = rand.nextInt(size);
            int c = rand.nextInt(size);
            if (!mine[r][c]) {
                mine[r][c] = true;
                placed++;
            }
        }

        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                int count = 0;
                for (int dr = -1; dr <= 1; dr++) {
                    for (int dc = -1; dc <= 1; dc++) {
                        int nr = r + dr;
                        int nc = c + dc;
                        if (nr >= 0 && nr < size && nc >= 0 && nc < size && mine[nr][nc]) {
                            count++;
                        }
                    }
                }
                near[r][c] = count;
            }
        }

        System.out.println("Minesweeper 9x9, mines: " + mines);
        System.out.println("o row column - open a cell");
        System.out.println("f row column - place or remove a flag");

        while (true) {
            printBoard(false);
            System.out.print("Command: ");
            String cmd = sc.next();
            int r = sc.nextInt() - 1;
            int c = sc.nextInt() - 1;

            if (r < 0 || r >= size || c < 0 || c >= size) {
                System.out.println("No such cell");
                continue;
            }

            if (cmd.equals("f")) {
                if (open[r][c]) {
                    System.out.println("Cell is already open");
                } else {
                    flag[r][c] = !flag[r][c];
                }
            } else if (cmd.equals("o")) {
                if (flag[r][c]) {
                    System.out.println("Remove the flag first");
                } else if (mine[r][c]) {
                    printBoard(true);
                    System.out.println("Boom! You hit a mine.");
                    break;
                } else {
                    openCell(r, c);
                }
            } else {
                System.out.println("Unknown command, use o or f");
            }

            int opened = 0;
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (open[i][j]) {
                        opened++;
                    }
                }
            }

            if (opened == size * size - mines) {
                printBoard(true);
                System.out.println("You win! All safe cells are open.");
                break;
            }
        }
    }
}