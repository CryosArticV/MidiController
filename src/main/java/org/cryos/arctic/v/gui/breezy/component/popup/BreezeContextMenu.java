package org.cryos.arctic.v.gui.breezy.component.popup;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import lombok.Getter;
import org.cryos.arctic.v.gui.breezy.loaders.BackgroundLibrary;

public class BreezeContextMenu extends ContextMenu {
    private static final Background HOVER_BACKGROUND = new Background(new BackgroundFill(
            ((Color) BackgroundLibrary.BASE_BACKGROUND.getFills().getFirst().getFill()).deriveColor(0, 1, 0.9, 1),
            new CornerRadii(4),
            Insets.EMPTY
    ));

    @Getter
    private final ObservableList<MenuItem> items;

    private final VBox root;

    public BreezeContextMenu() {
        items = FXCollections.observableArrayList();
        root = new VBox();

    }
}
