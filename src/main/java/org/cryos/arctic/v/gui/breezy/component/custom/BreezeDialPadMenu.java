package org.cryos.arctic.v.gui.breezy.component.custom;

import javafx.animation.PauseTransition;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.geometry.Bounds;
import javafx.geometry.Insets;
import javafx.scene.layout.TilePane;
import javafx.scene.paint.Paint;
import javafx.scene.shape.SVGPath;
import javafx.util.Duration;
import lombok.Getter;
import org.cryos.arctic.v.gui.breezy.component.control.BreezeButton;
import org.cryos.arctic.v.gui.breezy.component.popup.BreezePopup;
import org.cryos.arctic.v.gui.breezy.loaders.BackgroundLibrary;

public class BreezeDialPadMenu extends BreezeButton {
    @Getter
    private final BreezeDialPadPopup popup;

    // a timer that can be used to run events
    private final PauseTransition closeDelay = new PauseTransition(Duration.millis(200));

    public BreezeDialPadMenu(String text, SVGPath svgPath, Paint color) {
        super(text, svgPath, color);
        popup = new BreezeDialPadPopup();

        closeDelay.setOnFinished(e -> {
            if (!isHover() && !popup.getContent().getFirst().isHover()) popup.hide();
        });
        popup.getContent().getFirst().setOnMouseExited(e -> closeDelay.playFromStart());

        this.setOnMouseEntered(event -> {
            closeDelay.stop();
            if (!popup.isShowing()) popPopup();
        });
        this.setOnMouseExited(event -> {
            closeDelay.playFromStart();
        });
    }

    private void popPopup() {
        if (popup.isShowing()) {
            popup.hide();
        } else {
            Bounds buttonBounds = this.localToScreen(this.getBoundsInLocal());
            if (buttonBounds == null) return;
            popup.show(this, buttonBounds.getMinX() - 8, buttonBounds.getMinY() - 16); // y:176
        }
    }

    public static class BreezeDialPadPopup extends BreezePopup {
        private final TilePane tilePane;
        @Getter
        private final ObservableList<BreezeDisplayCase> displayCases;

        public BreezeDialPadPopup() {

            setAutoHide(false);
            setConsumeAutoHidingEvents(false);

            tilePane = new TilePane();
            tilePane.setBackground(BackgroundLibrary.BASE_BACKGROUND);
            tilePane.setPadding(new Insets(6));

            tilePane.setHgap(10);
            tilePane.setVgap(10);

            tilePane.setPrefColumns(1);
            tilePane.setPrefRows(4);

            tilePane.setMinWidth(200);
            tilePane.setPrefWidth(TilePane.USE_COMPUTED_SIZE);
            tilePane.setMaxWidth(Double.MAX_VALUE);

            tilePane.setOnMouseExited(event -> {
                for (Window window : Window.getWindows()) {
                    if (window != this && window instanceof PopupWindow popupWindow && popupWindow.isShowing())
                        return;
                }
                hide();
            });

            getContent().add(tilePane);

            displayCases = FXCollections.observableArrayList();
            displayCases.addListener((ListChangeListener<BreezeDisplayCase>) change -> {
                while (change.next()) {
                    if (change.wasAdded()) {
                        tilePane.getChildren().addAll(change.getAddedSubList());
                    }
                    if (change.wasRemoved()) {
                        tilePane.getChildren().removeAll(change.getRemoved());
                    }
                }
            });
        }
    }
}
