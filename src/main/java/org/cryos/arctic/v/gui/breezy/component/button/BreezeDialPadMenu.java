package org.cryos.arctic.v.gui.breezy.component.button;

import javafx.geometry.Bounds;
import javafx.scene.control.Label;
import javafx.scene.layout.TilePane;
import javafx.scene.paint.Paint;
import javafx.scene.shape.SVGPath;
import org.cryos.arctic.v.gui.breezy.component.BreezePopup;
import org.cryos.arctic.v.gui.breezy.loaders.BackgroundLibrary;

public class BreezeDialPadMenu extends BreezeButton {
    private final BreezeDialPadPopup popup;

    public BreezeDialPadMenu(String text, SVGPath svgPath, boolean iconOnly, Paint color) {
        super(text, svgPath, iconOnly, color);
        popup = new BreezeDialPadPopup();
        setOnContextMenuRequested(event -> {
            popup.show(this, event.getScreenX(), event.getScreenY());
        });
    }

    public static class BreezeDialPadPopup extends BreezePopup {
        public BreezeDialPadPopup() {
            TilePane tilePane = new TilePane();
            tilePane.setHgap(10);
            tilePane.setVgap(10);
            tilePane.setPrefColumns(4);
            tilePane.setPrefRows(4);

            for (int i = 0; i < 10; i++) {
                tilePane.getChildren().add(new Label("L" + (i + 1)));
            }

            getContent().add(tilePane);
        }
    }
}
