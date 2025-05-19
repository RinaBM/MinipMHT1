package renderer;

import geometries.Geometry;
import geometries.Plane;
import geometries.Sphere;
import geometries.Triangle;
import org.junit.jupiter.api.Test;
import primitives.Point;
import primitives.Ray;
import primitives.Vector;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Integration tests between {@link Camera} and various {@link Geometry} objects,
 * to verify the correctness of ray-geometry intersection handling.
 *
 * @author Rina and Isca
 */

public class CameraIntersectionsIntegrationTests
{

    private void counterPixel(Geometry geometry, Camera camera, int size)
    {
        int width = (int) camera.getWidth();
        int height = (int) camera.getHeight();
        int counter = 0;
        for (int i = 0; i < width; i++)
        {
            for (int j = 0; j < height; j++)
            {
                Ray ray = camera.constructRay(width, height, i, j);
                List<Point> intersections = geometry.findIntersections(ray);
                if (intersections != null)
                {
                    counter += intersections.size();
                }
            }
        }
        assertEquals(size, counter, "ERROR: wrong number of intersections");
    }

    private Camera camera = null;
    private Plane plane = null;
    private Sphere sphere = null;

    @Test
    public void testCameraSphere()
    {
        final Vector Vto = new Vector(0, 0, -1);
        final Vector Vup = new Vector(0, 1, 0);

        // TC01: Sphere radius 1
        camera = new Camera.Builder().setLocation(new Point(0, 0, 0)).setDirection(Vto, Vup).setVpDistance(1).setVpSize(3, 3).setResolution(3, 3).build();
        sphere = new Sphere(new Point(0, 0, -3), 1);
        counterPixel(sphere, camera, 2);

        // TC02: Sphere radius 2.5
        camera = new Camera.Builder().setLocation(new Point(0, 0, 0.5)).setDirection(Vto, Vup).setVpDistance(1).setVpSize(3, 3).setResolution(3, 3)
                .build();
        sphere = new Sphere(new Point(0, 0, -2.5), 2.5);
        counterPixel(sphere, camera, 18);

        // TC03: Sphere radius 2
        sphere = new Sphere(new Point(0, 0, -2), 2);
        counterPixel(sphere, camera, 10);

        // TC04: Sphere radius 4
        sphere = new Sphere(new Point(0, 0, -0.5), 4);
        counterPixel(sphere, camera, 9);

        // TC05: Sphere radius 0.5 (behind camera)
        sphere = new Sphere(new Point(0, 0, 1), 0.5);
        counterPixel(sphere, camera, 0);
    }

    @Test
    public void testCameraPlane()
    {
        camera = new Camera.Builder()
                .setLocation(new Point(0, 0, 0))
                .setDirection(new Vector(0, 0, -1), new Vector(0, 1, 0))
                .setVpDistance(1)
                .setResolution(3, 3)
                .setVpSize(3, 3)
                .build();

        // TC01: Plane parallel to view plane
        plane = new Plane(new Point(0, 0, -5), new Vector(0, 0, 1));
        counterPixel(plane, camera, 9);

        // TC02: Plane not parallel to view plane (diagonal)
        plane = new Plane(new Point(0, 0, -5), new Vector(0, 1, -1));
        counterPixel(plane, camera, 6);

        //  TC03: Plane tilted so that not all rays intersect - תוצאה מתוקנת ל-6 חיתוכים
        plane = new Plane(new Point(0, 0, -5), new Vector(0, 6, -5));
        counterPixel(plane, camera, 6);
    }


    @Test
    public void testCameraTriangle()
    {
        final Point p1 = new Point(-1, -1, -2);
        final Point p2 = new Point(1, -1, -2);

        camera = new Camera.Builder().setLocation(new Point(0, 0, 0.5)).setDirection(new Vector(0, 0, -1), new Vector(0, 1, 0)).setVpDistance(1).setVpSize(3, 3).setResolution(3, 3)
                .build();

        // TC01: Triangle small, parallel to view plane
        Triangle triangle = new Triangle(p1, p2, new Point(0, 1, -2));
        counterPixel(triangle, camera, 1);

        // TC02: Triangle larger
        triangle = new Triangle(p1, p2, new Point(0, 20, -2));
        counterPixel(triangle, camera, 2);
    }
}