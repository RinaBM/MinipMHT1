package geometries;
// bla bla bla

import primitives.Point;
import primitives.Vector;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link Sphere} class.
 * <p>
 * Tests the {@link Sphere#getNormal(Point)} method, which returns the normal vector
 * at a point on the surface of a sphere.
 * <p>
 * According to the mathematical model, the normal vector on a sphere at any point
 * is the vector from the center of the sphere to the given point, normalized.
 *
 * <p>Author: Isca Sagron and Rina Shira</p>
 */
public class SphereTest
{

    /**
     * Test method for {@link Sphere#getNormal(Point)}.
     * <p>
     * This test includes:
     * <ul>
     *     <li>Equivalence Partition Tests – points on the X, Y, and Z axes</li>
     * </ul>
     * Assumes the sphere is centered at (0,0,0) with radius 1.
     */
    @Test
    void testGetNormal()
    {
        Sphere sphere = new Sphere(new Point(0, 0, 0), 1);

        // ============ Equivalence Partition Tests =============

        // TC01: Point on the positive X-axis
        Point p1 = new Point(1, 0, 0);
        Vector expected1 = new Vector(1, 0, 0); // Expected normal from center to point
        assertEquals(expected1, sphere.getNormal(p1),
                "TC01: Bad normal to sphere at X-axis");

        // TC02: Point on the positive Y-axis
        Point p2 = new Point(0, 1, 0);
        Vector expected2 = new Vector(0, 1, 0); // Expected normal from center to point
        assertEquals(expected2, sphere.getNormal(p2),
                "TC02: Bad normal to sphere at Y-axis");

        // TC03: Point on the positive Z-axis
        Point p3 = new Point(0, 0, 1);
        Vector expected3 = new Vector(0, 0, 1); // Expected normal from center to point
        assertEquals(expected3, sphere.getNormal(p3),
                "TC03: Bad normal to sphere at Z-axis");
    }
}