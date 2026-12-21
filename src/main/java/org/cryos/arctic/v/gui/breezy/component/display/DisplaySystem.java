package org.cryos.arctic.v.gui.breezy.component.display;

import javafx.collections.ObservableList;
import javafx.geometry.Rectangle2D;
import javafx.stage.Screen;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;

public class DisplaySystem {
    private static DisplaySystem displaySystem;
    private final Logger logger = LogManager.getLogger(DisplaySystem.class);

    public static DisplaySystem getInstance() {
        if (displaySystem == null) displaySystem = new DisplaySystem();
        return displaySystem;
    }

    public ArrayList<Display> getDisplays() {
        ObservableList<Screen> screens = Screen.getScreens();
        ArrayList<Display> displays = new ArrayList<>();
        for (Screen screen : screens) {
            Rectangle2D visualBounds = screen.getVisualBounds();
            Rectangle2D bounds = screen.getBounds();
//            logger.info("Bounds - x: {} :: y: {}", bounds.getWidth(), bounds.getHeight());
//            logger.info("MinVal - x: {} :: y: {}", bounds.getMinX(), bounds.getMinY());
//            logger.info("D_Size - x: {} :: y: {}", bounds.getWidth(), bounds.getHeight());
//            logger.info("");
            displays.add(new Display(bounds.getMinX(), bounds.getMinY(), bounds.getWidth(), bounds.getHeight()));
        }
        return displays;
    }
}
