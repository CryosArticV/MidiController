package org.cryos.arctic.v.gui;

import javafx.geometry.Rectangle2D;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import org.cryos.arctic.v.gui.breezy.component.BreezeScene;

public class BreezeWindow extends Stage {
    public BreezeWindow(Pane root, String name, double width, double height) {

        setScene(new BreezeScene(root, width, height));
        root.setPrefSize(width, height);
        root.setMaxSize(width, height);
        root.setMinSize(width, height);

        BreezeStage.movableStage(this, root);
        BreezeStage.stageSetup(this);

        setTitle(name);
        setWidth(width);
        setHeight(height);
    }

    public Rectangle2D getSize() {
        return new Rectangle2D(getX(), getY(), getWidth(), getHeight());
    }

    public void setPosition() {

    }
}
