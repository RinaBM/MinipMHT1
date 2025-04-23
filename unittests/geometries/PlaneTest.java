package geometries;

import org.junit.jupiter.api.Test;
import primitives.Point;
import primitives.Ray;
import primitives.Vector;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Plane} class.
 * Tests the getNormal() method for various points on the plane.
 * According to the mathematical model of a plane, the normal is the same
 * at every point on the plane.
 * Test cases include checking the correctness of the normal vector and that it is normalized.
 * Also includes unit tests for {@link Plane#findIntersections(Ray)}.
 * These cover equivalence partitions and boundary values of ray-plane intersections.
 * Author: Isca Sagron and Rina Shira
 */
public class PlaneTest {

    /**
     * Test method for {@link Plane#getNormal(Point)}.
     */
    @Test
    void testGetNormal() {
        Plane plane = new Plane(new Point(0, 0, 0), new Point(1, 0, 0), new Point(0, 1, 0));
        Vector normal = plane.getNormal(new Point(2, 3, 0));
        Vector expected = new Vector(0, 0, 1);

        // ============ Equivalence Partition Test =============
        // TC01: Point on the plane – checks if the normal is correct.
        assertEquals(expected, normal, "ERROR: getNormal() gives incorrect normal vector for Plane");

        // ============ Boundary Value Test ====================
        // TC11: Checks that the returned normal vector is normalized (length is 1).
        assertEquals(1.0, normal.length(), 0.00001, "ERROR: Normal vector is not normalized");
    }

    /**
     * Test method for {@link Plane#findIntersections(Ray)}.
     */
    @Test
    void testFindIntersections()
    {
        Plane plane = new Plane(
                new Point(0, 0, 1),
                new Point(1, 0, 1),
                new Point(0, 1, 1)
        );

        // ============ Equivalence Partition Tests =============

        // TC01: Ray intersects the plane
        Ray ray1 = new Ray(new Point(0, 0, 0), new Vector(0, 0, 1));
        List<Point> result1 = plane.findIntersections(ray1);
        assertNotNull(result1, "TC01: Expected intersection point");
        assertEquals(1, result1.size(), "TC01: Expected one point");
        assertEquals(new Point(0, 0, 1), result1.get(0), "TC01: Wrong intersection point");

        // TC02: Ray does not intersect the plane (opposite direction)
        Ray ray2 = new Ray(new Point(0, 0, 2), new Vector(0, 0, 1));
        assertNull(plane.findIntersections(ray2), "TC02: Expected no intersection");

        // ============ Boundary Value Tests ====================

        // TC03: Ray is parallel and included in the plane
        Ray ray3 = new Ray(new Point(0, 0, 1), new Vector(1, 0, 0));
        assertNull(plane.findIntersections(ray3), "TC03: Expected no intersection – ray lies in the plane");

        // TC04: Ray is parallel and not included in the plane
        Ray ray4 = new Ray(new Point(0, 0, 2), new Vector(1, 0, 0));
        assertNull(plane.findIntersections(ray4), "TC04: Expected no intersection – parallel outside the plane");

        // TC05: Ray is orthogonal and starts before the plane
        Ray ray5 = new Ray(new Point(0, 0, 0), new Vector(0, 0, 1));
        List<Point> result5 = plane.findIntersections(ray5);
        assertNotNull(result5, "TC05: Expected intersection point");
        assertEquals(1, result5.size(), "TC05: Expected one point");
        assertEquals(new Point(0, 0, 1), result5.get(0), "TC05: Wrong intersection point");

        // TC06: Ray is orthogonal and starts in the plane
        Ray ray6 = new Ray(new Point(0, 0, 1), new Vector(0, 0, 1));
        assertNull(plane.findIntersections(ray6), "TC06: Expected no intersection – starts in the plane");

        // TC07: Ray is orthogonal and starts after the plane
        Ray ray7 = new Ray(new Point(0, 0, 2), new Vector(0, 0, 1));
        assertNull(plane.findIntersections(ray7), "TC07: Expected no intersection – starts after the plane");

        // TC08: Ray is neither orthogonal nor parallel and starts in the plane
        Ray ray8 = new Ray(new Point(0, 0, 1), new Vector(1, 1, 1));
        assertNull(plane.findIntersections(ray8), "TC08: Expected no intersection – starts in the plane");

        // TC09: Ray starts at the plane’s reference point Q
        Ray ray9 = new Ray(new Point(0, 0, 1), new Vector(0, 1, 1));
        assertNull(plane.findIntersections(ray9), "TC09: Expected no intersection – starts at Q");
    }
}
