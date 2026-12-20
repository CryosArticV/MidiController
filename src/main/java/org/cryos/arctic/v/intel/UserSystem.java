package org.cryos.arctic.v.intel;

import lombok.Getter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class UserSystem {
    private static final Logger LOGGER = LogManager.getLogger(UserSystem.class);
    private static UserSystem userSystem;
    @Getter
    private final FileSystem fileSystem;
    @Getter
    private final OperatingSystem os;

    public UserSystem() {
        this.os = detectOS();
        fileSystem = new FileSystem(os);
    }

    public static UserSystem getInstance() {
        if (userSystem == null) userSystem = new UserSystem();
        return userSystem;
    }

    public OperatingSystem detectOS() {
        String osName = System.getProperty("os.name").toLowerCase();
        OperatingSystem os = OperatingSystem.OTHER;
        if (osName.contains("win")) {
            os = OperatingSystem.WINDOWS;
        } else if (osName.contains("mac")) {
            os = OperatingSystem.MACOS;
        } else if (osName.contains("nux")) {
            os = OperatingSystem.LINUX;
        }

        LOGGER.info("Operating System: {}", os);
        return os;
    }
}
