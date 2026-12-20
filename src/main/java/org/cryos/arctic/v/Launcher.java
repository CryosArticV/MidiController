package org.cryos.arctic.v;

import javafx.application.Application;
import org.cryos.arctic.v.gui.MainUI;
import org.cryos.arctic.v.intel.IntelAPI;

/**
 * Hello world!
 *
 */
public class Launcher {
    static void main(String[] args) {
        IntelAPI intelAPI = IntelAPI.getInstance();
        System.setProperty("app.log.dir", intelAPI.getLogFolder().toString());
        Application.launch(MainUI.class, args);
    }
}
