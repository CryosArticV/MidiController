package org.cryos.arctic.v.gui.breezy;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import org.cryos.arctic.v.gui.loaders.BackgroundLibrary;
import org.cryos.arctic.v.gui.loaders.SVGLibrary;

public class BreezeBorderPane extends BorderPane {
    public BreezeBorderPane() {
        // #E04545 / #163319 / #3FECFC
        BreezeButton exitButton = new BreezeButton("Exit", SVGLibrary.EXIT, true, Paint.valueOf("#E04545"));
        exitButton.setOnAction(e -> System.exit(0));
        exitButton.setTextFill(Color.WHITESMOKE);
        setBackground(BackgroundLibrary.baseBackground);
        setAlignment(exitButton, Pos.CENTER_RIGHT);
        setMargin(exitButton, new Insets(8, 12, 8, 12));
        setRight(exitButton);
    }
}
