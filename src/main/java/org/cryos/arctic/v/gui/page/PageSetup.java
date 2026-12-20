package org.cryos.arctic.v.gui.page;

import javafx.geometry.Pos;
import javafx.scene.layout.BorderPane;
import org.cryos.arctic.v.gui.breezy.component.BreezeBorderPane;
import org.cryos.arctic.v.gui.breezy.component.control.BreezeButton;
import org.cryos.arctic.v.gui.breezy.component.custom.BreezeDialPadMenu;
import org.cryos.arctic.v.gui.breezy.component.custom.BreezeDisplayCase;
import org.cryos.arctic.v.gui.breezy.component.popup.BreezeComboBox;
import org.cryos.arctic.v.gui.breezy.loaders.ColorLoader;
import org.cryos.arctic.v.gui.breezy.loaders.InsetLibrary;
import org.cryos.arctic.v.gui.breezy.loaders.SVGLibrary;

import java.util.ArrayList;


public class PageSetup {
    public static void setConfigPage(BreezeBorderPane breezeBorderPane) {
        breezeBorderPane.reset(Pos.BASELINE_LEFT);

        BreezeButton sendButton = new BreezeButton("Run", SVGLibrary.getSVG(SVGLibrary.SEND), Paint.valueOf("#04A4F9"));
        sendButton.iconify();
        breezeBorderPane.setBreezeRight(sendButton, Pos.CENTER);
        BorderPane.setMargin(sendButton, InsetLibrary.CENTER_RIGHT_8);

        BreezeDialPadMenu dialPadMenu = new BreezeDialPadMenu("Menu", SVGLibrary.getSVG(SVGLibrary.DIAL_PAD_MENU), null);
        dialPadMenu.iconify();
        breezeBorderPane.setBreezeLeft(dialPadMenu, Pos.CENTER);
        BorderPane.setMargin(dialPadMenu, InsetLibrary.CENTER_LEFT_8);

        dialPadMenu.getPopup().getDisplayCases().add(new BreezeDisplayCase("Config"));
        dialPadMenu.getPopup().getDisplayCases().add(new BreezeDisplayCase("Devices"));
        dialPadMenu.getPopup().getDisplayCases().add(new BreezeDisplayCase("Misc"));

        dialPadMenu.getPopup().getDisplayCases().getFirst().getButtons().addAll(
                new BreezeButton("Create"),
                new BreezeButton("Rename"),
                new BreezeButton("Edit"),
                new BreezeButton("Delete")
        );

        dialPadMenu.getPopup().getDisplayCases().getLast().getButtons().addAll(
                new BreezeButton("Manual", SVGLibrary.getSVG(SVGLibrary.EXIT), true),
                new BreezeButton("Exit", SVGLibrary.getSVG(SVGLibrary.EXIT), Paint.valueOf("#ed4934"), true)
        );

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
