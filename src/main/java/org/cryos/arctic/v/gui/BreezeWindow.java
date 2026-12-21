package org.cryos.arctic.v.gui;

import javafx.geometry.Rectangle2D;
import javafx.stage.Stage;
import org.cryos.arctic.v.gui.breezy.component.BreezeBorderPane;
import org.cryos.arctic.v.gui.breezy.component.BreezeScene;

public class BreezeWindow extends Stage {
    public BreezeWindow(String name, double width, double height) {

        BreezeBorderPane root = new BreezeBorderPane();
        setScene(new BreezeScene(root, width, height));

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
