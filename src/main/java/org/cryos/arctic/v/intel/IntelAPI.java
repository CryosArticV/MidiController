package org.cryos.arctic.v.intel;

import lombok.Getter;

public class IntelAPI {
    @Getter
    public static final IntelSystem INTEL_SYSTEM = new IntelSystem();
    @Getter
    private static final FileSystem2 FILE_SYSTEM_2 = new FileSystem2(INTEL_SYSTEM.getOPERATING_SYSTEM());
}
