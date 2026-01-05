package de.eisner.model;

import java.awt.*;

/**
 * Defines the color palette used for the game board and UI elements.
 */
public enum BoardColor {
    BASE_COLOR("#87a96b"),
    WIN_COLOR("#F1C40F"),
    BG_COLOR("#4a5d23");

    final Color color;

    BoardColor(String hex) {
        this.color = Color.decode(hex);
    }

    public Color getColor() {
        return color;
    }
}
