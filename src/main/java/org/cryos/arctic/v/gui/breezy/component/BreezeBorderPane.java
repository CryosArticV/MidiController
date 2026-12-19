package org.cryos.arctic.v.gui.breezy.component;

import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.layout.BorderPane;
import org.cryos.arctic.v.gui.breezy.loaders.BackgroundLibrary;

public class BreezeBorderPane extends BorderPane {
    public BreezeBorderPane() {
        setBackground(BackgroundLibrary.BASE_BACKGROUND);
    }

    public void setBreezeRight(Node node, Pos pos) {
        setRight(node);
        setAlignment(node, pos);
    }

    public void setBreezeLeft(Node node, Pos pos) {
        setLeft(node);
        setAlignment(node, pos);
    }

    public void setBreezeCenter(Node node, Pos pos) {
        setCenter(node);
        setAlignment(node, pos);
    }

    public void setBreezeTop(Node node, Pos pos) {
        setTop(node);
        setAlignment(node, pos);
    }

    public void setBreezeBottom(Node node, Pos pos) {
        setBottom(node);
        setAlignment(node, pos);
    }

    public void reset() {
        setCenter(null);
        setLeft(null);
        setRight(null);
        setTop(null);
        setBottom(null);
    }
}
