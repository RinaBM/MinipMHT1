package renderer;

import geometries.*;
import lighting.*;
import org.junit.jupiter.api.Test;
import primitives.*;
import scene.Scene;

/**
 * Test class to render an aquarium-like scene with geometric fish
 * using spheres and triangles, and demonstrate soft shadows.
 */
public class AquariumSceneTest {

    /**
     * Creates a fish using a Sphere (body) and Triangles (fins + tail)
     */
    private void addFish(Scene scene, Point bodyCenter, Color bodyColor) {
        Geometry body = new Sphere(bodyCenter, 15)
                .setEmission(bodyColor)
                .setMaterial(new Material().setKD(0.5).setKS(0.3).setShininess(60));

        Geometry tail = new Triangle(
                bodyCenter.add(new Vector(-15, 0, 0)),
                bodyCenter.add(new Vector(-30, 8, -4)),
                bodyCenter.add(new Vector(-30, -8, 4))
        ).setEmission(bodyColor.reduce(2)).setMaterial(new Material().setKD(0.5));

        Geometry topFin = new Triangle(
                bodyCenter.add(new Vector(5, 15, 0)),
                bodyCenter.add(new Vector(0, 25, 5)),
                bodyCenter.add(new Vector(10, 25, -5))
        ).setEmission(bodyColor.reduce(3)).setMaterial(new Material().setKD(0.5));

        Geometry bottomFin = new Triangle(
                bodyCenter.add(new Vector(5, -15, 0)),
                bodyCenter.add(new Vector(0, -25, 5)),
                bodyCenter.add(new Vector(10, -25, -5))
        ).setEmission(bodyColor.reduce(3)).setMaterial(new Material().setKD(0.5));

        Geometry eye = new Sphere(bodyCenter.add(new Vector(8, 5, -7)), 2)
                .setEmission(new Color(10, 10, 10));

        scene.geometries.add(body, tail, topFin, bottomFin, eye);
    }

    @Test
    void testAquariumWithSoftShadow() {
        Scene scene = new Scene("Aquarium Soft Shadow Scene")
                .setBackground(new Color(100, 200, 255))
                .setAmbientLight(new AmbientLight(new Color(30, 30, 30)));

        // Floor
        scene.geometries.add(new Plane(new Point(0, -60, 0), new Vector(0, 1, 0))
                .setEmission(new Color(100, 80, 60))
                .setMaterial(new Material().setKD(0.6)));

        // Back wall
        scene.geometries.add(new Plane(new Point(0, 0, -150), new Vector(0, 0, 1))
                .setEmission(new Color(0, 100, 150))
                .setMaterial(new Material().setKD(0.5)));

        // Add 3 colorful fish
        addFish(scene, new Point(0, -20, -80), new Color(255, 140, 0)); // orange
        addFish(scene, new Point(-40, -25, -100), new Color(173, 216, 230)); // light blue
        addFish(scene, new Point(40, -15, -90), new Color(255, 105, 180)); // pink

        // Lighting - soft PointLight directly facing wall
        scene.lights.add(
                new PointLight(new Color(800, 600, 400), new Point(50, 200, 100))
                        .setKl(0.0005).setKq(0.00005).setRadius(50)
        );


        // Remove optional spot light (not necessary for soft shadows on back wall)

        // Directional fill light
        scene.lights.add(
                new DirectionalLight(new Color(100, 100, 150), new Vector(-1, -1, -1))
        );
        Camera camera = Camera.getBuilder()
                .setLocation(new Point(0, 0, 400))
                .setDirection(new Point(0, 0, 0), new Vector(0, 1, 0))
                .setVpSize(200, 200).setVpDistance(400)
                .setResolution(600, 600)
                .build(); // ← קודם בונים את המצלמה
        camera.setRayTracer(new SimpleRayTracer(scene).setNumOfRays(81));



        camera.renderImage().writeToImage("aquariumSoftShadow");
    }
}
