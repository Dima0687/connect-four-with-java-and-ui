package de.eisner.view;

import de.eisner.model.Cell;

import javax.swing.*;
import java.awt.*;

import static de.eisner.model.BoardColor.BG_COLOR;

/**
 * The main GUI window for the Connect Four game.
 */
public class GameView extends JFrame {
    private final Cell[][] cells;
    private final JButton resetButton;

    public GameView(int rows, int columns) {
        cells = new Cell[rows][columns];
        resetButton = new JButton("RESET");
        setTitle("Connect Four");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Field
        int hgap = 3;
        int vgap = 3;
        JPanel gridPanel = new JPanel(new GridLayout(rows, columns, hgap, vgap));
        gridPanel.setBackground(BG_COLOR.getColor());

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < columns; c++) {
                cells[r][c] = new Cell(String.format("%c%d", (char) ('A' + c), rows - r));
                gridPanel.add(cells[r][c]);
            }
        }

        add(gridPanel, BorderLayout.CENTER);
        add(resetButton, BorderLayout.SOUTH);
        pack();
        setResizable(false);
        setLocationRelativeTo(null);
    }

    public Cell[][] getCells() {
        return cells;
    }

    public JButton getResetButton() {
        return resetButton;
    }

    public void showWinDialog(String message) {
        JOptionPane.showMessageDialog(this, message);
    }
}
