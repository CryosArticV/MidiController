package org.cryos.arctic.v.gui.breezy.component.control;

import javafx.geometry.Dimension2D;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.OverrunStyle;
import javafx.scene.control.Tooltip;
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
//    private final ContextMenu contextMenu;
//    private final CheckMenuItem iconified;

    // backgrounds
    private final Background defaultBackground;
    private final Background hoverBackground;

    // button dimensions
    private final Dimension2D iconSize = new Dimension2D(40, 30); // icon only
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

    public BreezeButton(String text, SVGPath svgPath, Paint color, boolean iconify) {
        this(text, svgPath, color);
        if (iconify) {
            iconify();
        }
    }

    public BreezeButton(String text, SVGPath svgPath, boolean iconify) {
        this(text, svgPath);
        if (iconify) {
            iconify();
        }
    }

    public BreezeButton(String text, SVGPath svgPath, Paint color) {

        setTextOverrun(OverrunStyle.ELLIPSIS);
        setWrapText(true);

        // checking color
        if (color == null) {
            backgroundColor = Color.WHITESMOKE;
        } else {
            backgroundColor = (Color) color;
        }

        // set background color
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

        // set text color
        setTextFill(ColorLoader.getColor(backgroundColor));

        if (text != null && !text.isBlank()) {
            setText(text);
            setTooltip(new Tooltip(text));
            setPrefSize(displaySize.getWidth(), displaySize.getHeight());
        } else {
            setPrefSize(iconSize.getWidth(), iconSize.getHeight());
        }

        // icon size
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
            setGraphicTextGap(10);
        }

        setFont(FontLibrary.getPARAGRAPH_FONT_16());
        setBackground(defaultBackground);
        setAlignment(Pos.CENTER);

        hoverProperty().addListener((obs, was, is) -> {
            setBackground(is ? hoverBackground : defaultBackground);
        });

        focusedProperty().addListener((obs, was, focused) -> {
            setBackground(focused ? hoverBackground : defaultBackground);
        });

//        contextMenu = new ContextMenu();
//        iconified = new CheckMenuItem("Iconify");
//        iconified.setOnAction(event -> {
//            iconify();
//        });
//        contextMenu.getItems().add(iconified);
//        setContextMenu(contextMenu);
    }

    public void iconify() {
        if (getContentDisplay() == ContentDisplay.GRAPHIC_ONLY) {
            setContentDisplay(ContentDisplay.LEFT);
            setPrefSize(displaySize.getWidth(), displaySize.getHeight());
//            iconified.setSelected(false);
        } else {
            setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
            setPrefSize(iconSize.getWidth(), iconSize.getHeight());
//            iconified.setSelected(true);
        }
    }
}
