package org.cryos.arctic.v.gui.breezy;

import javafx.geometry.Dimension2D;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.SVGPath;
import org.cryos.arctic.v.gui.loaders.BackgroundLibrary;
import org.cryos.arctic.v.gui.loaders.FontLibrary;

public class BreezeButton extends Button {
    private static final double SCALE_FACTOR = 0.6;

    public BreezeButton(String text, SVGPath svgPath, boolean iconOnly, Paint color) {

        Dimension2D iconSize = new Dimension2D(30, 30); // icon only
        Dimension2D displaySize = new Dimension2D(80, 30); // text and/or graphic

        if (!iconOnly) {
            setText(text);
            setPrefSize(displaySize.getWidth(), displaySize.getHeight());
            setMaxSize(displaySize.getWidth(), displaySize.getHeight());
            setMinSize(displaySize.getWidth(), displaySize.getHeight());
        } else {
            setPrefSize(iconSize.getWidth(), iconSize.getHeight());
            setMaxSize(iconSize.getWidth(), iconSize.getHeight());
            setMinSize(iconSize.getWidth(), iconSize.getHeight());
        }

        if (svgPath != null) {

            double finalHeight = getPrefHeight() * SCALE_FACTOR;
            double svgHeight = svgPath.getLayoutBounds().getHeight();
            double currentScale = svgHeight / getPrefHeight();
            double finalScale = finalHeight / svgHeight;

            System.out.printf("SVG Height: %.2f\n", svgHeight);
            System.out.printf("Final Height: %.2f\n", finalHeight);
            System.out.printf("SVG Scale: %.2f\n", currentScale);
            System.out.printf("Final Scale: %.2f\n", finalScale);
            System.out.println();

            System.out.printf("Before Scale X: %.2fpx\n", svgPath.getScaleX());
            System.out.printf("Before Scale Y: %.2fpx\n", svgPath.getScaleY());
            System.out.println();

            svgPath.setScaleX(svgPath.getScaleX() * finalScale);
            svgPath.setScaleY(svgPath.getScaleY() * finalScale);

            System.out.printf("Before Scale X: %.2fpx\n", svgPath.getScaleX());
            System.out.printf("Before Scale Y: %.2fpx\n", svgPath.getScaleY());
            System.out.println();

            setGraphic(svgPath);
        }

        if (color == null)
            color = Color.WHITESMOKE;

        setFont(FontLibrary.getParagraphFont1());
        setBackground(new Background(new BackgroundFill(
                color,
                BackgroundLibrary.baseBackground.getFills().getFirst().getRadii(),
                BackgroundLibrary.baseBackground.getFills().getFirst().getInsets()
        )));

        Color finalColor = ((Color) color).deriveColor(0, 1, 0.9, 1);
        hoverProperty().addListener((obs, was, is) -> {
            setBackground(new Background(new BackgroundFill(
                    is ? finalColor.deriveColor(0, 1, 0.9, 1) : finalColor,
                    new CornerRadii(6),
                    Insets.EMPTY)));
        });
    }
}
