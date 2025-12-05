import java.util.Random;

public class SlotMachine {

    private static final int ROWS = 3;
    private static final int COLS = 3;

    private Symbol[][] grid;
    private Random random;

    // Creates the interface of the slot machine, which is a 3x3 grid
    public SlotMachine() {
        grid = new Symbol[ROWS][COLS];
        random = new Random();
    }

    // Randomly fills the grid, costs 100 player balance each time
    public int spin(Player player) {
        if (player.getBalance() >= 100) {
            player.addBalance(-100);
            for (int i = 0; i < ROWS; i++) {
                for (int j = 0; j < COLS; j++) {
                    // Chooses a random index of the enum array and chooses the corresponding symbol
                    grid[i][j] = Symbol.values()[random.nextInt(Symbol.values().length)];
                }
            }
            int winnings = checkWin(player);
            return winnings;
        }
        return 0;
    }

    // Check total winnings from one spin and updates player statuses
    public int checkWin(Player player) {
        int matches = 0;
        matches += checkHorizontal();
        matches += checkVertical();
        matches += checkDiagnal();

        // Award winnings if the player matched any line
        if (matches > 0) {
            int winnings = matches * 75;
            player.addBalance(winnings);
            player.addMatches(matches);
            return winnings;
        }
        return 0;
    }

    private int checkHorizontal() {
        int count = 0;

        for (int i = 0; i < ROWS; i++) {
            Symbol firstSymbol = grid[i][0];
            if (grid[i][1] == firstSymbol && grid[i][2] == firstSymbol) {
                count++;
            }
        }
        return count;
    }

    /* Checks all directions for matching symbols */
    private int checkVertical() {
        int count = 0;
        for (int j = 0; j < COLS; j++) {
            Symbol firstSymbol = grid[0][j];
            if (grid[1][j] == firstSymbol && grid[2][j] == firstSymbol) {
                count++;
            }

        }
        return count;
    }

    private int checkDiagnal() {
        int count = 0;
        Symbol symbolOne = grid[0][0];
        Symbol symbolTwo = grid[2][0];

        if (grid[1][1] == symbolOne && grid[2][2] == symbolOne) {
            count++;
        }

        if (grid[1][1] == symbolTwo && grid[0][2] == symbolTwo) {
            count++;
        }
        return count;
    }

    public Symbol[][] getGrid() {
        return grid;
    }

}
