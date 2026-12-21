package org.cryos.arctic.v.gui.breezy.component.display;

import javafx.collections.ObservableList;
import javafx.geometry.Rectangle2D;
import javafx.stage.Screen;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.cryos.arctic.v.gui.breezy.component.pane.BreezeTilePane;
import org.cryos.arctic.v.gui.breezy.loaders.BackgroundLibrary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class DisplayPane extends BreezeTilePane {
    private final DisplaySystem displaySystem;
    private final Logger logger = LogManager.getLogger(DisplayPane.class);

    public DisplayPane() {
        setBackground(BackgroundLibrary.BASE_BACKGROUND);
        displaySystem = new DisplaySystem();
        setVgap(10);
        setHgap(10);
        setPrefColumns(5);
        setPrefRows(5);
    }

    public void update() {
//        Map<Double, ArrayList<Display>> displayPos = displaySystem.getDisplayPositions();
//
//        int maxRows = displayPos.size();
//        int maxCols = 0;
//
//        for (int i = 0; i < displayPos.size(); i++) {
//            int size = displayPos.entrySet().iterator().next().getValue().size();
//            if (size > maxCols) {
//                maxCols = size;
//            }
//        }
//
//        for (Map.Entry<Double, ArrayList<Display>> entry : displayPos.entrySet()) {
//            for (Display display : entry.getValue()) {
//
//            }
//        }
    }

    static class DisplaySystem {
        private final Logger logger = LogManager.getLogger(DisplaySystem.class);

        private ArrayList<Display> getDisplays() {
            ObservableList<Screen> screens = Screen.getScreens();
            ArrayList<Display> displays = new ArrayList<>();
            for (Screen screen : screens) {
                Rectangle2D bounds = screen.getBounds();
                displays.add(new Display(bounds.getMinX(), bounds.getMinY(), bounds.getWidth(), bounds.getHeight()));
            }
            return displays;
        }

        public void printDisplays(Map<Double, ArrayList<Display>> displayPos) {
            for (ArrayList<Display> displayList : displayPos.values()) {
                for (Display display : displayList) {
                    System.out.print("{" + display.minX() + ", " + display.minY() + "}\t\t");
                }
                System.out.println();
            }
        }

        private Map<Double, ArrayList<Display>> getDisplayPositions(ArrayList<Display> displays) {
            Map<Double, ArrayList<Display>> displayPos = new HashMap<>();
            for (Display display : displays) {
                logger.info(display.toString());
                displayPos.putIfAbsent(display.minY(), new ArrayList<>());
                displayPos.get(display.minY()).add(display);
            }
            return displayPos;
        }

        public Map<Double, ArrayList<Display>> getDisplayPositions() {
            return getDisplayPositions(getDisplays());
        }

    }
}
