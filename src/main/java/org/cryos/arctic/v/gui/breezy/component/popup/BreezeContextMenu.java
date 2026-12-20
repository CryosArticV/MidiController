package org.cryos.arctic.v.gui.breezy.component.popup;

import javafx.scene.control.ContextMenu;

// fixme: not used maybe delete it
public class BreezeContextMenu extends ContextMenu {
    private static final Background HOVER_BACKGROUND = new Background(new BackgroundFill(
            ((Color) BackgroundLibrary.BASE_BACKGROUND.getFills().getFirst().getFill()).deriveColor(0, 1, 0.9, 1),
            new CornerRadii(4),
            Insets.EMPTY
    ));

    public BreezeContextMenu() {
        super();
    }
}
