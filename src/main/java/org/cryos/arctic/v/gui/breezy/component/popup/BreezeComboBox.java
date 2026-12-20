package org.cryos.arctic.v.gui.breezy.component.popup;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.Region;
import javafx.scene.paint.Color;
import org.cryos.arctic.v.gui.breezy.component.BreezeListCell;
import org.cryos.arctic.v.gui.breezy.loaders.BackgroundLibrary;
import org.cryos.arctic.v.gui.breezy.loaders.ColorLoader;
import org.cryos.arctic.v.gui.breezy.loaders.FontLibrary;

import java.util.Collection;

public class BreezeComboBox<T> extends ComboBox<T> {
    private static final Background HOVER_BACKGROUND = new Background(new BackgroundFill(
            ((Color) BackgroundLibrary.BASE_BACKGROUND.getFills().getFirst().getFill()).deriveColor(0, 1, 0.9, 1),
            new CornerRadii(4),
            Insets.EMPTY
    ));
    private final Color color = (Color) BackgroundLibrary.BASE_BACKGROUND.getFills().getFirst().getFill();

    public BreezeComboBox(String promptText) {

        getStyleClass().remove("combo-box"); // default combo box css
        setBackground(HOVER_BACKGROUND); // set background

        setHeight(30);
        setPrefHeight(30);
        setMinHeight(30);
        setMaxHeight(30);

        setPrefWidth(350);

        setPromptText(promptText); // default text so users can find combo box
        setVisibleRowCount(6);

        setButtonCell(new BreezeListCell<T>() {
            {
                setAlignment(Pos.CENTER);
            }

            @Override
            protected void updateItem(T item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? "" : item.toString());
                setBackground(HOVER_BACKGROUND);
                setTextFill(ColorLoader.getColor(color));
                setFont(FontLibrary.getPARAGRAPH_FONT_16());
            }
        });

        // each list cell in list view
        setCellFactory(listView -> new BreezeListCell<>() {
            private final Color color = (Color) BackgroundLibrary.BASE_BACKGROUND.getFills().getFirst().getFill();

            {
                listView.setBackground(BackgroundLibrary.BASE_BACKGROUND);
                listView.setFixedCellSize(30);
                listView.setPadding(new Insets(5));
            }

            @Override
            protected void updateItem(T item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? "" : item.toString());
                setBackground(BackgroundLibrary.BASE_BACKGROUND);
                setTextFill(ColorLoader.getColor(color));
                setFont(FontLibrary.getPARAGRAPH_FONT_12());
            }
        });

        // 4. Arrow button and arrow, once the skin exists
        skinProperty().addListener((obs, oldSkin, newSkin) -> {
            if (newSkin == null) return;

            Node arrowButton = lookup(".arrow-button");
            if (arrowButton instanceof Region r) r.setBackground(HOVER_BACKGROUND);

            Node arrow = lookup(".arrow");
            if (arrow instanceof Region r) r.setBackground(new Background(new BackgroundFill(
                    ColorLoader.getColor(color),
                    new CornerRadii(4),
                    Insets.EMPTY
            )));
        });

        setOnShown(e -> {
            ListView<?> listView = (ListView<?>) lookup(".list-view");
            if (listView == null) return;
            setBackground(BackgroundLibrary.BASE_BACKGROUND);

            Region popup = (Region) listView.getParent();
            popup.setBackground(BackgroundLibrary.BASE_BACKGROUND);
            popup.setPadding(Insets.EMPTY);
        });
    }

    public void addAll(Collection<? extends T> c) {
        getItems().addAll(c);
        setVisibleRowCount(c.size() + 2);
    }
}
