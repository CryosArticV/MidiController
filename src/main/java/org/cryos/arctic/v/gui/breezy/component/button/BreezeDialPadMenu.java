package org.cryos.arctic.v.gui.breezy.component.button;

import javafx.geometry.Bounds;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.TilePane;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.SVGPath;
import org.cryos.arctic.v.gui.breezy.component.BreezePopup;
import org.cryos.arctic.v.gui.breezy.loaders.BackgroundLibrary;
import org.cryos.arctic.v.gui.breezy.loaders.FontLibrary;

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
            tilePane.setPrefWidth(170);

            tilePane.setBackground(BackgroundLibrary.BASE_BACKGROUND);
            tilePane.setPadding(new Insets(6));

            for (int i = 0; i < 18; i++) {
                Label label = new Label("L" + (i + 1));
                label.setPrefSize(30, 30);
                label.setMinSize(30, 30);
                label.setMaxSize(30, 30);
                label.setAlignment(Pos.CENTER);

                Color backgroundColor = Color.WHITESMOKE;
                label.hoverProperty().addListener((obs, was, is) -> {
                    label.setBackground(is ? new Background(new BackgroundFill(
                            backgroundColor.deriveColor(0, 1, 0.9, 1),
                            new CornerRadii(4),
                            Insets.EMPTY
                    )) :
                            new Background(new BackgroundFill(
                                    backgroundColor,
                                    new CornerRadii(4),
                                    Insets.EMPTY
                            )));
                });

                tilePane.getChildren().add(label);
            }

            getContent().add(tilePane);
        }

        public double getComputerHeight() {
            return tilePane.prefHeight(-1);
        }
    }
}
