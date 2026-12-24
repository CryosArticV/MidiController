package org.cryos.arctic.v;

import javafx.application.Application;
import org.apache.logging.log4j.LogManager;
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
        LogManager.getLogger(Launcher.class).info("");
        LogManager.getLogger(Launcher.class).info("[New Midi Logtime]");
        LogManager.getLogger(Launcher.class).info("Log Folder > {}", intelAPI.getLogFolder().toString());
        LogManager.getLogger(Launcher.class).info("Data Folder > {}", intelAPI.getDataFolder().toString());
        LogManager.getLogger(Launcher.class).info("Config Folder > {}", intelAPI.getSettingsFolder().toString());
        Application.launch(MainUI.class, args);
    }
}
