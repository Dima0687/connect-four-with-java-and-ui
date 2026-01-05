package de.eisner.controller;

import de.eisner.model.Board;
import de.eisner.model.Cell;
import de.eisner.model.Player;
import de.eisner.service.ConnectFourService;
import de.eisner.view.GameView;

import javax.swing.*;

import java.awt.*;
import java.util.List;

import static de.eisner.model.BoardColor.BASE_COLOR;
import static de.eisner.model.BoardColor.WIN_COLOR;

/**
 * Coordinates the communication between the Model (Board), View (GameView), and Service.
 * Manages user inputs and updates the UI state.
 */
public class GameController {
    private final Board board;
    private final GameView view;
    private final Player redPlayer = new Player("Red", "/images/chip_red.png");
    private final Player yellowPlayer = new Player("Yellow", "/images/chip_yellow.png");
    private Player currentPlayer;
    private final ConnectFourService service;

    /**
     * Initializes the controller with necessary components.
     */
    public GameController(Board board, GameView view, ConnectFourService service) {
        this.board = board;
        this.view = view;
        this.service = service;
        currentPlayer = redPlayer;
        initController();
    }

    private void initController() {
        Cell[][] cells = view.getCells();
        for (int r = 0; r < board.getRows(); r++) {
            for (int c = 0; c < board.getColumns(); c++) {
                final int col = c; // for lambda
                cells[r][c].addActionListener(e -> handleTurn(col));
            }
        }

        view.getResetButton().addActionListener(e -> {
            int result = JOptionPane.showConfirmDialog(
                    view, "Reset game?", "Reset", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE
            );
            if (result == JOptionPane.YES_OPTION) resetGame();
        });
    }

    private void handleTurn(int col) {
        if (board.isGameOver()) return;

        int row = board.dropChip(col, currentPlayer);
        if (row != -1) {
            // 1. update view (set icon)
            view.getCells()[row][col].setIcon(currentPlayer.getFigure());

            // 2. check win
            List<Point> winningPoints = service.getWinningCoords(board, row, col, currentPlayer);
            if (winningPoints != null) {
                board.setGameOver(true);
                for (Point p : winningPoints) {
                    view.getCells()[p.x][p.y].setBackground(WIN_COLOR.getColor());
                }
                view.showWinDialog(currentPlayer.getName() + " wins!");
            } else {
                currentPlayer = (currentPlayer == redPlayer) ? yellowPlayer : redPlayer;
            }
        }
    }

    private void resetGame() {
        board.reset();
        currentPlayer = redPlayer;
        // clear all buttons
        for (Cell[] row : view.getCells()) {
            for (Cell cell : row) {
                cell.setIcon(null);
                cell.setBackground(BASE_COLOR.getColor());
            }
        }
    }
}
