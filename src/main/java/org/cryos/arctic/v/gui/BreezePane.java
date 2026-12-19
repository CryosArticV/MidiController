package org.cryos.arctic.v.gui;

import javafx.scene.layout.BorderPane;

public class BreezePane extends BorderPane {
    public BreezePane() {
        BreezeButton exitButton = new BreezeButton("Exit", SVGLibrary.EXIT_SVG, false, Paint.valueOf("#E04545"));
        exitButton.setOnAction(e -> System.exit(0));
        exitButton.setTextFill(Color.WHITESMOKE);
        setBackground(BackgroundLibrary.baseBackground);
        setAlignment(exitButton, Pos.CENTER_RIGHT);
        setMargin(exitButton, new Insets(8, 12, 8, 12));
        setRight(exitButton);
    }
}
