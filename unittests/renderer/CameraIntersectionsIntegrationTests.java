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
 * @author Rina Shira and Isca Sagron
 */

public class CameraIntersectionsIntegrationTests
{

    /**
     * Counts the number of intersections between the camera rays and a given geometry.
     *
     * @param geometry the geometry to test intersections against
     * @param camera   the camera through which rays are constructed
     * @param size     the expected number of intersection points
     */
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


    /**
     * The camera used to generate rays for intersection testing.
     */
    private Camera camera = null;

    /**
     * A plane used for additional intersection testing (optional).
     */
    private Plane plane = null;

    /**
     * A sphere used to test ray-sphere intersection scenarios.
     */
    private Sphere sphere = null;

    /**
     * Unit test for verifying the number of ray-sphere intersection points
     * from a camera through a 3x3 view plane, using different sphere configurations.
     * Each test case creates a camera and a sphere, and then checks how many
     * rays from the camera intersect with the sphere.
     * The expected number of intersection points is provided for validation.
     */
    @Test
    public void testCameraSphere()
    {
        final Vector Vto = new Vector(0, 0, -1);
        final Vector Vup = new Vector(0, 1, 0);

        // TC01: Sphere radius 1
        camera = new Camera.Builder().setLocation(new Point(0, 0, 0)).setDirection(Vto, Vup).setVpDistance(1).setVpSize(3, 3).build();
        sphere = new Sphere(new Point(0, 0, -3), 1);
        counterPixel(sphere, camera, 2);

        // TC02: Sphere radius 2.5
        camera = new Camera.Builder().setLocation(new Point(0, 0, 0.5)).setDirection(Vto, Vup).setVpDistance(1).setVpSize(3, 3).build();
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

    /**
     * Tests ray-plane intersections for various plane orientations relative to the view plane.
     */
    @Test
    public void testCameraPlane()
    {
        camera = new Camera.Builder().setLocation(new Point(0, 0, 0)).setDirection(new Vector(0, 0, -1), new Vector(0, 1, 0)).setVpDistance(1).setVpSize(3, 3).build();

        // TC01: Plane parallel to view plane
        plane = new Plane(new Point(1, 1, -5), new Vector(0, 0, 1));
        counterPixel(plane, camera, 9);

        // TC02: Plane not parallel to view plane (diagonal)
        plane = new Plane(new Point(1, 1, -5), new Vector(0, 1, -5));
        counterPixel(plane, camera, 9);

        // TC03: Plane tilted such that not all rays intersect
        plane = new Plane(new Point(0, 0, -5), new Vector(0, 6, -5));
        counterPixel(plane, camera, 6);
    }

    /**
     * Tests ray-triangle intersections for triangles in different orientations and positions.
     */
    @Test
    public void testCameraTriangle()
    {
        final Point p1 = new Point(-1, -1, -2);
        final Point p2 = new Point(1, -1, -2);

        camera = new Camera.Builder().setLocation(new Point(0, 0, 0.5)).setDirection(new Vector(0, 0, -1), new Vector(0, 1, 0)).setVpDistance(1).setVpSize(3, 3).build();

        // TC01: Triangle parallel to view plane
        Triangle triangle = new Triangle(p1, p2, new Point(0, 1, -2));
        counterPixel(triangle, camera, 1);

        // TC02: Triangle not parallel to view plane
        triangle = new Triangle(p1, p2, new Point(0, 20, -2));
        counterPixel(triangle, camera, 2);
    }
}