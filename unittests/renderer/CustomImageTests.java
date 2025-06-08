package renderer;

import geometries.*;
import lighting.*;
import org.junit.jupiter.api.Test;
import primitives.*;
import scene.Scene;

/**
 * Custom image tests demonstrating transparency, reflection, and shadows
 * with multiple geometry types.
 *
 * @author Rina and Isca
 */
public class CustomImageTests {

    /**
     * Test creating a scene with four different geometry types:
     * - Reflective floor (Plane)
     * - Opaque red sphere
     * - Metallic blue triangle
     * - Transparent green cylinder
     *
     * This test demonstrates all the new effects: shadows, transparency, and reflection.
     */
    @Test
    void fourGeometriesWithEffects()
    {
        // Creating the scene with a dramatic background
        Scene scene = new Scene("Four Geometries with Effects")
                .setBackground(new Color(20, 30, 50))
                .setAmbientLight(new AmbientLight(new Color(15, 15, 20)));

        // Glossy floor - Plane with strong reflection
        Geometry floor = new Plane(new Point(0, -2.5, 0), new Vector(0, 1, 0))
                .setEmission(new Color(30, 30, 35))
                .setMaterial(new Material()
                        .setKD(0.2)
                        .setKS(0.8)
                        .setKR(0.7)  // Strong reflection
                        .setShininess(100));

        // Red opaque ball - Large Sphere
        Geometry redSphere = new Sphere(new Point(-1.5, 0, -2), 1.2)
                .setEmission(new Color(180, 50, 50))
                .setMaterial(new Material()
                        .setKD(0.7)
                        .setKS(0.3)
                        .setShininess(50));

        // Metallic Blue Triangle - Large and Shiny Triangle
        Geometry blueTriangle = new Triangle(
                new Point(2.5, 2, -1.5),
                new Point(1, -1.5, -1.5),
                new Point(4, -1.5, -1.5)
        )
                .setEmission(new Color(50, 80, 200))
                .setMaterial(new Material()
                        .setKD(0.2)
                        .setKS(0.6)
                        .setKR(0.8)  // Shiny metal
                        .setShininess(120));

        // Transparent green cylinder - Large Cylinder
        Geometry greenCylinder = new Cylinder(
                new Ray(new Point(0.5, -2.5, -3.5), new Vector(0, 1, 0)),
                0.7,
                4
        )
                .setEmission(new Color(50, 150, 50))
                .setMaterial(new Material()
                        .setKD(0.1)
                        .setKS(0.2)
                        .setKT(0.8)  // High transparency
                        .setShininess(300));

        // Adding all bodies to the scene
        scene.geometries.add(floor, redSphere, blueTriangle, greenCylinder);

        // Balanced lighting - just one strong light
        scene.lights.add(
                new SpotLight(new Color(400, 350, 300), new Point(2, 4, 1), new Vector(-1, -1, -1))
                        .setKl(0.0001)
                        .setKq(0.00001)
        );

        // Creating a camera with a dramatic angle
        Camera camera = Camera.getBuilder()
                .setLocation(new Point(-1, 2, 4))
                .setDirection(new Point(0.5, -0.5, -2), new Vector(0, 1, 0))
                .setVpDistance(2.5)
                .setVpSize(5, 5)
                .setResolution(500, 500)
                .build()
                .setRayTracer(new SimpleRayTracer(scene));

        camera.renderImage()
                .writeToImage("fourGeometriesWithEffects");
    }
}