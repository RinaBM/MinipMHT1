package renderer;

import org.junit.jupiter.api.Test;
import geometries.*;
import lighting.AmbientLight;
import primitives.*;
import scene.Scene;

public class RenderTests {

    public RenderTests() { /* to satisfy JavaDoc generator */ }

    private final Camera.Builder camera = Camera.getBuilder()
            .setLocation(Point.ZERO)
            .setDirection(new Point(0, 0, -1), Vector.AXIS_Y)
            .setVpDistance(100)
            .setVpSize(500, 500);

    @Test
    public void renderTwoColorTest() {
        Scene scene = new Scene("Two color")
                .setBackground(new Color(75, 127, 90)) // #ABCEE2 - צבע רקע
                .setAmbientLight(new AmbientLight(new Color(255, 191, 191))); // #BF8351 - צבע צורות

        scene.geometries.add(
                new Sphere(new Point(0, 0, -100), 50d),
                new Triangle(new Point(-100, 0, -100), new Point(0, 100, -100), new Point(-100, 100, -100)),
                new Triangle(new Point(-100, 0, -100), new Point(0, -100, -100), new Point(-100, -100, -100)),
                new Triangle(new Point(100, 0, -100), new Point(0, -100, -100), new Point(100, -100, -100))
        );

        Camera cam = camera
                .setResolution(1000, 1000)
                .build()
                .setImageWriter(new ImageWriter(1000, 1000))
                .setRayTracer(new SimpleRayTracer(scene));

        cam.renderImage()
                .printGrid(100, new Color(255, 255, 0)) // #EAEAEA - צבע גריד
                .writeToImage("Two color render test");
    }
}







