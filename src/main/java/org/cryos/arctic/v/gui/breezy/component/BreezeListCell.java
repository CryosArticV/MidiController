package org.cryos.arctic.v.gui.breezy.component;

import javafx.geometry.Insets;
import javafx.scene.control.ListCell;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import org.cryos.arctic.v.gui.breezy.loaders.BackgroundLibrary;

public class BreezeListCell<T> extends ListCell<T> {
    private static final Background hoverBackground = new Background(new BackgroundFill(
            ((Color) BackgroundLibrary.BASE_BACKGROUND.getFills().getFirst().getFill()).deriveColor(0, 1, 0.9, 1),
            new CornerRadii(4),
            Insets.EMPTY
    ));
    private final Color color = (Color) BackgroundLibrary.BASE_BACKGROUND.getFills().getFirst().getFill();

    public BreezeListCell() {
        hoverProperty().addListener((obs, was, is) -> {
            setBackground(isHover() && !isEmpty() ?
                    hoverBackground : BackgroundLibrary.BASE_BACKGROUND
            );
            setBorder(new Border(
                    isHover() && !isEmpty() ?
                            new BorderStroke(
                                    Paint.valueOf("#0290FC"),
                                    BorderStrokeStyle.SOLID,
                                    new CornerRadii(4),
                                    new BorderWidths(0, 0, 2, 0)
                            ) :
                            new BorderStroke(
                                    Paint.valueOf("#0290FC"),
                                    BorderStrokeStyle.SOLID,
                                    new CornerRadii(4),
                                    new BorderWidths(0, 0, 0, 0)
                            )
            ));
        });
    }
}
