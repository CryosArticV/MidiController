package org.cryos.arctic.v.gui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class BreezeUI extends Application {
    @Override
    public void start(Stage stage) throws Exception {

        BorderPane root = new BorderPane();

        root.setPrefSize(800, 40);
        root.setBackground(
                new Background(
                        new BackgroundFill(
                                Color.WHITESMOKE,
                                new CornerRadii(10),
                                Insets.EMPTY
                        )
                )
        );

        Scene scene = JavaFXUtil.getScene(root);
        stage.setScene(scene);
        stage.setTitle("Breeze");
        stage.setResizable(false);
        stage.initStyle(StageStyle.TRANSPARENT);
        stage.show();
    }
}
