package de.eisner.model;

/**
 * Represents the logical game board containing a grid of players.
 */
public class Board {
    private final int rows;
    private final int columns;
    private final Player[][] grid;
    private boolean gameOver = false;

    public Board(int rows, int columns) {
        this.rows = rows;
        this.columns = columns;
        this.grid = new Player[rows][columns];
    }

    /**
     * Places a chip in the lowest available row of a column.
     * @return The row index where the chip landed, or -1 if the column is full.
     */
    public int dropChip(int col, Player currentPlayer) {
        if (gameOver || col < 0 || col >= columns) return -1;

        for (int r = rows -1; r >= 0; r--) {
            if (grid[r][col] == null) {
                grid[r][col] = currentPlayer;
                return r;
            }
        }
        return -1;
    }

    public void reset() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < columns; c++) {
                grid[r][c] = null;
            }
        }
        gameOver = false;
    }

    // Getter for GUI, we need to know what to draw
    public Player getPlayerAt(int r, int c) {
        return grid[r][c];
    }

    public void setGameOver(boolean state) {
        this.gameOver = state;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public int getRows() {
        return rows;
    }

    public int getColumns() {
        return columns;
    }
}
