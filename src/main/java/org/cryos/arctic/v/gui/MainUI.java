package org.cryos.arctic.v.gui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.stage.Stage;
import org.cryos.arctic.v.gui.breezy.component.BreezeBorderPane;
import org.cryos.arctic.v.gui.breezy.component.BreezeButton;
import org.cryos.arctic.v.gui.breezy.component.BreezeScene;
import org.cryos.arctic.v.gui.breezy.loaders.SVGLibrary;

public class MainUI extends Application {
    @Override
    public void start(Stage stage) throws Exception {

        BreezeBorderPane breezeBorderPane = new BreezeBorderPane();
        breezeBorderPane.setPrefSize(800, 40);

        // #E04545 / #163319 / #3FECFC
        BreezeButton exitButton = new BreezeButton("Exit", SVGLibrary.EXIT, true, Paint.valueOf("#E04545"));
        exitButton.setOnAction(e -> System.exit(0));
        exitButton.setTextFill(Color.WHITESMOKE);
        BorderPane.setMargin(exitButton, new Insets(0, 8, 0, 0));
        breezeBorderPane.setBreezeRight(exitButton, Pos.CENTER);

        BreezeScene scene = new BreezeScene(breezeBorderPane, 800, 48);

        BreezeStage.stageSetup(stage);
        BreezeStage.movableStage(stage, breezeBorderPane);
        stage.setScene(scene);
        stage.setTitle("Breeze");
        stage.show();
    }
}
