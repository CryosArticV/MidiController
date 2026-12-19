package org.cryos.arctic.v.gui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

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

        Scene scene = new Scene(root);
        scene.setFill(null);
        stage.setScene(scene);
        stage.setTitle("Breeze");
        stage.setResizable(false);
        stage.initStyle(StageStyle.TRANSPARENT);
        stage.show();
    }
}
