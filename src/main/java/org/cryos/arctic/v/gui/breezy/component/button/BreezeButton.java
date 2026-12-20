package org.cryos.arctic.v.gui.breezy.component.button;

import javafx.geometry.Dimension2D;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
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

    // backgrounds
    private final Background defaultBackground;
    private final Background hoverBackground;

    // button dimensions
    private final Dimension2D iconSize = new Dimension2D(30, 30); // icon only
    private final Dimension2D displaySize = new Dimension2D(120, 30);

    // base background color
    Color backgroundColor;

    public BreezeButton(String text, SVGPath svgPath) {
        this(text, svgPath, null);
    }

    public BreezeButton(String text) {
        this(text, null, null);
    }

    public BreezeButton(String text, Paint color) {
        this(text, null, color);
    }

    public BreezeButton(String text, SVGPath svgPath, Paint color) {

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

        setFont(FontLibrary.getPARAGRAPH_FONT_16());
        setBackground(defaultBackground);

        hoverProperty().addListener((obs, was, is) -> {
            setBackground(is ? hoverBackground : defaultBackground);
        });
    }

    public void setIconified(boolean iconified) {
        if (iconified) {
            setPrefSize(iconSize.getWidth(), iconSize.getHeight());
            return;
        }
        setPrefSize(displaySize.getWidth(), displaySize.getHeight());
    }
}
