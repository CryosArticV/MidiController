package org.cryos.arctic.v.gui;

import javafx.application.Application;
import javafx.geometry.Rectangle2D;
import javafx.scene.control.Alert;
import javafx.scene.image.Image;
import javafx.stage.Screen;
import javafx.stage.Stage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.cryos.arctic.v.gui.breezy.component.BreezeBorderPane;
import org.cryos.arctic.v.gui.breezy.component.BreezeScene;
import org.cryos.arctic.v.gui.breezy.component.display.BreezeDisplayPane;
import org.cryos.arctic.v.gui.breezy.loaders.BackgroundLibrary;
import org.cryos.arctic.v.gui.breezy.loaders.GlobalPath;
import org.cryos.arctic.v.gui.breezy.loaders.InsetLibrary;
import org.cryos.arctic.v.gui.page.PageSetup;
import org.cryos.arctic.v.intel.IntelAPI;

import java.io.IOException;
import java.io.InputStream;

public class MainUI extends Application {

    private final Logger logger = LogManager.getLogger(MainUI.class);

    @Override
    public void start(Stage stage) {
        try {
            IntelAPI.getInstance().generateSystemFolders();
        } catch (IOException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText(e.getMessage());
            alert.showAndWait();
            System.exit(-1);
        }

        logger.info("Midi Controller UI Startup");

        BreezeBorderPane breezeBorderPane = new BreezeBorderPane();
        breezeBorderPane.setPrefSize(800, 40);

        PageSetup.setConfigPage(breezeBorderPane);
        logger.info("Config Panel Ready");

        BreezeScene scene = new BreezeScene(breezeBorderPane, 800, 48);

        BreezeStage.stageSetup(stage);
        BreezeStage.movableStage(stage, breezeBorderPane);
        stage.setScene(scene);
        stage.setTitle("Breeze");
        try {
            for (int res : new int[]{16, 32, 48, 64, 128, 256, 512, 1024}) {
                InputStream resourceAsStream = getClass().getResourceAsStream(GlobalPath.ROOT_PATH + "/logo/MidiController_Logo_v1_" + res + ".png");
                if (resourceAsStream == null) {
                    throw new Exception("Logo Resource Stream is Null > " + res + "px");
                }
                stage.getIcons().add(new Image(resourceAsStream));
            }
        } catch (Exception e) {
            System.err.println("Unable to load logo");
            System.err.println(e.getMessage());
        }

        logger.info("Midi Controller Ready to Use!");
        stage.show();

        Rectangle2D screen = Screen.getPrimary().getVisualBounds();
        stage.setX(screen.getMinX() + (screen.getWidth() - stage.getWidth()) / 2);
        stage.setY(screen.getMaxY() - stage.getHeight() - 16);

        BreezeDisplayPane breezeDisplayPane = new BreezeDisplayPane();
        breezeDisplayPane.setPrefSize(600, 400);
        breezeDisplayPane.update();

        BreezeBorderPane mainPane = new BreezeBorderPane();
        mainPane.setBackground(BackgroundLibrary.BASE_BACKGROUND_DARKER);
        mainPane.setPadding(InsetLibrary.CENTER_10);
        mainPane.setCenter(breezeDisplayPane);

        BreezeWindow window = new BreezeWindow(mainPane, "BreezeWindow", 600, 600);
        window.show();
    }

    enum Position {
        TOP, LEFT, BOTTOM, RIGHT
    }
}
