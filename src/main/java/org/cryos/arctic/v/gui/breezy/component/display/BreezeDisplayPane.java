package org.cryos.arctic.v.gui.breezy.component.display;

import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.cryos.arctic.v.gui.breezy.component.control.BreezeButton;
import org.cryos.arctic.v.gui.breezy.loaders.BackgroundLibrary;

import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class BreezeDisplayPane extends Pane {
    private final DisplaySystem displaySystem;
    private final Logger logger = LogManager.getLogger(BreezeDisplayPane.class);

    public BreezeDisplayPane() {
        setBackground(BackgroundLibrary.BASE_BACKGROUND);
        displaySystem = new DisplaySystem();
        widthProperty().addListener((obs, oldValue, newValue) -> update());
        heightProperty().addListener((obs, oldValue, newValue) -> update());
    }

    public void update() {
        getChildren().clear();

        ArrayList<BreezeDisplay> displays = displaySystem.getDisplays();
        if (displays.isEmpty()) return;

        // final scale is low because the actual monitor size is huge
        final double SCALE_FACTOR = 0.1;

        // monitors are placed next together. so get the final width of monitors as a group
        // same for height
        double totalW = 0, totalH = 0;

        // go through each display and find the bounds of the entire display matrix.
        for (BreezeDisplay display : displays) {
            // right edge of pane - display.minX() + display.width()
            // bottom edge of pane - display.minY() + display.height()
            totalW = Math.max(totalW, display.minX() + display.width());
            totalH = Math.max(totalH, display.minY() + display.height());
        }

        // calculate the offset then apply scale to make the buttons as small as it can be
        double offsetX = (getWidth() - totalW * SCALE_FACTOR) / 2;
        double offsetY = (getHeight() - totalH * SCALE_FACTOR) / 2;

        // place each button
        for (int i = 0; i < displays.size(); i++) {
            BreezeDisplay display = displays.get(i);

            Paint base = Paint.valueOf("#e8e8e8");//c9c9c9
            BreezeButton button = new BreezeButton("BreezeDisplay " + i, base);
            button.setBorder(new Border(new BorderStroke(((Color) base).deriveColor(.5, 0.5, 0.9, 1), BorderStrokeStyle.SOLID, new CornerRadii(5), new BorderWidths(2))));

            button.setPrefWidth(display.width() * SCALE_FACTOR);
            button.setPrefHeight(display.height() * SCALE_FACTOR);
            button.setLayoutX(offsetX + display.minX() * SCALE_FACTOR);
            button.setLayoutY(offsetY + display.minY() * SCALE_FACTOR);

            getChildren().add(button);
        }
    }

    static class DisplaySystem {
        private final Logger logger = LogManager.getLogger(DisplaySystem.class);

        public ArrayList<BreezeDisplay> getDisplays() {
            ArrayList<BreezeDisplay> displays = new ArrayList<>();
            GraphicsEnvironment env = GraphicsEnvironment.getLocalGraphicsEnvironment();

            for (GraphicsDevice device : env.getScreenDevices()) {
                Rectangle bounds = device.getDefaultConfiguration().getBounds();
                DisplayMode mode = device.getDisplayMode();

                displays.add(new BreezeDisplay(bounds.x, bounds.y,
                        mode.getWidth(), mode.getHeight()));
            }
            return displays;
        }

        public void printDisplays(Map<Double, ArrayList<BreezeDisplay>> displayPos) {
            for (ArrayList<BreezeDisplay> displayList : displayPos.values()) {
                for (BreezeDisplay display : displayList) {
                    System.out.print("{" + display.minX() + ", " + display.minY() + "}\t\t");
                }
                System.out.println();
            }
        }

        private Map<Double, ArrayList<BreezeDisplay>> getDisplayPositions(ArrayList<BreezeDisplay> displays) {
            Map<Double, ArrayList<BreezeDisplay>> displayPos = new HashMap<>();
            for (BreezeDisplay display : displays) {
                logger.info(display.toString());
                displayPos.putIfAbsent(display.minY(), new ArrayList<>());
                displayPos.get(display.minY()).add(display);
            }
            return displayPos;
        }

        public Map<Double, ArrayList<BreezeDisplay>> getDisplayPositions() {
            return getDisplayPositions(getDisplays());
        }

    }
}
