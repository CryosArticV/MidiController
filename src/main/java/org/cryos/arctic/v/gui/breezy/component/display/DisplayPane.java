package org.cryos.arctic.v.gui.breezy.component.display;

import org.cryos.arctic.v.gui.breezy.component.pane.BreezeTilePane;

public class DisplayPane extends BreezeTilePane {
    private final DisplaySystem displaySystem;

    public DisplayPane() {
        displaySystem = DisplaySystem.getInstance();
        displaySystem.getDisplays();
    }
}
