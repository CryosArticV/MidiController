package org.cryos.arctic.v.gui.page;

import javafx.geometry.Pos;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import org.cryos.arctic.v.gui.breezy.component.BreezeBorderPane;
import org.cryos.arctic.v.gui.breezy.component.control.BreezeButton;
import org.cryos.arctic.v.gui.breezy.component.popup.BreezeComboBox;
import org.cryos.arctic.v.gui.breezy.loaders.ColorLoader;
import org.cryos.arctic.v.gui.breezy.loaders.InsetLibrary;
import org.cryos.arctic.v.gui.breezy.loaders.SVGLibrary;
import org.cryos.arctic.v.gui.custom.BreezeDialPadMenu;
import org.cryos.arctic.v.gui.custom.BreezeDisplayCase;

import java.util.ArrayList;
import java.util.Arrays;


public class PageSetup {
    public static void setConfigPage(BreezeBorderPane breezeBorderPane) {
        breezeBorderPane.reset(Pos.BASELINE_LEFT);

        BreezeButton sendButton = new BreezeButton("Run", SVGLibrary.getSVG(SVGLibrary.SEND), ColorLoader.BASIC_BLUE);
        sendButton.iconify();
        breezeBorderPane.setBreezeRight(sendButton, Pos.CENTER);
        BorderPane.setMargin(sendButton, InsetLibrary.CENTER_RIGHT_8);

        BreezeDialPadMenu dialPadMenu = new BreezeDialPadMenu("Menu", SVGLibrary.getSVG(SVGLibrary.DIAL_PAD_MENU), null);
        dialPadMenu.iconify();
        breezeBorderPane.setBreezeLeft(dialPadMenu, Pos.CENTER);
        BorderPane.setMargin(dialPadMenu, InsetLibrary.CENTER_LEFT_8);

        dialPadMenu.getPopup().getDisplayCases().add(new BreezeDisplayCase("Config"));
        dialPadMenu.getPopup().getDisplayCases().add(new BreezeDisplayCase("Device"));
        dialPadMenu.getPopup().getDisplayCases().add(new BreezeDisplayCase("Misc"));

        dialPadMenu.getPopup().getDisplayCases().getFirst().getButtons().addAll(
                new BreezeButton("Select", SVGLibrary.getSVG(SVGLibrary.SELECT), true),
                new BreezeButton("Create", SVGLibrary.getSVG(SVGLibrary.CREATE), ColorLoader.BASIC_BLUE, true),
                new BreezeButton("Rename", SVGLibrary.getSVG(SVGLibrary.RENAME), true),
                new BreezeButton("Edit", SVGLibrary.getSVG(SVGLibrary.EDIT), true),
                new BreezeButton("Delete", SVGLibrary.getSVG(SVGLibrary.DELETE), ColorLoader.BASIC_RED, true)
        );


        BreezeComboBox<String> deviceList = new BreezeComboBox<>("Select Device");
        deviceList.setPrefWidth(175);
        deviceList.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(deviceList, Priority.ALWAYS);

        deviceList.addAll(new ArrayList<>(Arrays.asList("Piano", "Guitar", "Cello", "Flute", "Digital Drums", "Bass", "Violin")));
        BreezeButton exitButton = new BreezeButton("Exit", SVGLibrary.getSVG(SVGLibrary.EXIT), ColorLoader.BASIC_RED, true);
        exitButton.setOnAction(e -> System.exit(0));

        BreezeButton displaysButton = new BreezeButton("Display", SVGLibrary.getSVG(SVGLibrary.DISPLAY), true);
        displaysButton.setDisable(true);

        dialPadMenu.getPopup().getDisplayCases().get(1).getButtons().add(deviceList);
        dialPadMenu.getPopup().getDisplayCases().getLast().getButtons().addAll(
                new BreezeButton("Manual", SVGLibrary.getSVG(SVGLibrary.MANUAL_BOOK), true),
                displaysButton,
                new BreezeButton("About", SVGLibrary.getSVG(SVGLibrary.ABOUT), true),
                exitButton
        );

        BreezeComboBox<String> configComboBox = new BreezeComboBox<>("Choose Config");
        configComboBox.addAll(new ArrayList<>(Arrays.asList("ISO-CORE", "Tyr", "Blossom: The Seed of Life", "Aviassembly")));
        configComboBox.setPrefWidth(350);
        breezeBorderPane.setBreezeCenter(configComboBox, Pos.CENTER);

        sendButton.setOnAction(e -> {
            String selectedConfig = configComboBox.getValue();
            String selectedDevice = deviceList.getValue();
            System.out.println("[Selection]");
            System.out.printf(" > Device: %s\n", selectedDevice);
            System.out.printf(" > Config: %s\n", selectedConfig);
        });
    }
}
