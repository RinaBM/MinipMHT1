package scene;

import lighting.AmbientLight;
import primitives.Color;
import primitives.Point;
import geometries.Geometries;
import geometries.Sphere;
import geometries.Triangle;
import primitives.Double3;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;


/**
 * SceneBuilder builds a Scene object from an XML file.
 */
public class SceneBuilder {

    /**
     * Loads a Scene object from an XML file path.
     *
     * @param path path to XML file (e.g., "src/test/resources/renderTestTwoColors.xml")
     * @return Scene object built from XML
     */
    public static Scene fromXML(String path) {
        Scene scene = new Scene("XML Scene");

        try {
            DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
            Document doc = builder.parse(path);
            doc.getDocumentElement().normalize();

            // background color
            String bgColorStr = doc.getDocumentElement().getAttribute("background-color");
            scene.setBackground(parseColor(bgColorStr));

            // ambient light
            NodeList ambLights = doc.getElementsByTagName("ambient-light");
            if (ambLights.getLength() > 0) {
                Element ambElem = (Element) ambLights.item(0);
                scene.setAmbientLight(new AmbientLight(parseColor(ambElem.getAttribute("color"))));
            }

            // geometries
            Geometries geometries = new Geometries();
            NodeList geoNodes = doc.getElementsByTagName("geometries");
            if (geoNodes.getLength() > 0) {
                Node geoNode = geoNodes.item(0);
                NodeList shapes = geoNode.getChildNodes();

                for (int i = 0; i < shapes.getLength(); i++) {
                    if (shapes.item(i).getNodeType() != Node.ELEMENT_NODE) continue;
                    Element e = (Element) shapes.item(i);
                    switch (e.getTagName()) {
                        case "sphere":
                            Point center = parsePoint(e.getAttribute("center"));
                            double radius = Double.parseDouble(e.getAttribute("radius"));
                            geometries.add(new Sphere(center, radius));
                            break;
                        case "triangle":
                            Point p0 = parsePoint(e.getAttribute("p0"));
                            Point p1 = parsePoint(e.getAttribute("p1"));
                            Point p2 = parsePoint(e.getAttribute("p2"));
                            geometries.add(new Triangle(p0, p1, p2));
                            break;
                    }
                }
            }

            scene.setGeometries(geometries);
        } catch (Exception e) {
            System.err.println("Error reading XML scene: " + e.getMessage());
        }

        return scene;
    }

    /**
     * Parses a color string like "255 255 255" into a Color object.
     */
    private static Color parseColor(String str) {
        String[] rgb = str.trim().split("\\s+");
        return new Color(
                Integer.parseInt(rgb[0]),
                Integer.parseInt(rgb[1]),
                Integer.parseInt(rgb[2])
        );
    }

    /**
     * Parses a point string like "1 2 3" into a Point object.
     */
    private static Point parsePoint(String str) {
        String[] xyz = str.trim().split("\\s+");
        return new Point(
                Double.parseDouble(xyz[0]),
                Double.parseDouble(xyz[1]),
                Double.parseDouble(xyz[2])
        );
    }
}
