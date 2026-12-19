package org.cryos.arctic.v.gui.breezy.component;

import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListCell;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.Region;
import javafx.scene.paint.Color;
import org.cryos.arctic.v.gui.breezy.loaders.BackgroundLibrary;
import org.cryos.arctic.v.gui.breezy.loaders.ColorLoader;
import org.cryos.arctic.v.gui.breezy.loaders.FontLibrary;

public class BreezeComboBox<T> extends ComboBox<T> {
    public BreezeComboBox() {
        getStyleClass().remove("combo-box");
        setBackground(BackgroundLibrary.BASE_BACKGROUND);
        setHeight(30);
        setPrefHeight(30);
        setMinHeight(30);
        setMaxHeight(30);

//        setButtonCell(new ListCell<>() {
//            private void updateItem(String item, boolean empty) {
//                super.updateItem(item, empty);
//                setText(empty ? null : item);
//                setTextFill(Color.WHITE);
//                setBackground(Background.EMPTY);
//            }
//        });

// 3. Popup rows
//        setCellFactory(lv -> new ListCell<>() {
//            @Override
//            private void updateItem(String item, boolean empty) {
//                super.updateItem(item, empty);
//                setText(empty ? null : item);
//                setTextFill(Color.WHITE);
//                setBackground(BackgroundLibrary.BASE_BACKGROUND);
//            }
//        });
//
// 4. Arrow button and arrow, once the skin exists
        skinProperty().addListener((obs, oldSkin, newSkin) -> {
            if (newSkin == null) return;

            Node arrowButton = lookup(".arrow-button");
            if (arrowButton instanceof Region r) r.setBackground(Background.EMPTY);

            Node arrow = lookup(".arrow");
            if (arrow instanceof Region r) r.setBackground(new Background(
                    new BackgroundFill(Color.WHITE, CornerRadii.EMPTY, Insets.EMPTY)));
        });
    }
}
