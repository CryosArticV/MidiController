package org.cryos.arctic.v.gui;

import javafx.scene.Group;
import javafx.scene.Scene;

public class JavaFXUtil {
    public static Scene getScene() {
        Scene scene = new Scene(new Group());
        scene.setFill(null);
        return scene;
    }
}
