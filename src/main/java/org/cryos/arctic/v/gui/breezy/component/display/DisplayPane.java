package org.cryos.arctic.v.gui.breezy.component.display;

import javafx.scene.layout.Pane;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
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

        public ArrayList<Display> getDisplays() {
            ArrayList<Display> displays = new ArrayList<>();
            GraphicsEnvironment env = GraphicsEnvironment.getLocalGraphicsEnvironment();

            for (GraphicsDevice device : env.getScreenDevices()) {
                Rectangle bounds = device.getDefaultConfiguration().getBounds();
                DisplayMode mode = device.getDisplayMode();

                displays.add(new Display(bounds.x, bounds.y,
                        mode.getWidth(), mode.getHeight()));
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
