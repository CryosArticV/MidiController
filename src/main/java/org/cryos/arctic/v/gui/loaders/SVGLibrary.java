package org.cryos.arctic.v.gui.loaders;

import javafx.scene.shape.SVGPath;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilderFactory;
import java.io.InputStream;

public class SVGLibrary {
    private static final String EXIT_PATH = GlobalPath.ROOT_PATH + "/svg/sign/exit_1.svg";
    public static final SVGPath EXIT = getSVG(EXIT_PATH);

    public static SVGPath getSVG(String svgFilepath) {
        try (InputStream in = SVGLibrary.class.getResourceAsStream(svgFilepath)) {
            if (in == null) throw new Exception("SVG File not found");
            Document document = DocumentBuilderFactory.newInstance()
                    .newDocumentBuilder()
                    .parse(in);
            NodeList paths = document.getElementsByTagName("path");
            if (paths.getLength() == 0) throw new Exception("No path in SVG");
            SVGPath svgPath = new SVGPath();
            svgPath.setContent(((Element) paths.item(0)).getAttribute("d"));
            return svgPath;
        } catch (Exception e) {
            System.out.println("Error loading SVG File: " + svgFilepath);
            e.printStackTrace();
        }
        return null; // todo
    }
}
