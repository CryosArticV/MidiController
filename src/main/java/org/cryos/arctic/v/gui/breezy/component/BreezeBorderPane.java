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
        reset(Pos.TOP_RIGHT);
    }

    /**
     * Reset BorderPane by removing all child nodes except the position given.
     *
     * <pre><code>
     *     Pos.CENTER                               // center
     *     Pos.TOP_CENTER                           // top
     *     Pos.BOTTOM_CENTER                        // bottom
     *     Pos.CENTER_LEFT, Pos.BASELINE_LEFT       // left
     *     Pos.CENTER_RIGHT, Pos.BASELINE_RIGHT     // right
     * </code></pre>
     *
     * @param pos The position of the node that will not be erased or reset.
     */
    public void reset(Pos pos) {
        switch (pos) {
            case CENTER -> {
                setLeft(null);
                setRight(null);
                setTop(null);
                setBottom(null);
            }
            case TOP_CENTER -> {
                setCenter(null);
                setLeft(null);
                setRight(null);
                setBottom(null);
            }
            case BOTTOM_CENTER -> {
                setCenter(null);
                setLeft(null);
                setRight(null);
                setTop(null);
            }
            case BASELINE_LEFT, CENTER_LEFT -> {
                setCenter(null);
                setRight(null);
                setTop(null);
                setBottom(null);
            }
            case BASELINE_RIGHT, CENTER_RIGHT -> {
                setCenter(null);
                setLeft(null);
                setTop(null);
                setBottom(null);
            }
            default -> {
                setCenter(null);
                setLeft(null);
                setRight(null);
                setTop(null);
                setBottom(null);
            }
        }
    }
}
