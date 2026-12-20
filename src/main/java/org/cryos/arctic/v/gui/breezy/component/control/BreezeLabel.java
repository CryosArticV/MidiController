package org.cryos.arctic.v.gui.breezy.component.control;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.text.Font;
import org.cryos.arctic.v.gui.breezy.loaders.BackgroundLibrary;

public class BreezeLabel extends Label {
    public BreezeLabel(String text, Font font) {
        super(text);
        setFont(font);
        setPadding(new Insets(5));
        setBackground(BackgroundLibrary.BASE_BACKGROUND);
    }
}
