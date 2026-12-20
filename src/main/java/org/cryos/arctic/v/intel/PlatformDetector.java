package org.cryos.arctic.v.intel;

import lombok.Getter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.nio.file.Path;
import java.nio.file.Paths;

public class PlatformDetector {

    private static final Logger LOGGER = LogManager.getLogger(PlatformDetector.class);
    @Getter
    private static OperatingSystem OSPLATFORM;
    @Getter
    private static Path PROJECTROOT;

    // todo: delete method once platform detector is no longer needed
    public static void detectPlatform() {

        OperatingSystem os = UserSystem.getInstance().getOs();

        String osName = System.getProperty("os.name");
        if (osName.toLowerCase().contains("win")) {
            OSPLATFORM = OperatingSystem.WINDOWS;
            PROJECTROOT = Paths.get(System.getenv("APPDATA")).resolve("FloatDataVisualizer").resolve(AppData.APP_RELEASE_VERSION.toString());
        } else if (osName.toLowerCase().contains("mac") || osName.toLowerCase().contains("darwin")) {
            OSPLATFORM = OperatingSystem.MACOS;
            PROJECTROOT = Paths.get(System.getProperty("user.home")).resolve("Library").resolve("Application Support").resolve("FloatDataVisualizer").resolve(AppInfo.RELEASE_VERSION);
        } else if (osName.toLowerCase().contains("linux")) {
            OSPLATFORM = OperatingSystem.LINUX;
            PROJECTROOT = Paths.get(System.getProperty("user.home")).resolve(".local").resolve("share").resolve("FloatDataVisualizer").resolve(AppInfo.RELEASE_VERSION);
        }
//
        LOGGER.info("OS: {}", OSPLATFORM);
        LOGGER.info("Project Root: {}", PROJECTROOT);

    }
}
