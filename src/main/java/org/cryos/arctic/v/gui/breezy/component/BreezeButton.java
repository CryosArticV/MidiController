package org.cryos.arctic.v.gui.breezy.component;

import javafx.geometry.Dimension2D;
import javafx.geometry.Insets;
import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.SVGPath;
import org.cryos.arctic.v.gui.breezy.loaders.ColorLoader;
import org.cryos.arctic.v.gui.breezy.loaders.FontLibrary;

public class BreezeButton extends Button {
    private static final double SCALE_FACTOR = 0.56;
    private final Background defaultBackground;
    private final Background hoverBackground;
    Color backgroundColor;

    public BreezeButton(String text, SVGPath svgPath) {
        this(text, svgPath, false, null);
    }

    public BreezeButton(String text, SVGPath svgPath, Paint color) {
        this(text, svgPath, false, color);
    }

    public BreezeButton(String text, SVGPath svgPath, boolean iconOnly) {
        this(text, svgPath, iconOnly, null);
    }

    public BreezeButton(String text, boolean iconOnly, Paint color) {
        this(text, null, iconOnly, color);
    }


    public BreezeButton(String text, SVGPath svgPath, boolean iconOnly, Paint color) {

        Dimension2D iconSize = new Dimension2D(30, 30); // icon only
        Dimension2D displaySize;
        if (text == null || text.isBlank()) {
            iconOnly = true;
            displaySize = null;
        } else if (text.length() <= 4) {
            displaySize = new Dimension2D(94, 30); // text and/or graphic
        } else if (text.length() <= 6) {
            displaySize = new Dimension2D(120, 30); // text and/or graphic
        } else {
            displaySize = new Dimension2D(25, 30); // text and/or graphic
        }

        if (!iconOnly) {
            setText(text);
            setPrefSize(displaySize.getWidth(), displaySize.getHeight());
            setMaxSize(displaySize.getWidth(), displaySize.getHeight());
            setMinSize(displaySize.getWidth(), displaySize.getHeight());
            setGraphicTextGap(9);
        } else {
            setPrefSize(iconSize.getWidth(), iconSize.getHeight());
            setMaxSize(iconSize.getWidth(), iconSize.getHeight());
            setMinSize(iconSize.getWidth(), iconSize.getHeight());
        }


        if (color == null)
            backgroundColor = Color.WHITESMOKE;
        else
            backgroundColor = (Color) color;

        defaultBackground = new Background(new BackgroundFill(
                backgroundColor,
                new CornerRadii(4),
                Insets.EMPTY
        ));

        hoverBackground = new Background(new BackgroundFill(
                backgroundColor.deriveColor(0, 1, 0.9, 1),
                new CornerRadii(4),
                Insets.EMPTY
        ));

        if (!iconOnly)
            setTextFill(ColorLoader.getColor(backgroundColor));

        if (svgPath != null) {
            if (svgPath.getStroke() == null)
                svgPath.setFill(ColorLoader.getColor(backgroundColor));
            else if (svgPath.getFill() == null)
                svgPath.setStroke(ColorLoader.getColor(backgroundColor));

            /*
             `getPrefHeight()` height of button
             `SCALE_FACTOR` how much should the button height be scaled
                - The scale that the svg will be scaled to
             `svgPath.getLayoutBounds().getHeight()` height of svg
             `finalScale` final height of svg after scaling
             */
            final double finalScale = (getPrefHeight() * SCALE_FACTOR) / svgPath.getLayoutBounds().getHeight();

            svgPath.setScaleX(svgPath.getScaleX() * finalScale);
            svgPath.setScaleY(svgPath.getScaleY() * finalScale);
            setGraphic(new Group(svgPath));
        }

        setFont(FontLibrary.getParagraphFont1());
        setBackground(new Background(new BackgroundFill(
                color,
                BackgroundLibrary.BASE_BACKGROUND.getFills().getFirst().getRadii(),
                BackgroundLibrary.BASE_BACKGROUND.getFills().getFirst().getInsets()
        )));

        Color finalColor = ((Color) color).deriveColor(0, 1, 0.9, 1);
        hoverProperty().addListener((obs, was, is) -> {
            setBackground(new Background(new BackgroundFill(
                    is ? finalColor.deriveColor(0, 1, 0.9, 1) : finalColor,
                    new CornerRadii(4),
                    Insets.EMPTY)));
        });
    }
}
