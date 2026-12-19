package org.cryos.arctic.v.gui.loaders;

import javafx.scene.text.Font;
import lombok.Getter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.io.InputStream;

public class FontLibrary {
    private static final Logger logger = LogManager.getLogger(FontLibrary.class);
    private static final String FONT_PATH = "/org/cryos/arctic/v/font/JetBrains Mono/JetBrainsMono-ExtraBold.ttf";
//    private static final String FONT_PATH = "/org/cryos/arctic/v/font/Cascadia Mono/CascadiaMono-Bold.ttf";

    @Getter
    private static final Font headingFont1 = getFont(22);
    @Getter
    private static final Font paragraphFont1 = getFont(16);

    public static Font getFont(int fontSize) {
        Font font;
        try (InputStream fontStream = FontLibrary.class.getResourceAsStream(FONT_PATH)) {
            if (fontStream == null)
                throw new IOException("Cascadia Mono Font Unavailable to load.");

            font = Font.loadFont(fontStream, fontSize);
            if (font == null)
                throw new IOException("Cascadia Mono Font Unavailable to load.");
        } catch (IOException e) {
            font = Font.font("Monospace", fontSize);
            logger.warn("Loading Monospace Font...");
        }

        return font;
    }
}
