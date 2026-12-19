package org.cryos.arctic.v.gui;

import javafx.application.Application;
import javafx.stage.Stage;
import org.cryos.arctic.v.gui.breezy.component.*;
import org.cryos.arctic.v.gui.breezy.loaders.InsetLibrary;
import org.cryos.arctic.v.gui.breezy.loaders.SVGLibrary;

import java.util.ArrayList;
import org.cryos.arctic.v.gui.breezy.component.BreezeScene;

public class MainUI extends Application {
    @Override
    public void start(Stage stage) {

        BreezeBorderPane breezeBorderPane = new BreezeBorderPane();
        breezeBorderPane.setPrefSize(800, 40);

        BreezeScene scene = new BreezeScene(breezeBorderPane, 800, 48);

        BreezeStage.stageSetup(stage);
        BreezeStage.movableStage(stage, breezeBorderPane);
        stage.setScene(scene);
        stage.setTitle("Breeze");
        stage.show();
    }
}
