package renderer;

import geometries.Geometries;
import geometries.Sphere;
import lighting.AmbientLight;
import lighting.PointLight;
import lighting.DirectionalLight;
import primitives.Color;
import primitives.Point;
import primitives.Vector;
import renderer.Camera;
import renderer.ImageWriter;
import renderer.SimpleRayTracer;
import scene.Scene;
import primitives.Material;
import primitives.Double3;
import geometries.Intersectable;

import java.util.ArrayList;
import java.util.List;

/**
 * BVH Performance test with 4 different configurations as required by MP2 instructions.
 * Uses the exact same parameters as the original working test, only changing quantity and BVH/MT settings.
 */
public class BVHPerformanceTest {

    private static Scene scene;
    private static List<Intersectable> spheres;

    /**
     * Creates the scene with more spheres using the exact same working parameters
     */
    private static void createScene() {
        scene = new Scene("BVH Performance Scene")
                .setBackground(new Color(200, 220, 240))
                .setAmbientLight(new AmbientLight(new Color(40, 40, 60)));

        // Create many more spheres - increased density for better BVH testing
        spheres = new ArrayList<>();
        for (int x = -45; x <= 45; x += 5) {
            for (int y = -45; y <= 45; y += 5) {
                for (int z = -45; z <= 45; z += 5) {
                    spheres.add(new Sphere(new Point(x, y, z), 2)
                            .setEmission(new Color(150 + x % 50, 200 - y % 50, 150 + z % 50))
                            .setMaterial(new Material().setKD(0.5).setKS(0.5).setShininess(30)));
                }
            }
        }

        // Add the exact same lights as the working original
        scene.lights.add(new PointLight(new Color(600, 500, 400), new Point(-60, 80, 50))
                .setKl(0.001).setKq(0.0001).setRadius(40));
        scene.lights.add(new DirectionalLight(new Color(60, 60, 80), new Vector(-0.5, -1, -0.2)));

        System.out.println("Created scene with " + spheres.size() + " spheres");
    }

    /**
     * Test 1: Feature deactivated; MT deactivated
     */
    @org.junit.jupiter.api.Test
    void testBVH_1_FeatureOff_MTOff() {
        if (scene == null) createScene();

        // Without BVH
        Geometries geosNoBVH = new Geometries();
        geosNoBVH.add(spheres.toArray(new Intersectable[0]));

        scene.setGeometries(geosNoBVH);

        Camera camera = Camera.getBuilder()
                .setLocation(new Point(0, 0, 200))
                .setDirection(new Point(0, 0, 0), new Vector(0, 1, 0))
                .setVpSize(200, 200)
                .setVpDistance(200)
                .setResolution(800, 800)
                .build();
              //  .setMultithreading(4); // MT not activated

        camera.setRayTracer(new SimpleRayTracer(scene).setNumOfRays(81));
        camera.setImageWriter(new ImageWriter(800, 800));

        long start = System.currentTimeMillis();
        camera.renderImage().writeToImage("BVH_1_FeatureOff_MTOff");
        long end = System.currentTimeMillis();

        System.out.println("Test 1 - Feature OFF, MT Off: " + (end - start) + " ms");
    }

    /**
     * Test 2: Feature deactivated; MT activated
     */
    @org.junit.jupiter.api.Test
    void testBVH_2_FeatureOff_MTOn() {
        if (scene == null) createScene();

        // Without BVH
        Geometries geosNoBVH = new Geometries();
        geosNoBVH.add(spheres.toArray(new Intersectable[0]));

        scene.setGeometries(geosNoBVH);

        Camera camera = Camera.getBuilder()
                .setLocation(new Point(0, 0, 200))
                .setDirection(new Point(0, 0, 0), new Vector(0, 1, 0))
                .setVpSize(200, 200)
                .setVpDistance(200)
                .setResolution(800, 800)
                .build()
                .setMultithreading(4); // MT activated

        camera.setRayTracer(new SimpleRayTracer(scene).setNumOfRays(81));
        camera.setImageWriter(new ImageWriter(800, 800));

        long start = System.currentTimeMillis();
        camera.renderImage().writeToImage("BVH_2_FeatureOff_MTOn");
        long end = System.currentTimeMillis();

        System.out.println("Test 2 - Feature OFF, MT ON: " + (end - start) + " ms");
    }

    /**
     * Test 3: Feature activated; MT deactivated
     */
    @org.junit.jupiter.api.Test
    void testBVH_3_FeatureOn_MTOff() {
        if (scene == null) createScene();

        // With BVH
        Geometries geosWithBVH = new Geometries();
        geosWithBVH.add(spheres.toArray(new Intersectable[0]));
        geosWithBVH.buildBVH(); // BVH activated

        scene.setGeometries(geosWithBVH);

        Camera camera = Camera.getBuilder()
                .setLocation(new Point(0, 0, 200))
                .setDirection(new Point(0, 0, 0), new Vector(0, 1, 0))
                .setVpSize(200, 200)
                .setVpDistance(200)
                .setResolution(800, 800)
                .build();
                 // MT not activated

        camera.setRayTracer(new SimpleRayTracer(scene).setNumOfRays(81));
        camera.setImageWriter(new ImageWriter(800, 800));

        long start = System.currentTimeMillis();
        camera.renderImage().writeToImage("BVH_3_FeatureOn_MTOff");
        long end = System.currentTimeMillis();

        System.out.println("Test 3 - Feature On, MT OFF: " + (end - start) + " ms");
    }

    /**
     * Test 4: Feature activated; MT activated
     */
    @org.junit.jupiter.api.Test
    void testBVH_4_FeatureOn_MTOn() {
        if (scene == null) createScene();

        // With BVH
        Geometries geosWithBVH = new Geometries();
        geosWithBVH.add(spheres.toArray(new Intersectable[0]));
        geosWithBVH.buildBVH(); // BVH activated

        scene.setGeometries(geosWithBVH);

        Camera camera = Camera.getBuilder()
                .setLocation(new Point(0, 0, 200))
                .setDirection(new Point(0, 0, 0), new Vector(0, 1, 0))
                .setVpSize(200, 200)
                .setVpDistance(200)
                .setResolution(800, 800)
                .build()
                .setMultithreading(4); // MT activated

        camera.setRayTracer(new SimpleRayTracer(scene).setNumOfRays(81));
        camera.setImageWriter(new ImageWriter(800, 800));

        long start = System.currentTimeMillis();
        camera.renderImage().writeToImage("BVH_4_FeatureOn_MTOn");
        long end = System.currentTimeMillis();

        System.out.println("Test 4 - Feature ON, MT ON: " + (end - start) + " ms");
    }
}