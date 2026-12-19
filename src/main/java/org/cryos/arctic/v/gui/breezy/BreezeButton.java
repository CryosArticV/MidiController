package org.cryos.arctic.v.gui.breezy;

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
    public BreezeButton(String text, String svgPath, boolean iconOnly, Paint color) {
        if (!iconOnly) setText(text);
        if (svgPath != null || !svgPath.isBlank()) {
            SVGPath iSvgPath = new SVGPath();
            iSvgPath.setContent(svgPath);
            setGraphic(iSvgPath);
        }



        if (color == null)
            color = Color.WHITESMOKE;

        setPrefSize(80, 30);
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
