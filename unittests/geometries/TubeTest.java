package geometries;

import org.junit.jupiter.api.Test;
import primitives.Point;
import primitives.Ray;
import primitives.Vector;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Tube} class.
 * Tests the getNormal() method on a point on the surface of the tube.
 *
 * According to the mathematical model, the normal vector at a point on the tube
 * is perpendicular to the axis and goes from the axis to the point.
 *
 * @author Isca Sagron and Rina Shira
 */
public class TubeTest {

    /**
     * Test method for {@link Tube#getNormal(Point)}.
     */
    @Test
    void testGetNormal() {
        // ============ Equivalence Partition Test =============
        Ray axisRay = new Ray(new Point(0, 0, 0), new Vector(0, 0, 1));
        Tube tube = new Tube(axisRay, 1);

        Point p = new Point(1, 0, 5); // point on the tube surface (perpendicular to axis)
        Vector expected = new Vector(1, 0, 0);

        Vector normal = tube.getNormal(p);

        assertEquals(expected, normal, "ERROR: getNormal() gives incorrect normal vector for Tube");

        // ============ Boundary Value Test ====================
        assertEquals(1.0, normal.length(), 0.00001, "ERROR: Normal vector is not normalized");
    }
}