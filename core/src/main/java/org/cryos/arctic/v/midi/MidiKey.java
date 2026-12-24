package org.cryos.arctic.v.midi;

import lombok.Builder;

@Builder
public record MidiKey(
        int key,
        int midiKey,
        boolean isTogglable,
        boolean isToggled,
        String action
) {
}
