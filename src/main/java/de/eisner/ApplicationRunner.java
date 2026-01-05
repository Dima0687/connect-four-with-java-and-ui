package de.eisner;

import de.eisner.controller.GameController;
import de.eisner.model.Board;
import de.eisner.service.ConnectFourService;
import de.eisner.view.GameView;

import javax.swing.*;

public class ApplicationRunner {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            int rows = 6;
            int columns = 7;
            Board board = new Board(rows, columns);
            GameView view = new GameView(rows, columns);
            ConnectFourService service = new ConnectFourService();

            new GameController(board, view, service);

            view.setVisible(true);
        });
    }
}