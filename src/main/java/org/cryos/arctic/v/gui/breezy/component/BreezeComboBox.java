package org.cryos.arctic.v.gui.breezy.component;

import javafx.scene.control.ComboBox;
import org.cryos.arctic.v.gui.breezy.loaders.BackgroundLibrary;

public class BreezeComboBox<T> extends ComboBox<T> {
    public BreezeComboBox() {
        super();
        setBackground(BackgroundLibrary.BASE_BACKGROUND);
    }
}
