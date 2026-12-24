package org.cryos.arctic.v.breezy.component.control;

import javafx.scene.control.Label;
import javafx.scene.text.Font;
import org.cryos.arctic.v.breezy.loaders.BackgroundLibrary;
import org.cryos.arctic.v.breezy.loaders.InsetLibrary;

public class BreezeLabel extends Label {
    public BreezeLabel(String text, Font font) {
        super(text);
        setFont(font);
        setPadding(InsetLibrary.CENTER_5);
        setBackground(BackgroundLibrary.BASE_BACKGROUND);
    }
}
