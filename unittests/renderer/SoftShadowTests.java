package renderer;

import static java.awt.Color.BLUE;
import static java.awt.Color.RED;

import geometries.*;
import lighting.*;
import org.junit.jupiter.api.Test;
import primitives.*;
import scene.Scene;

/**
 * Tests for comparing hard and soft shadows using PointLight with radius.
 */
public class SoftShadowTests {

    /** Common geometry for the test */
    private final Intersectable sphere = new Sphere(new Point(0, 0, -100), 50)
            .setEmission(new Color(BLUE))
            .setMaterial(new Material().setKD(0.5).setKS(0.5).setShininess(30));

    private final Intersectable triangle = new Triangle(
            new Point(-60, -60, -120),
            new Point(-20, -60, -120),
            new Point(-40, -40, -100)
    ).setEmission(new Color(RED))
            .setMaterial(new Material().setKD(0.5).setKS(0.5).setShininess(30));

    /**
     * Render two images:
     * 1. With PointLight (radius = 0) – hard shadow.
     * 2. With same PointLight and radius > 0 – soft shadow.
     */
    @Test
    void testHardVsSoftShadow()
    {
        Scene scene = new Scene("Soft Shadow Scene")
                .setAmbientLight(new AmbientLight(new Color(30, 30, 30)))
                .setBackground(Color.BLACK);

        scene.geometries.add(sphere, triangle);

        // Light source
        PointLight pointLight = new PointLight(new Color(700, 400, 400), new Point(20, 20, 20))
                .setKl(0.0005).setKq(0.00001);
        scene.lights.add(pointLight);

        Camera cam = Camera.getBuilder()
                .setLocation(new Point(0, 0, 1000))
                .setDirection(Point.ZERO, Vector.AXIS_Y)
                .setVpSize(150, 150).setVpDistance(1000)
                .setRayTracer(scene, RayTracerType.SIMPLE)
                .setResolution(500, 500)
                .build();

// hard shadow
        cam.renderImage().writeToImage("shHard");

// soft shadow
        pointLight.setRadius(2.5);
        cam.renderImage().writeToImage("shSoft");
    }
    }
