package org.cryos.arctic.v.gui.breezy.component;

import javafx.scene.control.Label;
import javafx.scene.layout.TilePane;
import javafx.scene.paint.Paint;
import javafx.scene.shape.SVGPath;

public class BreezeDialPadMenu extends BreezeButton {
    public BreezeDialPadMenu(String text, SVGPath svgPath, boolean iconOnly, Paint color) {
        super(text, svgPath, iconOnly, color);
        BreezeContextMenu popupMenu = new BreezeContextMenu();
    }
}
