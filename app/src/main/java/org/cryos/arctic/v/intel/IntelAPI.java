package org.cryos.arctic.v.intel;

import java.io.IOException;
import java.nio.file.Path;

public class IntelAPI {
    private static IntelAPI intelAPI;
    private final IntelSystem INTEL_SYSTEM;
    private final FileSystem2 FILE_SYSTEM_2;

    public IntelAPI() {
        INTEL_SYSTEM = new IntelSystem();
        FILE_SYSTEM_2 = new FileSystem2(INTEL_SYSTEM.getOPERATING_SYSTEM());
    }

    public static IntelAPI getInstance() {
        if (intelAPI == null) intelAPI = new IntelAPI();
        return intelAPI;
    }

    public Path getLogFolder() {
        return FILE_SYSTEM_2.getAPP_LOG_FOLDER();
    }

    public Path getSettingsFolder() {
        return FILE_SYSTEM_2.getAPP_SETTINGS_FOLDER();
    }

    public Path getDataFolder() {
        return FILE_SYSTEM_2.getAPP_DATA_FOLDER();
    }

    public void generateSystemFolders() throws IOException {
        FILE_SYSTEM_2.generateSystemFolders();
    }
}
