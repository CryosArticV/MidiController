package org.cryos.arctic.v.gui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.cryos.arctic.v.gui.breezy.BreezePane;
import org.cryos.arctic.v.gui.breezy.BreezeBorderPane;

public class MainUI extends Application {
    @Override
    public void start(Stage stage) throws Exception {

        BreezeBorderPane breezeBorderPane = new BreezeBorderPane();
        breezeBorderPane.setPrefSize(800, 40);

//        BorderPane root = JavaFXUtil.getBorderPane();
        breezePane.setPrefSize(800, 40);

        Scene scene = JavaFXUtil.getScene(breezePane);

        JavaFXUtil.stageSetup(stage);
        JavaFXUtil.movableStage(stage, breezePane);
        BreezeStage.movableStage(stage, breezeBorderPane);
        stage.setScene(scene);
        stage.setTitle("Breeze");
        stage.show();
    }
}
