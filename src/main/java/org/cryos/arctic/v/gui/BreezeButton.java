package org.cryos.arctic.v.gui;

import javafx.scene.control.Button;
import javafx.scene.shape.SVGPath;

public class BreezeButton extends Button {
    public BreezeButton(String text, String svgPath, boolean iconOnly) {
        if (!iconOnly) setText(text);
        if (svgPath != null || !svgPath.isBlank()) {
            SVGPath iSvgPath = new SVGPath();
            iSvgPath.setContent(svgPath);
            setGraphic(iSvgPath);
        }
        setPrefSize(80, 30);
        setFont(FontLibrary.getParagraphFont1());
    }
}
