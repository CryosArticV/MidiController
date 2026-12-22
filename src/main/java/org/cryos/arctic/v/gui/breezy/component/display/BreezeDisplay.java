package org.cryos.arctic.v.gui.breezy.component.display;

public record BreezeDisplay(double minX, double minY, double width, double height) {
    @Override
    public String toString() {
        return String.format(
                "x: %s, y: %s, w: %s, h: %s",
                minX, minY, width, height
        );
    }
}
