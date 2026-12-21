package org.cryos.arctic.v.gui.breezy.component.display;

import javafx.scene.layout.VBox;
import org.cryos.arctic.v.gui.breezy.loaders.BackgroundLibrary;

import java.util.ArrayList;

public class DisplayPane extends BreezeTilePane {
    private final DisplaySystem displaySystem;

    public DisplayPane() {
        setBackground(BackgroundLibrary.BASE_BACKGROUND);
        displaySystem = DisplaySystem.getInstance();
        ArrayList<Display> display = displaySystem.getDisplays();
        for (Display d : display) {
            System.out.println(d.toString());
        }
        setVgap(10);
        setHgap(10);
        setPrefColumns(5);
        setPrefRows(5);
    }
}
