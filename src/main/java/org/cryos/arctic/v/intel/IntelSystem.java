package org.cryos.arctic.v.intel;

public class IntelSystem {

    private final OperatingSystem OPERATING_SYSTEM;
    private final FileSystem2 fileSystem2;

    public IntelSystem() {
        OPERATING_SYSTEM = detectPlatform();
        APP_SETTINGS_FOLDER = FileSystem2.getSettingsFolder();
        APP_DATA_FOLDER = FileSystem2.getDataFolder();
        APP_LOG_FOLDER = FileSystem2.getLogFolder();
    }

    public static OperatingSystem detectPlatform() {

        OperatingSystem os;

        String osName = System.getProperty("os.name").toLowerCase();
        if (osName.contains("win")) {
            os = OperatingSystem.WINDOWS;
//            PROJECTROOT = Paths.get(System.getenv("APPDATA")).resolve("FloatDataVisualizer").resolve(AppData.APP_RELEASE_VERSION.toString());
        } else if (osName.contains("mac") || osName.contains("darwin")) {
            os = OperatingSystem.MACOS;
//            PROJECTROOT = Paths.get(System.getProperty("user.home")).resolve("Library").resolve("Application Support").resolve("FloatDataVisualizer").resolve(AppInfo.RELEASE_VERSION);
        } else if (osName.contains("linux")) {
            os = OperatingSystem.LINUX;
//            PROJECTROOT = Paths.get(System.getProperty("user.home")).resolve(".local").resolve("share").resolve("FloatDataVisualizer").resolve(AppInfo.RELEASE_VERSION);
        } else {
            os = OperatingSystem.OTHER;
        }
    }

    enum OperatingSystem {
        WINDOWS, MACOS, LINUX, OTHER
    }
}
