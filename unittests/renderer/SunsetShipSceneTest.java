package renderer;

import geometries.*;
import lighting.*;
import org.junit.jupiter.api.Test;
import primitives.*;
import scene.Scene;

/**
 * Test to render a ship sailing at sunset with a realistic water surface and sky gradient.
 */
public class SunsetShipSceneTest {

    @Test
    void testShipInSunset() {
        Scene scene = new Scene("Sunset Ship Scene")
                .setBackground(new Color(255, 180, 140))
                .setAmbientLight(new AmbientLight(new Color(30, 20, 20)));

        // Water surface (Plane) with bright blue color for gradient simulation
        scene.geometries.add(
                new Plane(new Point(0, -60, 0), new Vector(0, 1, 0))
                        .setEmission(new Color(70, 120, 200))
                        .setMaterial(new Material().setKD(0.7).setKS(0.5).setShininess(100))
        );

        // Ship hull (upright triangle now)
        scene.geometries.add(
                new Triangle(
                        new Point(-20, -60, 0),
                        new Point(20, -60, 0),
                        new Point(0, -40, 30))
                        .setEmission(new Color(100, 50, 20))
                        .setMaterial(new Material().setKD(0.6).setKS(0.3).setShininess(30))
        );

        // Mast
        scene.geometries.add(
                new Triangle(
                        new Point(0, -40, 30),
                        new Point(-1.5, -10, 30),
                        new Point(1.5, -10, 30))
                        .setEmission(new Color(60, 40, 20))
                        .setMaterial(new Material().setKD(0.4).setKS(0.2).setShininess(20))
        );

        // Sail (adjusted positioning)
        scene.geometries.add(
                new Triangle(
                        new Point(0, -35, 30),
                        new Point(15, -15, 30),
                        new Point(0, -10, 30))
                        .setEmission(new Color(255, 255, 255))
                        .setMaterial(new Material().setKD(0.5).setKS(0.3).setShininess(30))
        );

        // Sun
        scene.geometries.add(
                new Sphere(new Point(120, 100, -150), 30)
                        .setEmission(new Color(255, 230, 120))
                        .setMaterial(new Material().setKD(1))
        );

        // Main sunset light (soft)
        scene.lights.add(
                new PointLight(new Color(1000, 700, 500), new Point(120, 100, -150))
                        .setKl(0.001).setKq(0.0001).setRadius(60)
        );

        // Side fill light
        scene.lights.add(
                new PointLight(new Color(100, 120, 180), new Point(60, 40, 40))
                        .setKl(0.001).setKq(0.0001).setRadius(0)
        );

        // Directional sunset light
        scene.lights.add(
                new DirectionalLight(new Color(120, 80, 70), new Vector(-1, -0.5, -0.5))
        );

        Camera camera = Camera.getBuilder()
                .setLocation(new Point(-30, 20, 250))
                .setDirection(new Point(0, 0, 0), new Vector(0, 1, 0))
                .setVpSize(160, 160).setVpDistance(250)
                .setResolution(1000, 1000)
                .build();

        camera.setRayTracer(new SimpleRayTracer(scene).setNumOfRays(121));

        camera.renderImage().writeToImage("sunsetShipScene");
    }
}
