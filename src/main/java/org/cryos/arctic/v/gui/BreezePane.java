package org.cryos.arctic.v.gui;

import javafx.scene.layout.BorderPane;

public class BreezePane extends BorderPane {
    public BreezePane() {
        BreezeButton exitButton = new BreezeButton("Exit", SVGLibrary.EXIT_SVG, false);
        exitButton.setOnAction(e -> System.exit(0));
        setBackground(BackgroundLibrary.baseBackground);
        setRight(exitButton);
    }
}
