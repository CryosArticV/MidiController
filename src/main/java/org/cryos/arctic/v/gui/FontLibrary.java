package org.cryos.arctic.v.gui;

import javafx.scene.text.Font;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.io.InputStream;

public class FontLibrary {
    private static final Logger logger = LogManager.getLogger(FontLibrary.class);
    private static final String FONT_PATH = "com/cryos/arctic/fonts/";
    private static Font font;

    public static Font getFont(int fontSize) {
        Font font;
        try (InputStream fontStream = FontLibrary.class.getResourceAsStream(FONT_PATH)) {
            font = (fontStream != null) ? Font.loadFont(fontStream, fontSize) : null;
        } catch (IOException e) {
            font = null;
        }

        if (font == null) {
            logger.warn("Loading Monospace Font.");
            font = Font.font("Monospace", fontSize);
        }
        return font;
    }
}
