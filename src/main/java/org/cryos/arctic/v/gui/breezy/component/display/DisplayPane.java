package org.cryos.arctic.v.gui.breezy.component.display;

import javafx.scene.layout.VBox;
import org.cryos.arctic.v.gui.breezy.loaders.BackgroundLibrary;

import java.util.ArrayList;

public class DisplayPane extends VBox {
    private final DisplaySystem displaySystem;

    public DisplayPane() {
        displaySystem = DisplaySystem.getInstance();
        displaySystem.getDisplays();
    }
}
