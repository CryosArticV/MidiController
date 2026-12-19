package org.cryos.arctic.v.gui;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Paint;
import javafx.stage.Stage;
import org.cryos.arctic.v.gui.breezy.component.BreezeBorderPane;
import org.cryos.arctic.v.gui.breezy.component.BreezeButton;
import org.cryos.arctic.v.gui.breezy.component.BreezeComboBox;
import org.cryos.arctic.v.gui.breezy.component.BreezeScene;
import org.cryos.arctic.v.gui.breezy.loaders.SVGLibrary;
import org.cryos.arctic.v.gui.page.InsetLibrary;

import java.util.ArrayList;

public class MainUI extends Application {
    @Override
    public void start(Stage stage) {

        BreezeBorderPane breezeBorderPane = new BreezeBorderPane();
        breezeBorderPane.setPrefSize(800, 40);

//        // #E04545 / #163319 / #3FECFC
//        BreezeButton exitButton = new BreezeButton("Exit", SVGLibrary.getSVG(SVGLibrary.EXIT_PATH), true, Paint.valueOf("#E04545"));
//        exitButton.setOnAction(e -> System.exit(0));
//        BorderPane.setMargin(exitButton, InsetLibrary.CENTER_RIGHT_8);
//        breezeBorderPane.setBreezeRight(exitButton, Pos.CENTER);

//        // 04A4F9
//        BreezeButton reloadButton = new BreezeButton("Reload", null, false, Paint.valueOf("#04A4F9"));
//        BorderPane.setMargin(reloadButton, InsetLibrary.CENTER_LEFT_8);
//        breezeBorderPane.setBreezeLeft(reloadButton, Pos.CENTER);

        // 04A4F9 /
        // Button to set config
        BreezeButton sendButton = new BreezeButton("Run", SVGLibrary.getSVG(SVGLibrary.SEND_PATH), true, Paint.valueOf("#04A4F9"));
        breezeBorderPane.setBreezeRight(sendButton, Pos.CENTER);
        BorderPane.setMargin(sendButton, InsetLibrary.CENTER_RIGHT_8);

        BreezeButton dialPadMenu = new BreezeButton("Run", SVGLibrary.getSVG(SVGLibrary.SEND_PATH), true, Paint.valueOf("#04A4F9"));
        breezeBorderPane.setBreezeRight(sendButton, Pos.CENTER);
        BorderPane.setMargin(sendButton, InsetLibrary.CENTER_RIGHT_8);

        ArrayList<String> games = new ArrayList<>();
        games.add("ISO-CORE");
        games.add("Tyr");
        games.add("Blossom: The Seed of Life");
        games.add("Aviassembly");
        BreezeComboBox<String> comboBox = new BreezeComboBox<>("Choose Game");
        comboBox.addAll(games);
        breezeBorderPane.setBreezeCenter(comboBox, Pos.CENTER);

        BreezeScene scene = new BreezeScene(breezeBorderPane, 800, 48);

        BreezeStage.stageSetup(stage);
        BreezeStage.movableStage(stage, breezeBorderPane);
        stage.setScene(scene);
        stage.setTitle("Breeze");
        stage.show();
    }
}
