package geometries;

import org.junit.jupiter.api.Test;
import primitives.Point;
import primitives.Ray;
import primitives.Vector;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Triangle} class.
 * <p>
 * Includes tests for {@link Triangle#getNormal(Point)} and {@link Triangle#findIntersections(Ray)}.
 * </p>
 *
 * Author: Isca Sagron and Rina Shira
 */
public class TriangleTest {

    /**
     * Test method for {@link Triangle#getNormal(Point)}.
     * Verifies that the normal vector of a triangle on the XY-plane points along the Z-axis.
     */
    @Test
    void testGetNormal() {
        Triangle tri = new Triangle(
                new Point(0, 0, 0),
                new Point(1, 0, 0),
                new Point(0, 1, 0)
        );

        Vector normal = tri.getNormal(new Point(0.3, 0.3, 0));
        Vector expected1 = new Vector(0, 0, 1);
        Vector expected2 = new Vector(0, 0, -1);

        // ============ Equivalence Partition Test =============
        assertTrue(normal.equals(expected1) || normal.equals(expected2),
                "ERROR: getNormal() gives wrong direction");
    }

    /**
     * Test method for {@link Triangle#findIntersections(Ray)}.
     * <ul>
     *     <li><b>TC01:</b> Ray intersects inside the triangle</li>
     *     <li><b>TC02:</b> Ray intersects plane outside near edge</li>
     *     <li><b>TC03:</b> Ray intersects plane outside near vertex</li>
     *     <li><b>TC11:</b> Ray intersects on edge</li>
     *     <li><b>TC12:</b> Ray intersects on vertex</li>
     *     <li><b>TC13:</b> Ray intersects on edge extension</li>
     * </ul>
     */
    @Test
    void testFindIntersections() {
        Triangle triangle = new Triangle(
                new Point(0, 0, 1),
                new Point(2, 0, 1),
                new Point(1, 2, 1)
        );

        // ============ Equivalence Partition Tests =============

        // TC01: Ray intersects inside the triangle
        Ray ray1 = new Ray(new Point(1, 1, 0), new Vector(0, 0, 1));
        List<Point> result1 = triangle.findIntersections(ray1);
        assertNotNull(result1, "TC01: Expected intersection");
        assertEquals(1, result1.size(), "TC01: Expected one point");
        assertEquals(new Point(1, 1, 1), result1.get(0), "TC01: Wrong intersection point");

        // TC02: Ray intersects plane near edge (outside)
        Ray ray2 = new Ray(new Point(0.5, -0.5, 0), new Vector(0, 0, 1));
        assertNull(triangle.findIntersections(ray2), "TC02: Expected no intersection");

        // TC03: Ray intersects plane near vertex (outside)
        Ray ray3 = new Ray(new Point(-0.5, 0, 0), new Vector(0, 0, 1));
        assertNull(triangle.findIntersections(ray3), "TC03: Expected no intersection");

        // ============ Boundary Value Tests ====================

        // TC11: Ray intersects exactly on edge
        Ray ray4 = new Ray(new Point(1, 0, 0), new Vector(0, 0, 1));
        assertNull(triangle.findIntersections(ray4), "TC11: Expected no intersection – on edge");

        // TC12: Ray intersects exactly on vertex
        Ray ray5 = new Ray(new Point(0, 0, 0), new Vector(0, 0, 1));
        assertNull(triangle.findIntersections(ray5), "TC12: Expected no intersection – on vertex");

        // TC13: Ray intersects on edge extension
        Ray ray6 = new Ray(new Point(3, 0, 0), new Vector(0, 0, 1));
        assertNull(triangle.findIntersections(ray6), "TC13: Expected no intersection – on edge extension");
    }
}
