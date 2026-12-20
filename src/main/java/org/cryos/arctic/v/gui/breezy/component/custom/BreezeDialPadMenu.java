package org.cryos.arctic.v.gui.breezy.component.custom;

import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.geometry.Bounds;
import javafx.geometry.Insets;
import javafx.scene.layout.TilePane;
import javafx.scene.paint.Paint;
import javafx.scene.shape.SVGPath;
import lombok.Getter;
import org.cryos.arctic.v.gui.breezy.component.control.BreezeButton;
import org.cryos.arctic.v.gui.breezy.component.popup.BreezePopup;
import org.cryos.arctic.v.gui.breezy.loaders.BackgroundLibrary;

public class BreezeDialPadMenu extends BreezeButton {
    @Getter
    private final BreezeDialPadPopup popup;

    public BreezeDialPadMenu(String text, SVGPath svgPath, Paint color) {
        super(text, svgPath, color);
        popup = new BreezeDialPadPopup();

        this.setOnAction(event -> {
            if (popup.isShowing()) {
                popup.hide();
                return;
            }

            Bounds buttonBounds = this.localToScreen(this.getBoundsInLocal());
            if (buttonBounds == null) return;
            popup.show(this, buttonBounds.getMinX() - 8, buttonBounds.getMinY() - 16); // y:176
        });
    }

    public static class BreezeDialPadPopup extends BreezePopup {
        private final TilePane tilePane;
        private final ObservableList<BreezeDisplayCase> displayCaseList;

        public BreezeDialPadPopup() {
            tilePane = new TilePane();
            tilePane.setBackground(BackgroundLibrary.BASE_BACKGROUND);
            tilePane.setPadding(new Insets(6));

            tilePane.setHgap(10);
            tilePane.setVgap(10);

            tilePane.setBackground(BackgroundLibrary.BASE_BACKGROUND);
            tilePane.setPadding(new Insets(6));

            for (int i = 0; i < 25; i++) {
                BreezeButton label = new BreezeButton("B" + (i + 1));
                label.setFont(FontLibrary.getPARAGRAPH_FONT_12());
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

            displayCaseList = FXCollections.observableArrayList();
            displayCaseList.addListener((ListChangeListener<BreezeDisplayCase>) change -> {
                while (change.next()) {
                    if (change.wasAdded()) {
                        tilePane.getChildren().addAll(change.getAddedSubList());
                    } else if (change.wasRemoved()) {
                        tilePane.getChildren().removeAll(change.getRemoved());
                    }
                }
            });
        }
    }
}
