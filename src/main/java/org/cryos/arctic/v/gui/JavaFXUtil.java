package org.cryos.arctic.v.gui;

import javafx.scene.Scene;
import javafx.scene.layout.Pane;

public class JavaFXUtil {
    public static Scene getScene(Pane pane) {
        Scene scene = new Scene(pane);
        scene.setFill(null);
        return scene;
    }
}
