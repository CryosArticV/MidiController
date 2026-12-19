package org.cryos.arctic.v.gui.breezy.loaders;

import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;

public class ColorLoader {
    public static Paint getColor(Color color) {
        boolean isLight = !((0.299 * color.getRed() + 0.587 * color.getGreen() + 0.114 * color.getBlue()) > 0.5);

        if (isLight) {
            return (Color.WHITESMOKE);
        } else {
            return (Color.BLACK);
        }
    }

    public static Paint getColor(Paint paint) {
        return getColor((Color) paint);
    }
}


