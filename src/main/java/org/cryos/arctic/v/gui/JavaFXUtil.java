package org.cryos.arctic.v.gui;

import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import lombok.Getter;
import lombok.Setter;
import org.cryos.arctic.v.gui.loaders.BackgroundLibrary;

public class JavaFXUtil {
    public static Scene getScene(Pane pane) {
        Scene scene = new Scene(pane);
        scene.setFill(null);
        return scene;
    }

    public static BorderPane getBorderPane() {
        BorderPane borderPane = new BorderPane();
        borderPane.setBackground(BackgroundLibrary.baseBackground);
        return borderPane;
    }

    public static void stageSetup(Stage stage) {
        stage.setResizable(false);
        stage.initStyle(StageStyle.TRANSPARENT);
    }

    public static void movableStage(Stage stage, Pane pane) {
        DeltaDrag drag = new DeltaDrag();
        pane.setOnMousePressed(event -> {
            drag.setDeltaX(event.getSceneX());
            drag.setDeltaY(event.getSceneY());
        });

        pane.setOnMouseDragged(event -> {
            stage.setX(event.getScreenX() - drag.getDeltaX());
            stage.setY(event.getScreenY() - drag.getDeltaY());
        });
    }

    private static class DeltaDrag {

        @Getter
        @Setter
        private double deltaX;

        @Getter
        @Setter
        private double deltaY;

        public DeltaDrag() {
            this.deltaX = 0;
            this.deltaY = 0;
        }
    }
}
