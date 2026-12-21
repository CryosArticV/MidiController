package org.cryos.arctic.v.gui.breezy.component.display;

import javafx.collections.ObservableList;
import javafx.geometry.Rectangle2D;
import javafx.stage.Screen;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.cryos.arctic.v.gui.breezy.component.pane.BreezeTilePane;
import org.cryos.arctic.v.gui.breezy.loaders.BackgroundLibrary;

import java.util.ArrayList;

public class DisplayPane extends BreezeTilePane {
    private final DisplaySystem displaySystem;
    private final Logger logger = LogManager.getLogger(DisplayPane.class);

    public DisplayPane() {
        setBackground(BackgroundLibrary.BASE_BACKGROUND);
        displaySystem = new DisplaySystem();
        ArrayList<Display> display = displaySystem.getDisplays();
        for (Display d : display) {
            logger.info(d.toString());
        }
        setVgap(10);
        setHgap(10);
        setPrefColumns(5);
        setPrefRows(5);
    }

    static class DisplaySystem {
        private final Logger logger = LogManager.getLogger(DisplaySystem.class);

        public ArrayList<Display> getDisplays() {
            ObservableList<Screen> screens = Screen.getScreens();
            ArrayList<Display> displays = new ArrayList<>();
            for (Screen screen : screens) {
                Rectangle2D visualBounds = screen.getVisualBounds();
                Rectangle2D bounds = screen.getBounds();
                displays.add(new Display(bounds.getMinX(), bounds.getMinY(), bounds.getWidth(), bounds.getHeight()));
            }
            return displays;
        }
    }
}
