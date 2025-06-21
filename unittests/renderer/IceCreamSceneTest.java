package renderer;

import geometries.*;
import lighting.*;
import org.junit.jupiter.api.Test;
import primitives.*;
import scene.Scene;

/**
 * A test that renders a 3D ice cream cone with colorful scoops and soft shadows.
 */
public class IceCreamSceneTest
{

    @Test
    void testIceCreamWithSoftShadows()
    {
        Scene scene = new Scene("Ice Cream Scene")
                .setBackground(new Color(220, 230, 240))
                .setAmbientLight(new AmbientLight(new Color(10, 10, 15)));

        // Floor (marble-like)
        scene.geometries.add(
                new Plane(new Point(0, -60, 0), new Vector(0, 1, 0))
                        .setEmission(new Color(200, 200, 200))
                        .setMaterial(new Material().setKD(0.6).setKS(0.4).setShininess(50))
        );

        // Cone part 1 - front triangle
        scene.geometries.add(
                new Triangle(
                        new Point(0, -58, 0),
                        new Point(-12, -18, 0),
                        new Point(12, -18, 0))
                        .setEmission(new Color(205, 133, 63))
                        .setMaterial(new Material().setKD(0.7).setKS(0.3).setShininess(25))
        );

        // Cone part 2 - right triangle
        scene.geometries.add(
                new Triangle(
                        new Point(0, -58, 0),
                        new Point(12, -18, 0),
                        new Point(0, -18, 15))
                        .setEmission(new Color(160, 100, 50))
                        .setMaterial(new Material().setKD(0.8).setKS(0.2).setShininess(20))
        );

        // Cone part 3 - left triangle
        scene.geometries.add(
                new Triangle(
                        new Point(0, -58, 0),
                        new Point(0, -18, 15),
                        new Point(-12, -18, 0))
                        .setEmission(new Color(180, 115, 55))
                        .setMaterial(new Material().setKD(0.8).setKS(0.2).setShininess(20))
        );

        // Scoop 1 - Strawberry
        scene.geometries.add(
                new Sphere(new Point(0, -12, 0), 14)
                        .setEmission(new Color(255, 160, 180))
                        .setMaterial(new Material().setKD(0.4).setKS(0.6).setShininess(80).setKT(0.0))
        );

        // Scoop 2 - Mint
        scene.geometries.add(
                new Sphere(new Point(-2, 5, -5), 12)
                        .setEmission(new Color(144, 238, 144))
                        .setMaterial(new Material().setKD(0.4).setKS(0.6).setShininess(80).setKT(0.0))
        );

        // Scoop 3 - Vanilla
        scene.geometries.add(
                new Sphere(new Point(2, 20, 2), 11)
                        .setEmission(new Color(255, 248, 220))
                        .setMaterial(new Material().setKD(0.4).setKS(0.6).setShininess(80).setKT(0.0))
        );

        // Cherry on top
        scene.geometries.add(
                new Sphere(new Point(2, 32, 2), 2.5)
                        .setEmission(new Color(220, 20, 60))
                        .setMaterial(new Material().setKD(0.5).setKS(0.8).setShininess(100))
        );

        // Main soft light source (left-side)
        scene.lights.add(
                new PointLight(new Color(500, 400, 300), new Point(-80, 90, 40))
                        .setKl(0.002).setKq(0.0001).setRadius(60) // soft shadow
        );

        // Secondary light (cool fill light, no shadow)
        scene.lights.add(
                new PointLight(new Color(150, 200, 220), new Point(60, 40, 40))
                        .setKl(0.001).setKq(0.0001).setRadius(0)
        );

        // Directional light (warm tone)
        scene.lights.add(
                new DirectionalLight(new Color(50, 40, 40), new Vector(0.5, -1, -0.3))
        );

        // Camera
        Camera camera = Camera.getBuilder()
                .setLocation(new Point(-30, 20, 250))
                .setDirection(new Point(0, 0, 0), new Vector(0, 1, 0))
                .setVpSize(160, 160).setVpDistance(250)
                .setResolution(1000, 1000)
                .build();

        // Enable soft shadows
        camera.setRayTracer(new SimpleRayTracer(scene).setNumOfRays(121));

        camera.renderImage().writeToImage("iceCreamSoftShadow");
    }



