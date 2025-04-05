package geometries;

import org.junit.jupiter.api.Test;
import primitives.Point;
import primitives.Vector;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Plane} class.
 * Tests the getNormal() method for various points on the plane.
 *
 * According to the mathematical model of a plane, the normal is the same
 * at every point on the plane.
 *
 * Test cases include checking the correctness of the normal vector and that it is normalized.
 *
 * @author Isca Sagron and Rina Shira
 */
public class PlaneTest {

    /**
     * Test method for {@link Plane#getNormal(Point)}.
     */
    @Test
    void testGetNormal() {
        // ============ Equivalence Partition Test =============
        Plane plane = new Plane(
                new Point(0, 0, 0),
                new Point(1, 0, 0),
                new Point(0, 1, 0));

        Vector normal = plane.getNormal(new Point(2, 3, 0));
        Vector expected = new Vector(0, 0, 1);

        assertEquals(expected, normal, "ERROR: getNormal() gives incorrect normal vector for Plane");

        // ============ Boundary Value Test ====================
        assertEquals(1.0, normal.length(), 0.00001, "ERROR: Normal vector is not normalized");
    }
}