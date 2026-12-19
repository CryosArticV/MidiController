package org.cryos.arctic.v.gui.breezy.component;

import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.Region;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import org.cryos.arctic.v.gui.breezy.loaders.BackgroundLibrary;
import org.cryos.arctic.v.gui.breezy.loaders.ColorLoader;
import org.cryos.arctic.v.gui.breezy.loaders.FontLibrary;

import java.util.Collection;

public class BreezeComboBox<T> extends ComboBox<T> {
    private static final Background hoverBackground = new Background(new BackgroundFill(
            ((Color) BackgroundLibrary.BASE_BACKGROUND.getFills().getFirst().getFill()).deriveColor(0, 1, 0.9, 1),
            new CornerRadii(4),
            Insets.EMPTY
    ));
    private final Color color = (Color) BackgroundLibrary.BASE_BACKGROUND.getFills().getFirst().getFill();

    public BreezeComboBox(String promptText) {
        getStyleClass().remove("combo-box");
        setBackground(BackgroundLibrary.BASE_BACKGROUND);
        setHeight(30);
        setPrefHeight(30);
        setMinHeight(30);
        setMaxHeight(30);
        setPromptText(promptText);
        setVisibleRowCount(6);

//        setBorder(new Border(new BorderStroke(
//                Paint.valueOf("#0290FC"),
//                BorderStrokeStyle.SOLID,
//                new CornerRadii(0),
//                new BorderWidths(0, 0, 2, 0))
//        ));

        setButtonCell(new ListCell<>() {


            {
                hoverProperty().addListener((obs, was, is) -> {
                    setBackground(isHover() && !isEmpty() ?
                            hoverBackground : BackgroundLibrary.BASE_BACKGROUND
                    );
                });
            }

            @Override
            protected void updateItem(T item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? "" : item.toString());
                setBackground(BackgroundLibrary.BASE_BACKGROUND);
                setTextFill(ColorLoader.getColor(color));
                setFont(FontLibrary.getParagraphFont1());

//                hoverProperty().addListener((obs, was, is) -> {
//                    setBackground(is ? hoverBackground : BackgroundLibrary.BASE_BACKGROUND);
//                });
            }
        });

        setCellFactory(listView -> new ListCell<>() {
            private final Color color = (Color) BackgroundLibrary.BASE_BACKGROUND.getFills().getFirst().getFill();

            {
                hoverProperty().addListener((obs, was, is) -> {
                    setBackground(isHover() && !isEmpty() ?
                            hoverBackground : BackgroundLibrary.BASE_BACKGROUND
                    );
                    setBorder(new Border(
                            isHover() && !isEmpty() ?
                                    new BorderStroke(
                                            Paint.valueOf("#0290FC"),
                                            BorderStrokeStyle.SOLID,
                                            new CornerRadii(0),
                                            new BorderWidths(0, 0, 2, 0)
                                    ) :
                                    new BorderStroke(
                                            Paint.valueOf("#0290FC"),
                                            BorderStrokeStyle.SOLID,
                                            new CornerRadii(0),
                                            new BorderWidths(0, 0, 0, 0)
                                    )
                    ));
                });

                listView.setBackground(BackgroundLibrary.BASE_BACKGROUND);

            }

            @Override
            protected void updateItem(T item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? "" : item.toString());
                setBackground(BackgroundLibrary.BASE_BACKGROUND);
                setTextFill(ColorLoader.getColor(color));
                setFont(FontLibrary.getParagraphFont2());
            }
        });

        // 4. Arrow button and arrow, once the skin exists
        skinProperty().addListener((obs, oldSkin, newSkin) -> {
            if (newSkin == null) return;

            Node arrowButton = lookup(".arrow-button");
            if (arrowButton instanceof Region r) r.setBackground(BackgroundLibrary.BASE_BACKGROUND);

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
