import java.util.Random;
import java.util.Scanner;

public class Game2048 {
    static int[][] grid = new int[4][4];
    static int score = 0;
    static Random rand = new Random();

    static void addTile() {
        int empty = 0;
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                if (grid[r][c] == 0) {
                    empty++;
                }
            }
        }
        if (empty == 0) {
            return;
        }

        int target = rand.nextInt(empty);
        int value = 2;
        if (rand.nextInt(10) == 0) {
            value = 4;
        }

        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                if (grid[r][c] == 0) {
                    if (target == 0) {
                        grid[r][c] = value;
                    }
                    target--;
                }
            }
        }
    }

    static int[] slide(int[] line) {
        int[] result = new int[4];
        int pos = 0;
        int last = 0;
        for (int i = 0; i < 4; i++) {
            if (line[i] == 0) {
                continue;
            }
            if (last == line[i]) {
                result[pos - 1] = last * 2;
                score = score + last * 2;
                last = 0;
            } else {
                result[pos] = line[i];
                last = line[i];
                pos++;
            }
        }
        return result;
    }

    static boolean move(char dir) {
        boolean changed = false;
        for (int i = 0; i < 4; i++) {
            int[] line = new int[4];
            for (int j = 0; j < 4; j++) {
                if (dir == 'a') {
                    line[j] = grid[i][j];
                } else if (dir == 'd') {
                    line[j] = grid[i][3 - j];
                } else if (dir == 'w') {
                    line[j] = grid[j][i];
                } else {
                    line[j] = grid[3 - j][i];
                }
            }

            int[] result = slide(line);

            for (int j = 0; j < 4; j++) {
                int oldValue;
                if (dir == 'a') {
                    oldValue = grid[i][j];
                    grid[i][j] = result[j];
                } else if (dir == 'd') {
                    oldValue = grid[i][3 - j];
                    grid[i][3 - j] = result[j];
                } else if (dir == 'w') {
                    oldValue = grid[j][i];
                    grid[j][i] = result[j];
                } else {
                    oldValue = grid[3 - j][i];
                    grid[3 - j][i] = result[j];
                }
                if (oldValue != result[j]) {
                    changed = true;
                }
            }
        }
        return changed;
    }

    static boolean canMove() {
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                if (grid[r][c] == 0) {
                    return true;
                }
                if (c < 3 && grid[r][c] == grid[r][c + 1]) {
                    return true;
                }
                if (r < 3 && grid[r][c] == grid[r + 1][c]) {
                    return true;
                }
            }
        }
        return false;
    }

    static boolean has2048() {
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                if (grid[r][c] >= 2048) {
                    return true;
                }
            }
        }
        return false;
    }

    static void printGrid() {
        System.out.println();
        System.out.println("Score: " + score);
        System.out.println();
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                String text = ".";
                if (grid[r][c] != 0) {
                    text = "" + grid[r][c];
                }
                System.out.printf("%6s", text);
            }
            System.out.println();
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        addTile();
        addTile();

        System.out.println("2048. Controls: w - up, s - down, a - left, d - right, q - quit");

        while (true) {
            printGrid();

            if (has2048()) {
                System.out.println("You reached 2048! You win!");
                break;
            }
            if (!canMove()) {
                System.out.println("No moves left. Game over. Score: " + score);
                break;
            }

            System.out.print("Move: ");
            String input = sc.next().toLowerCase();
            char dir = input.charAt(0);

            if (dir == 'q') {
                System.out.println("Quit. Score: " + score);
                break;
            }
            if (dir != 'w' && dir != 'a' && dir != 's' && dir != 'd') {
                System.out.println("Use w, a, s, d or q");
                continue;
            }

            boolean changed = move(dir);
            if (changed) {
                addTile();
            } else {
                System.out.println("Tiles cannot move that way");
            }
        }
    }
}