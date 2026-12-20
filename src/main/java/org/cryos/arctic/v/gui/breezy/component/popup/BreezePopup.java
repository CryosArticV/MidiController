package org.cryos.arctic.v.gui.breezy.component.popup;

import javafx.stage.Popup;

public class BreezePopup extends Popup {
    public BreezePopup() {
        // todo set style
        setAutoHide(true);
        setAutoFix(true);
        setConsumeAutoHidingEvents(true);
        setHideOnEscape(true);
        setAnchorLocation(AnchorLocation.WINDOW_BOTTOM_LEFT);
    }
}
