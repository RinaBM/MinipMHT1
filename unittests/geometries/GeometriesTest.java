package unittests.geometries;

import geometries.*;
import org.junit.jupiter.api.Test;
import primitives.Point;
import primitives.Ray;
import primitives.Vector;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Geometries#findIntersections(Ray)}.
 * <p>
 * This class tests a collection of geometric shapes using the Composite Design Pattern.
 * Each test verifies correct behavior of intersection detection for multiple scenarios.
 * </p>
 */
public class GeometriesTest {

    /**
     * Test method for {@link Geometries#findIntersections(Ray)}.
     * <ul>
     *     <li><b>TC01:</b> Empty collection – expect null</li>
     *     <li><b>TC02:</b> No shape is intersected – expect null</li>
     *     <li><b>TC03:</b> Only one shape is intersected – expect 2 points</li>
     *     <li><b>TC04:</b> Some shapes are intersected – expect 3 points</li>
     *     <li><b>TC05:</b> All shapes are intersected – expect 4 or more points</li>
     * </ul>
     */
    @Test
    void testFindIntersections() {
        Ray ray;

        // ============ TC01: Empty collection =============
        Geometries empty = new Geometries();
        ray = new Ray(new Point(0, 0, 0), new Vector(1, 0, 0));
        assertNull(empty.findIntersections(ray), "TC01: Expected null for empty geometries");

        // ============ TC02: No shapes intersected =============
        Geometries g1 = new Geometries(
                new Sphere(new Point(5, 0, 0), 1),
                new Plane(new Point(0, 0, 3), new Point(1, 0, 3), new Point(0, 1, 3)),
                new Triangle(new Point(3, 3, 1), new Point(5, 3, 1), new Point(4, 5, 1))
        );
        ray = new Ray(new Point(0, 0, 0), new Vector(0, -1, 0));
        assertNull(g1.findIntersections(ray), "TC02: Expected null when no shape is intersected");

        // ============ TC03: Only one shape intersected (Sphere) =============
        Geometries g2 = new Geometries(
                new Sphere(new Point(1, 0, 0), 1),
                new Plane(new Point(0, 0, 3), new Point(1, 0, 3), new Point(0, 1, 3))
        );
        ray = new Ray(new Point(-1, 0, 0), new Vector(1, 0, 0));
        List<Point> result = g2.findIntersections(ray);
        assertNotNull(result, "TC03: Expected intersections");
        assertEquals(2, result.size(), "TC03: Expected 2 points from sphere only");

        // ============ TC04: Some shapes intersected (Sphere + Plane) =============
        Geometries g3 = new Geometries(
                new Sphere(new Point(1, 0, 0), 1),
                new Plane(new Point(0, 0, 1), new Point(1, 0, 1), new Point(0, 1, 1)),
                new Triangle(new Point(3, 3, 1), new Point(5, 3, 1), new Point(4, 5, 1))
        );
        ray = new Ray(new Point(0.5, 0, -1), new Vector(0, 0, 1));
        result = g3.findIntersections(ray);
        assertNotNull(result, "TC04: Expected some intersections");
        assertEquals(3, result.size(), "TC04: Expected 3 points (2 from Sphere + 1 from Plane)");

        // ============ TC05: All shapes intersected =============
        Geometries g4 = new Geometries(
                new Sphere(new Point(0, 0, 2), 1),
                new Plane(new Point(0, 0, 3), new Point(1, 0, 3), new Point(0, 1, 3)),
                new Triangle(
                        new Point(-1, -1, 4),
                        new Point(1, -1, 4),
                        new Point(0, 1, 4)
                ) // ✅ מתוקן – קרן פוגעת במשולש!
        );
        ray = new Ray(new Point(0, 0, 0), new Vector(0, 0, 1));
        result = g4.findIntersections(ray);
        assertNotNull(result, "TC05: Expected all intersections");
        assertTrue(result.size() >= 4, "TC05: Expected 4 or more points from all shapes");
    }
}
