package org.cryos.arctic.v.gui.breezy.component.button;

import javafx.geometry.Bounds;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.TilePane;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.SVGPath;
import org.cryos.arctic.v.gui.breezy.component.BreezePopup;
import org.cryos.arctic.v.gui.breezy.loaders.BackgroundLibrary;

public class BreezeDialPadMenu extends BreezeButton {
    private final BreezeDialPadPopup popup;

    public BreezeDialPadMenu(String text, SVGPath svgPath, boolean iconOnly, Paint color) {
        super(text, svgPath, iconOnly, color);
        popup = new BreezeDialPadPopup();

        this.setOnAction(event -> {
            if (popup.isShowing()) {
                popup.hide();
                return;
            }
            Bounds buttonBounds = this.localToScreen(this.getBoundsInLocal());
            if (buttonBounds == null) return;
            popup.show(this, buttonBounds.getMinX() - 8, (buttonBounds.getMinY() - (popup.getComputerHeight() + 16))); // y:176
        });
    }

    public static class BreezeDialPadPopup extends BreezePopup {
        private final TilePane tilePane;

        public BreezeDialPadPopup() {
            tilePane = new TilePane();
            tilePane.setHgap(10);
            tilePane.setVgap(10);
            tilePane.setPrefColumns(4);
            tilePane.setPrefRows(4);
            tilePane.setPrefSize(128, 128);

            tilePane.setBackground(BackgroundLibrary.BASE_BACKGROUND);

            for (int i = 0; i < 10; i++) {
                tilePane.getChildren().add(new Label("L" + (i + 1)));
            }

            getContent().add(tilePane);
        }
    }
}
