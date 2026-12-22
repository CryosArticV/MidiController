package org.cryos.arctic.v.gui;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.control.Alert;
import javafx.scene.image.Image;
import javafx.stage.Screen;
import javafx.stage.Stage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.cryos.arctic.v.gui.breezy.component.BreezeBorderPane;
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

        BreezeBorderPane touchBar = new BreezeBorderPane();
        touchBar.setPrefSize(800, 40);

        BreezeBorderPane touchBarContainer = new BreezeBorderPane();
        touchBarContainer.setBreezeCenter(touchBar, Pos.CENTER);

        PageSetup.setConfigPage(touchBar);
        logger.info("Config Panel Ready");

        BreezeWindow mainWindow = new BreezeWindow(touchBarContainer, "MidiController TouchBar", 800, 48);

        try {
            for (int res : new int[]{16, 32, 48, 64, 128, 256, 512, 1024}) {
                InputStream resourceAsStream = getClass().getResourceAsStream(GlobalPath.ROOT_PATH + "/logo/MidiController_Logo_v1_" + res + ".png");
                if (resourceAsStream == null) {
                    throw new Exception("Logo Resource Stream is Null > " + res + "px");
                }
                mainWindow.getIcons().add(new Image(resourceAsStream));
            }
        } catch (Exception e) {
            System.err.println("Unable to load logo");
            System.err.println(e.getMessage());
        }

        logger.info("Midi Controller Ready to Use!");
        mainWindow.show();

        // positioning touch bar to the bottom of the main screen
        Rectangle2D screen = Screen.getPrimary().getVisualBounds();
        mainWindow.setX(screen.getMinX() + (screen.getWidth() - mainWindow.getWidth()) / 2);
        mainWindow.setY(screen.getMaxY() - mainWindow.getHeight() - 16);

        // data bar
        BreezeDisplayPane dataBox = new BreezeDisplayPane();
        dataBox.setPrefSize(600, 400);
        dataBox.update();

        // container that will display anything that is not using touch bar
        BreezeBorderPane dataBoxContainer = new BreezeBorderPane();
        dataBoxContainer.setBackground(BackgroundLibrary.BASE_BACKGROUND_DARKER);
        dataBoxContainer.setPadding(InsetLibrary.CENTER_10);
        dataBoxContainer.setBreezeCenter(dataBox, Pos.CENTER);

        BreezeWindow dataWindow = new BreezeWindow(dataBoxContainer, "MidiController DataBox", 600, 600);
        dataWindow.show();
    }

    enum Position {
        TOP, LEFT, BOTTOM, RIGHT
    }
}
