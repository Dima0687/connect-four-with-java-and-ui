package de.eisner.service;

import de.eisner.model.Board;
import de.eisner.model.Player;

import java.awt.*;
import java.util.List;
import java.util.ArrayList;

/**
 * Service class containing the game logic for Connect Four.
 * It handles win condition checks and direction calculations.
 */
public class ConnectFourService {

    /**
     * Checks if the last move resulted in a win.
     * @param board The current game board.
     * @param r The row of the last placed chip.
     * @param c The column of the last placed chip.
     * @param player The player who made the move.
     * @return A list of Points representing the winning coordinates, or null if no win.
     */
    public List<Point> getWinningCoords(Board board, int r, int c, Player player) {
        int[][] directions = {{0, 1}, {1, 0}, {1, 1}, {1, -1}};

        for (int[] dir : directions) {
            List<Point> winningLine = new ArrayList<>();
            winningLine.add(new Point(r, c));

            countInDirection(board, r, c, dir[0], dir[1], player, winningLine);
            countInDirection(board, r, c, -dir[0], -dir[1], player, winningLine);

            if (winningLine.size() >= 4) return winningLine;
        }
        return null;
    }

    private void countInDirection(Board board, int r, int c, int dr, int dc, Player p, List<Point> list) {
        int row = r + dr;
        int col = c + dc;
        while (row >= 0 && row < board.getRows() && col >= 0 && col < board.getColumns()) {
            Player cellPlayer = board.getPlayerAt(row, col);

            if (cellPlayer != null && cellPlayer == p) {
                list.add(new Point(row, col));
                row += dr;
                col += dc;
            } else break;
        }
    }
}
