package org.cryos.arctic.v.intel;

import lombok.Getter;
import org.apache.logging.log4j.LogManager;

import java.awt.*;

public class IntelSystem {

    @Getter
    private final OperatingSystem OPERATING_SYSTEM;

    public IntelSystem() {
        OPERATING_SYSTEM = detectPlatform();
    }

    public static OperatingSystem detectPlatform() {
        String osName = System.getProperty("os.name").toLowerCase();
        if (osName.contains("win")) return OperatingSystem.WINDOWS;
        else if (osName.contains("mac") || osName.contains("darwin")) return OperatingSystem.MACOS;
        else if (osName.contains("linux")) return OperatingSystem.LINUX;
        else return OperatingSystem.OTHER;
    }

    public static void displayDisplays() {
        if (GraphicsEnvironment.isHeadless()) {
            LogManager.getLogger(IntelSystem.class).warn("There are no displays");
            return;
        }

        GraphicsEnvironment env = GraphicsEnvironment.getLocalGraphicsEnvironment();
        for (GraphicsDevice device : env.getScreenDevices()) {
            GraphicsConfiguration config = device.getDefaultConfiguration();
            Rectangle bounds = config.getBounds();
            Insets insets = Toolkit.getDefaultToolkit().getScreenInsets(config);
            System.out.println(device.getIDstring()
                    + " x: " + (bounds.x + insets.left)
                    + " y: " + (bounds.y + insets.top)
                    + " w: " + (bounds.width - insets.left - insets.right)
                    + " h: " + (bounds.height - insets.top - insets.bottom)
            );
        }
    }

    enum OperatingSystem {
        WINDOWS, MACOS, LINUX, OTHER
    }
}
//            PROJECTROOT = Paths.get(System.getenv("APPDATA")).resolve("FloatDataVisualizer").resolve(AppData.APP_RELEASE_VERSION.toString());
//            PROJECTROOT = Paths.get(System.getProperty("user.home")).resolve("Library").resolve("Application Support").resolve("FloatDataVisualizer").resolve(AppInfo.RELEASE_VERSION);
//            PROJECTROOT = Paths.get(System.getProperty("user.home")).resolve(".local").resolve("share").resolve("FloatDataVisualizer").resolve(AppInfo.RELEASE_VERSION);
