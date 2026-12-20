package org.cryos.arctic.v.gui;

import javafx.application.Application;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import org.cryos.arctic.v.gui.breezy.component.BreezeBorderPane;
import org.cryos.arctic.v.gui.breezy.component.BreezeScene;
import org.cryos.arctic.v.gui.breezy.loaders.GlobalPath;
import org.cryos.arctic.v.gui.page.PageSetup;

public class MainUI extends Application {
    @Override
    public void start(Stage stage) {

        BreezeBorderPane breezeBorderPane = new BreezeBorderPane();
        breezeBorderPane.setPrefSize(800, 40);

        PageSetup.setConfigPage(breezeBorderPane);

        BreezeScene scene = new BreezeScene(breezeBorderPane, 800, 48);

        BreezeStage.stageSetup(stage);
        BreezeStage.movableStage(stage, breezeBorderPane);
        stage.setScene(scene);
        stage.setTitle("Breeze");
        try {
            stage.getIcons().addAll(
                    new Image(getClass().getResourceAsStream(GlobalPath.ROOT_PATH + "/logo/MidiController_Logo_v1_16.png")),
                    new Image(getClass().getResourceAsStream(GlobalPath.ROOT_PATH + "/logo/MidiController_Logo_v1_32.png")),
                    new Image(getClass().getResourceAsStream(GlobalPath.ROOT_PATH + "/logo/MidiController_Logo_v1_64.png")),
                    new Image(getClass().getResourceAsStream(GlobalPath.ROOT_PATH + "/logo/MidiController_Logo_v1_128.png")),
                    new Image(getClass().getResourceAsStream(GlobalPath.ROOT_PATH + "/logo/MidiController_Logo_v1_256.png")),
                    new Image(getClass().getResourceAsStream(GlobalPath.ROOT_PATH + "/logo/MidiController_Logo_v1_512.png")),
                    new Image(getClass().getResourceAsStream(GlobalPath.ROOT_PATH + "/logo/MidiController_Logo_v1_1024.png"))
            );
        } catch (Exception e) {
            System.err.println("Unable to load logo");
        }
        stage.show();
    }
}
