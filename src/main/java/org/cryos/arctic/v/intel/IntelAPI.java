package org.cryos.arctic.v.intel;

import lombok.Getter;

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
}
