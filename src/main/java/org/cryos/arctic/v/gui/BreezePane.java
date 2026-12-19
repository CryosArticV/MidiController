package org.cryos.arctic.v.gui;

import javafx.scene.layout.BorderPane;

public class BreezePane extends BorderPane {
    public BreezePane() {
        BreezeButton exitButton = new BreezeButton("Exit", SVGLibrary.EXIT_SVG, false);
        this.setBackground(BackgroundLibrary.baseBackground);
        setRight(exitButton);
    }
}
