package geometries;
// bla bla bla

import org.junit.jupiter.api.Test;
import primitives.Point;
import primitives.Ray;
import primitives.Vector;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Tube} class.
 * <p>
 * Tests the {@link Tube#getNormal(Point)} method, which returns the normal
 * vector from the axis of the tube to a given point on its surface.
 * <p>
 * According to the mathematical model, the normal vector at a point on the tube
 * is perpendicular to the axis and points outward from the surface.
 *
 * <p>Author: Isca Sagron and Rina Shira</p>
 */
public class TubeTest
{

    /**
     * Test method for {@link Tube#getNormal(Point)}.
     * <p>
     * This test includes:
     * <ul>
     *     <li>Equivalence Partition Test – point on the curved surface</li>
     *     <li>Boundary Value Test – check normalization</li>
     * </ul>
     */
    @Test
    void testGetNormal()
    {

        Ray axisRay = new Ray(new Point(0, 0, 0), new Vector(0, 0, 1));
        Tube tube = new Tube(axisRay, 1);
        Point p = new Point(1, 0, 5); // point on the tube surface (1 unit from axis)
        Vector expected = new Vector(1, 0, 0); // expected normal is horizontal to x-axis
        Vector normal = tube.getNormal(p); // actual normal from the method

        // ============ Equivalence Partition Test =============
        // TC01: Point lies on the side surface of the tube
        assertEquals(expected, normal, "ERROR: getNormal() gives incorrect normal vector for Tube");

        // =============== Boundary Value Test =================
        // TC02: Check that the returned normal vector is of unit length
        assertEquals(1.0, normal.length(), 0.00001, "ERROR: Normal vector is not normalized");
    }
}