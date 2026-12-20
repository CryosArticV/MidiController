package org.cryos.arctic.v.gui.page;

import javafx.geometry.Pos;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Paint;
import org.cryos.arctic.v.gui.breezy.component.BreezeBorderPane;
import org.cryos.arctic.v.gui.breezy.component.BreezeComboBox;
import org.cryos.arctic.v.gui.breezy.component.button.BreezeButton;
import org.cryos.arctic.v.gui.breezy.component.button.BreezeDialPadMenu;
import org.cryos.arctic.v.gui.breezy.loaders.InsetLibrary;
import org.cryos.arctic.v.gui.breezy.loaders.SVGLibrary;

import java.util.ArrayList;


public class PageSetup {
    public static void setConfigPage(BreezeBorderPane breezeBorderPane) {
        breezeBorderPane.reset(Pos.BASELINE_LEFT);

        BreezeButton sendButton = new BreezeButton("Run", SVGLibrary.getSVG(SVGLibrary.SEND_PATH), Paint.valueOf("#04A4F9"));
        sendButton.setIconified(true);
        breezeBorderPane.setBreezeRight(sendButton, Pos.CENTER);
        BorderPane.setMargin(sendButton, InsetLibrary.CENTER_RIGHT_8);

        BreezeDialPadMenu dialPadMenu = new BreezeDialPadMenu("Menu", SVGLibrary.getSVG(SVGLibrary.DIAL_PAD_MENU), null);
        dialPadMenu.setIconified(true);
        breezeBorderPane.setBreezeLeft(dialPadMenu, Pos.CENTER);
        BorderPane.setMargin(dialPadMenu, InsetLibrary.CENTER_LEFT_8);

        // todo get from intel :)
        ArrayList<String> games = new ArrayList<>();
        games.add("ISO-CORE");
        games.add("Tyr");
        games.add("Blossom: The Seed of Life");
        games.add("Aviassembly");

        BreezeComboBox<String> comboBox = new BreezeComboBox<>("Choose Config");
        comboBox.addAll(games);
        breezeBorderPane.setBreezeCenter(comboBox, Pos.CENTER);
    }
}
