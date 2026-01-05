package de.eisner.model;

import javax.swing.*;
import java.net.URL;

public class Player {
    private final ImageIcon figure;
    private final String name;

    public Player(String name, String iconPath) {
        this.name = name;
        this.figure = loadIcon(iconPath);
    }

    private ImageIcon loadIcon(String path) {
        URL imgUrl = getClass().getResource(path);
        return (imgUrl != null) ? new ImageIcon(imgUrl) : null;
    }

    public ImageIcon getFigure() {
        return figure;
    }
    public String getName() {
        return name;
    }
}
