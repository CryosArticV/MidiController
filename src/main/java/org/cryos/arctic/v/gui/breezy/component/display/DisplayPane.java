package org.cryos.arctic.v.gui.breezy.component.display;

import javafx.scene.layout.VBox;
import org.cryos.arctic.v.gui.breezy.loaders.BackgroundLibrary;

public class DisplayPane extends BreezeTilePane {
import java.util.ArrayList;

    private final DisplaySystem displaySystem;

    public DisplayPane() {
        displaySystem = DisplaySystem.getInstance();
        displaySystem.getDisplays();
    }
}
