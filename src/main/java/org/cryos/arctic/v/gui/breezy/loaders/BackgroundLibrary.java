package org.cryos.arctic.v.gui.breezy.loaders;

import javafx.geometry.Insets;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;

public class BackgroundLibrary {
    public static final Background BASE_BACKGROUND = new Background(new BackgroundFill(
            Color.WHITESMOKE,
            new CornerRadii(8),
            Insets.EMPTY
    ));
}
