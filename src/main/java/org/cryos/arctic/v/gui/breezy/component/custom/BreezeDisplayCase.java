package org.cryos.arctic.v.gui.breezy.component.custom;

import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.cryos.arctic.v.gui.breezy.component.BreezeBorderPane;
import org.cryos.arctic.v.gui.breezy.component.control.BreezeLabel;
import org.cryos.arctic.v.gui.breezy.loaders.BackgroundLibrary;
import org.cryos.arctic.v.gui.breezy.loaders.FontLibrary;
import org.cryos.arctic.v.gui.breezy.loaders.InsetLibrary;

public class BreezeDisplayCase extends BreezeBorderPane {

    private final BreezeLabel caseLabel;
    private final HBox caseBox;
    private final ObservableList<Node> buttonList;

    public BreezeDisplayCase(String caseText) {

        setPadding(InsetLibrary.CENTER_5);
        setBackground(BackgroundLibrary.BASE_BACKGROUND_DARKER);

        setMinWidth(240);
        setPrefWidth(VBox.USE_COMPUTED_SIZE);
        setMaxWidth(Double.MAX_VALUE);

        setMinHeight(50);
        setPrefHeight(50);
        setMaxHeight(50);

        caseLabel = new BreezeLabel(caseText, FontLibrary.getPARAGRAPH_FONT_16());
        caseLabel.setBackground(BackgroundLibrary.BASE_BACKGROUND_DARKER);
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
        buttonList.addListener((ListChangeListener<Node>) change -> {
            while (change.next()) {
                if (change.wasAdded()) {
                    caseBox.getChildren().addAll(change.getAddedSubList());
                } else if (change.wasRemoved()) {
                    caseBox.getChildren().removeAll(change.getRemoved());
                }
            }
        });
    }

    public ObservableList<Node> getButtons() {
        return buttonList;
    }

    public void setText(String text) {
        caseLabel.setText(text);
    }
}
