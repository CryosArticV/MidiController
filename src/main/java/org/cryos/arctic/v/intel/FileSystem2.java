package org.cryos.arctic.v.intel;

public class FileSystem2 {

    private final String APP_SETTINGS_FOLDER;
    private final String APP_DATA_FOLDER;
    private final String APP_LOG_FOLDER;

    private final String APP_FOLDER_NAME = AppData.APP_NAME;
    private final String APP_FOLDER_VERSION = AppData.APP_RELEASE_VERSION.toString();

    {
        System.out.printf("[%s v%s]\n", APP_FOLDER_NAME, APP_FOLDER_VERSION);
        System.out.printf("[%s Dev v%s]\n", APP_FOLDER_NAME, AppData.APP_DEVELOPER_VERSION);
    }

    public FileSystem2(IntelSystem.OperatingSystem operatingSystem) {
        APP_SETTINGS_FOLDER = getSettingsFolder(operatingSystem);
        APP_DATA_FOLDER = getDataFolder(operatingSystem);
        APP_LOG_FOLDER = getLogFolder(operatingSystem);
    }

    public String getSettingsFolder(IntelSystem.OperatingSystem operatingSystem) {
        return switch (operatingSystem) {
            case WINDOWS -> Path.of(System.getenv("APPDATA"), APP_FOLDER_NAME, APP_FOLDER_VERSION).toString();
            case LINUX -> SYSTEM_HOME.resolve("Library/Application Support")
                    .resolve(APP_FOLDER_NAME)
                    .resolve(APP_FOLDER_VERSION)
                    .toString();
            case MACOS -> SYSTEM_HOME.resolve(".config")
                    .resolve(APP_FOLDER_NAME.toLowerCase())
                    .resolve(APP_FOLDER_VERSION)
                    .toString();
            default -> null;
        };
    }

    public String getDataFolder(IntelSystem.OperatingSystem operatingSystem) {
        return null;
    }

    public String getLogFolder(IntelSystem.OperatingSystem operatingSystem) {
        return null;
    }

    static class FileManager {
        // code
    }
}