    @Test
    void testIceCreamWithSoftShadows1() {
        Scene scene = new Scene("Ice Cream Scene")
                .setBackground(new Color(220, 230, 240))
                .setAmbientLight(new AmbientLight(new Color(5, 5, 8)));

        // Floor (marble-like)
        scene.geometries.add(
                new Plane(new Point(0, -60, 0), new Vector(0, 1, 0))
                        .setEmission(new Color(180, 180, 185))
                        .setMaterial(new Material().setKD(0.6).setKS(0.4).setShininess(50))
        );

        // Cone part 1 - front triangle
        scene.geometries.add(
                new Triangle(
                        new Point(0, -58, 0),
                        new Point(-12, -18, 0),
                        new Point(12, -18, 0))
                        .setEmission(new Color(205, 133, 63))
                        .setMaterial(new Material().setKD(0.7).setKS(0.3).setShininess(25))
        );

        // Cone part 2 - right triangle
        scene.geometries.add(
                new Triangle(
                        new Point(0, -58, 0),
                        new Point(12, -18, 0),
                        new Point(0, -18, 15))
                        .setEmission(new Color(160, 100, 50))
                        .setMaterial(new Material().setKD(0.8).setKS(0.2).setShininess(20))
        );

        // Cone part 3 - left triangle
        scene.geometries.add(
                new Triangle(
                        new Point(0, -58, 0),
                        new Point(0, -18, 15),
                        new Point(-12, -18, 0))
                        .setEmission(new Color(180, 115, 55))
                        .setMaterial(new Material().setKD(0.8).setKS(0.2).setShininess(20))
        );

        // Scoop 1 - Strawberry
        scene.geometries.add(
                new Sphere(new Point(0, -12, 0), 14)
                        .setEmission(new Color(255, 160, 180))
                        .setMaterial(new Material().setKD(0.4).setKS(0.6).setShininess(80).setKT(0.0))
        );

        // Scoop 2 - Mint
        scene.geometries.add(
                new Sphere(new Point(-2, 5, -5), 12)
                        .setEmission(new Color(144, 238, 144))
                        .setMaterial(new Material().setKD(0.4).setKS(0.6).setShininess(80).setKT(0.0))
        );

        // Scoop 3 - Vanilla
        scene.geometries.add(
                new Sphere(new Point(2, 20, 2), 11)
                        .setEmission(new Color(255, 248, 220))
                        .setMaterial(new Material().setKD(0.4).setKS(0.6).setShininess(80).setKT(0.0))
        );

        // Cherry on top
        scene.geometries.add(
                new Sphere(new Point(2, 32, 2), 2.5)
                        .setEmission(new Color(220, 20, 60))
                        .setMaterial(new Material().setKD(0.5).setKS(0.8).setShininess(100))
        );

        // **מקור אור יחיד עם צל רך מקסימלי**
        scene.lights.add(
                new PointLight(new Color(600, 450, 350), new Point(-70, 90, 50))
                        .setKl(0.002).setKq(0.0001).setRadius(200) // רדיוס ענק לצל רך מקסימלי
        );

        // Directional light (אור מילוי חלש בלבד)
        scene.lights.add(
                new DirectionalLight(new Color(25, 20, 20), new Vector(0.5, -1, -0.3))
        );

        // Camera
        Camera camera = Camera.getBuilder()
                .setLocation(new Point(-30, 20, 250))
                .setDirection(new Point(0, 0, 0), new Vector(0, 1, 0))
                .setVpSize(160, 160).setVpDistance(250)
                .setResolution(1000, 1000)
                .build();

        // Enable maximum soft shadows - perfect for your project!
        camera.setRayTracer(new SimpleRayTracer(scene).setNumOfRays(400)); // מקסימום קרניים לצל הכי רך

        // **תיקון 2: שם התמונה "1"**
        camera.setMultithreading(4).renderImage().writeToImage("IceCreamWithSoftShadows1");
    }


}
