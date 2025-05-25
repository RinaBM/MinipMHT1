//package renderer;
//
//import org.junit.jupiter.api.Test;
//import geometries.*;
//import lighting.AmbientLight;
//import primitives.*;
//import scene.Scene;
//
//
//public class RenderTests {
//
//    public RenderTests() {}
//
//    private final Camera.Builder camera = Camera.getBuilder()
//            .setLocation(Point.ZERO)
//            .setDirection(new Point(0, 0, -1), Vector.AXIS_Y)
//            .setVpDistance(100)
//            .setVpSize(500, 500);
//
//    @Test
//    public void renderTwoColorTest() {
//        Scene scene = new Scene("Two color")
//                .setBackground(new Color(75, 127, 90)) // #ABCEE2 - צבע רקע
//                .setAmbientLight(new AmbientLight(new Color(255, 191, 191))); // #BF8351 - צבע צורות
//
//        scene.geometries.add(
//                new Sphere(new Point(0, 0, -100), 50d),
//                new Triangle(new Point(-100, 0, -100), new Point(0, 100, -100), new Point(-100, 100, -100)),
//                new Triangle(new Point(-100, 0, -100), new Point(0, -100, -100), new Point(-100, -100, -100)),
//                new Triangle(new Point(100, 0, -100), new Point(0, -100, -100), new Point(100, -100, -100))
//        );
//
//        Camera cam = camera
//                .setResolution(1000, 1000)
//                .build()
//                .setImageWriter(new ImageWriter(1000, 1000))
//                .setRayTracer(new SimpleRayTracer(scene));
//
//        cam.renderImage()
//                .printGrid(100, new Color(255, 255, 0)) // #EAEAEA - צבע גריד
//                .writeToImage("Two color render test");
//    }
//}
//


package renderer;

import static java.awt.Color.*;

import org.junit.jupiter.api.Test;

import geometries.Sphere;
import geometries.Triangle;
import lighting.AmbientLight;
import primitives.*;
import scene.Scene;

/**
 * Test rendering a basic image
 * @author Dan
 */
class RenderTests {
    /** Default constructor to satisfy JavaDoc generator */
    RenderTests() { /* to satisfy JavaDoc generator */ }

    /** Camera builder of the tests */
    private final Camera.Builder camera = Camera.getBuilder() //
            .setLocation(Point.ZERO).setDirection(new Point(0, 0, -1), Vector.AXIS_Y) //
            .setVpDistance(100) //
            .setVpSize(500, 500);

    /**
     * Produce a scene with basic 3D model and render it into a png image with a
     * grid
     */
    @Test
    void renderTwoColorTest() {
        Scene scene = new Scene("Two color").setBackground(new Color(75, 127, 90))
                .setAmbientLight(new AmbientLight(new Color(255, 191, 191)));
        scene.geometries //
                .add(// center
                        new Sphere(new Point(0, 0, -100), 50d),
                        // up left
                        new Triangle(new Point(-100, 0, -100), new Point(0, 100, -100), new Point(-100, 100, -100)),
                        // down left
                        new Triangle(new Point(-100, 0, -100), new Point(0, -100, -100), new Point(-100, -100, -100)),
                        // down right
                        new Triangle(new Point(100, 0, -100), new Point(0, -100, -100), new Point(100, -100, -100)));

        camera //
                .setRayTracer(scene, RayTracerType.SIMPLE) //
                .setResolution(1000, 1000) //
                .build() //
                .renderImage() //
                .printGrid(100, new Color(YELLOW)) //
                .writeToImage("Two color render test");
    }

    // For stage 6 - please disregard in stage 5
    /**
     * Produce a scene with basic 3D model - including individual lights of the
     * bodies and render it into a png image with a grid
     */
    @Test
    void renderMultiColorTest() {
        Scene scene = new Scene("Multi color").setAmbientLight(new AmbientLight(new Color(51, 51, 51)));
        scene.geometries //
                .add(// center
                        new Sphere(new Point(0, 0, -100), 50).setEmission(new Color(128, 128, 128)),
                        // up left
                        new Triangle(new Point(-100, 0, -100), new Point(0, 100, -100), new Point(-100, 100, -100)) //
                                .setEmission(new Color(GREEN)),
                        // down left
                        new Triangle(new Point(-100, 0, -100), new Point(0, -100, -100), new Point(-100, -100, -100)) //
                                .setEmission(new Color(RED)),
                        // down right
                        new Triangle(new Point(100, 0, -100), new Point(0, -100, -100), new Point(100, -100, -100)) //
                                .setEmission(new Color(BLUE)));

        camera //
                .setRayTracer(scene, RayTracerType.SIMPLE) //
                .setResolution(1000, 1000) //
                .build() //
                .renderImage() //
                .printGrid(100, new Color(WHITE)) //
                .writeToImage("color render test");
    }

    /** Test for XML based scene - for bonus */
    @Test
    void basicRenderXml() {
        Scene scene = new Scene("Using XML");
        // enter XML file name and parse from XML file into scene object instead of the
        // new Scene above,
        // Use the code you added in appropriate packages
        // ...
        // NB: unit tests is not the correct place to put XML parsing code

        camera //
                .setRayTracer(scene, RayTracerType.SIMPLE) //
                .setResolution(1000, 1000) //
                .build() //
                .renderImage() //
                .printGrid(100, new Color(YELLOW)) //
                .writeToImage("xml render test");
    }

    /** Test for JSON based scene - for bonus */
    @Test
    void basicRenderJson() {
        Scene scene = new Scene("Using Json");
        // enter XML file name and parse from JSON file into scene object instead of the
        // new Scene above,
        // Use the code you added in appropriate packages
        // ...
        // NB: unit tests is not the correct place to put XML parsing code

        camera //
                .setRayTracer(scene, RayTracerType.SIMPLE) //
                .setResolution(1000, 1000) //
                .build() //
                .renderImage() //
                .printGrid(100, new Color(YELLOW)) //
                .writeToImage("xml render test");
    }
}





