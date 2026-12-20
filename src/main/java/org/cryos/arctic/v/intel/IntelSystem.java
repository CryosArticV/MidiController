package org.cryos.arctic.v.intel;

import lombok.Getter;

public class IntelSystem {

    @Getter
    private final OperatingSystem OPERATING_SYSTEM;
    @Getter
    private final FileSystem2 fileSystem2;

    public IntelSystem() {
        OPERATING_SYSTEM = detectPlatform();
        fileSystem2 = new FileSystem2(OPERATING_SYSTEM);
    }

    public static OperatingSystem detectPlatform() {
        String osName = System.getProperty("os.name").toLowerCase();
        if (osName.contains("win")) return OperatingSystem.WINDOWS;
        else if (osName.contains("mac") || osName.contains("darwin")) return OperatingSystem.MACOS;
        else if (osName.contains("linux")) return OperatingSystem.LINUX;
        else return OperatingSystem.OTHER;
    }

    enum OperatingSystem {
        WINDOWS, MACOS, LINUX, OTHER
    }
}
//            PROJECTROOT = Paths.get(System.getenv("APPDATA")).resolve("FloatDataVisualizer").resolve(AppData.APP_RELEASE_VERSION.toString());
//            PROJECTROOT = Paths.get(System.getProperty("user.home")).resolve("Library").resolve("Application Support").resolve("FloatDataVisualizer").resolve(AppInfo.RELEASE_VERSION);
//            PROJECTROOT = Paths.get(System.getProperty("user.home")).resolve(".local").resolve("share").resolve("FloatDataVisualizer").resolve(AppInfo.RELEASE_VERSION);
