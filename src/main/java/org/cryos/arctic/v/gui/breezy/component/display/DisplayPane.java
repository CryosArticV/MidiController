package org.cryos.arctic.v.gui.breezy.component.display;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Pane;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.cryos.arctic.v.gui.breezy.component.BreezeBorderPane;
import org.cryos.arctic.v.gui.breezy.component.control.BreezeButton;
import org.cryos.arctic.v.gui.breezy.loaders.BackgroundLibrary;

import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class DisplayPane extends Pane {
    private final DisplaySystem displaySystem;
    private final Logger logger = LogManager.getLogger(DisplayPane.class);

    public DisplayPane() {
        setBackground(
//                new Background(new BackgroundFill(
//                        BackgroundLibrary.BASE_BACKGROUND.getFills().getFirst().getFill(),
                BackgroundLibrary.BASE_BACKGROUND
//                                .getFills().getFirst().getRadii(),
//                        new Insets(5)
//                ))
        );
//        setBackground(
//                new Background(new BackgroundFill(
//                        BackgroundLibrary.BASE_BACKGROUND.getFills().getFirst().getFill(),
//                        BackgroundLibrary.BASE_BACKGROUND
//                                .getFills().getFirst().getRadii(),
//                        new Insets(-10)
//                ))
//        );
        displaySystem = new DisplaySystem();
    }

    public void update() {
        Map<Double, ArrayList<Display>> displayPos = displaySystem.getDisplayPositions();

        double displayWidth = getWidth();
        double displayHeight = getHeight();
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
