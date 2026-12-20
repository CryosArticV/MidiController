package org.cryos.arctic.v.gui.breezy.component.custom;

import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import org.cryos.arctic.v.gui.breezy.component.BreezeBorderPane;
import org.cryos.arctic.v.gui.breezy.component.control.BreezeButton;
import org.cryos.arctic.v.gui.breezy.component.control.BreezeLabel;
import org.cryos.arctic.v.gui.breezy.loaders.BackgroundLibrary;
import org.cryos.arctic.v.gui.breezy.loaders.FontLibrary;

public class BreezeDisplayCase extends BreezeBorderPane {
    private static final Background HOVER_BACKGROUND = new Background(new BackgroundFill(
            ((Color) BackgroundLibrary.BASE_BACKGROUND.getFills().getFirst().getFill()).deriveColor(0, 1, 0.9, 1),
            new CornerRadii(4),
            Insets.EMPTY
    ));
    private final BreezeLabel caseLabel;
    private final HBox caseBox;
    private final ObservableList<BreezeButton> buttonList;

    public BreezeDisplayCase(String caseText) {

        setPadding(new Insets(5));
        setBackground(HOVER_BACKGROUND);

        setMinWidth(240);
        setPrefWidth(VBox.USE_COMPUTED_SIZE);
        setMaxWidth(Double.MAX_VALUE);

        setMinHeight(50);
        setPrefHeight(50);
        setMaxHeight(50);

        caseLabel = new BreezeLabel(caseText, FontLibrary.getPARAGRAPH_FONT_16());
        caseLabel.setBackground(HOVER_BACKGROUND);
        caseLabel.setMinWidth(120);
        caseLabel.setPrefWidth(120);
        caseLabel.setMaxWidth(120);
        setBreezeLeft(caseLabel, Pos.CENTER);

        caseBox = new HBox();

        caseBox.setMinWidth(150);
        caseBox.setPrefWidth(VBox.USE_COMPUTED_SIZE);
        caseBox.setMaxWidth(Double.MAX_VALUE);

        caseBox.setMinHeight(40);
        caseBox.setPrefHeight(40);
        caseBox.setMaxHeight(40);

        caseBox.setBackground(BackgroundLibrary.BASE_BACKGROUND);
        caseBox.setAlignment(Pos.CENTER_LEFT);
        caseBox.setSpacing(5);
        caseBox.setPadding(new Insets(0, 5, 0, 5));

        setBreezeCenter(caseBox, Pos.CENTER_LEFT);

        buttonList = FXCollections.observableArrayList();
        buttonList.addListener((ListChangeListener<BreezeButton>) change -> {
            while (change.next()) {
                if (change.wasAdded()) {
                    caseBox.getChildren().addAll(change.getAddedSubList());
                } else if (change.wasRemoved()) {
                    caseBox.getChildren().removeAll(change.getRemoved());
                }
            }
        });
    }

    public ObservableList<BreezeButton> getButtons() {
        return buttonList;
    }

    public void setText(String text) {
        caseLabel.setText(text);
    }
}
