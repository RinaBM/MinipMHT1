package geometries;
// bla bla bla

import org.junit.jupiter.api.Test;
import primitives.Point;
import primitives.Ray;
import primitives.Vector;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Cylinder} class.
 * Tests the getNormal() method for various locations: side, bottom base, and top base.
 * This class assumes that the point is on the surface of the cylinder,
 * as defined in the exercise requirements.
 *
 * @author Isca Sagron and Rina Shira
 */
public class CylinderTest
{

    /**
     * Test method for {@link Cylinder#getNormal(Point)}.
     */
    @Test
    void testGetNormal()
    {
        Ray axisRay = new Ray(new Point(0, 0, 0), new Vector(0, 0, 1));
        Cylinder cylinder = new Cylinder(axisRay, 1, 5);

        // ============ Equivalence Partition Test =============
        // TC01: point on the side surface
        Point p1 = new Point(1, 0, 2);
        Vector expected1 = new Vector(1, 0, 0);
        assertEquals(expected1, cylinder.getNormal(p1), "ERROR: Bad normal on the side surface");

        // ============ Boundary Value Tests ====================
        // TC02: point on the bottom base
        Point p2 = new Point(0.5, 0, 0);
        Vector expected2 = new Vector(0, 0, -1);
        assertEquals(expected2, cylinder.getNormal(p2), "ERROR: Bad normal on the bottom base");

        // TC03: point on the top base
        Point p3 = new Point(0.5, 0, 5);
        Vector expected3 = new Vector(0, 0, 1);
        assertEquals(expected3, cylinder.getNormal(p3), "ERROR: Bad normal on the top base");
    }
}