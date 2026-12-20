package org.cryos.arctic.v.gui.breezy.component.custom;

import javafx.scene.control.Label;
import org.cryos.arctic.v.gui.breezy.component.BreezeBorderPane;
import org.cryos.arctic.v.gui.breezy.component.control.BreezeButton;

import java.util.ArrayList;

public class BreezeDisplayCase extends BreezeBorderPane {
    private final Label caseLabel;
    private final ArrayList<BreezeButton> buttonList;

    public BreezeDisplayCase(String caseText) {
        caseLabel = new Label(caseText);
        buttonList = new ArrayList<>(4);
    }

    public ArrayList<BreezeButton> getFunctions() {
        return buttonList;
    }

    public void setText(String text) {
        caseLabel.setText(text);
    }
}
