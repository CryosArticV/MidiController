package org.cryos.arctic.v.intel;

public class FileSystem2 {

    private final String APP_SETTINGS_FOLDER;
    private final String APP_DATA_FOLDER;
    private final String APP_LOG_FOLDER;

    public FileSystem2(IntelSystem.OperatingSystem operatingSystem) {
        APP_SETTINGS_FOLDER = getSettingsFolder();
        APP_DATA_FOLDER = getDataFolder();
        APP_LOG_FOLDER = getLogFolder();
    }

    public String getSettingsFolder() {
        return null;
    }

    public String getDataFolder() {
        return null;
    }

    public String getLogFolder() {
        return null;
    }

    static class FileManager {
        // code
    }
}
