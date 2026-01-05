package de.eisner.model;

import javax.swing.*;

import java.awt.*;

import static de.eisner.model.BoardColor.BASE_COLOR;

/**
 * Represents a single clickable cell on the game board.
 */
public class Cell extends JButton  {
    public Cell(String text) {
        super(" ");
        setName("Button" + text);
        setFocusPainted(false);
        setBackground(BASE_COLOR.getColor());

        setHorizontalAlignment(SwingConstants.CENTER);
        setVerticalAlignment(SwingConstants.CENTER);

        setHorizontalTextPosition(SwingConstants.CENTER);
        setVerticalTextPosition(SwingConstants.CENTER);

        int width = 60;
        int height = 60;
        // Image Icon is 48 x 48, so here we make a cell a bit bigger than that
        setPreferredSize(new Dimension(width, height));
    }
}
