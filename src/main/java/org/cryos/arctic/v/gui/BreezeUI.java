package org.cryos.arctic.v.gui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class BreezeUI extends Application {
    @Override
    public void start(Stage stage) throws Exception {

        BorderPane root = JavaFXUtil.getBorderPane();
        root.setPrefSize(800, 40);

        Scene scene = JavaFXUtil.getScene(root);

        JavaFXUtil.stageSetup(stage);
        JavaFXUtil.movableStage(stage, root);
        stage.setScene(scene);
        stage.setTitle("Breeze");
        stage.show();
    }
}
