package geometries;

import geometries.Sphere;
import primitives.Point;
import primitives.Vector;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Sphere class.
 * Tests the getNormal() method.
 *
 * @author Isca Sagron and Rina Shira
 */
public class SphereTest {

    /**
     * Test method for {@link geometries.Sphere#getNormal(Point)}.
     */
    @Test
    void testGetNormal() {
        Sphere sphere = new Sphere(new Point(0, 0, 0), 1);

        // TC01: Point on the positive X-axis
        Point p1 = new Point(1, 0, 0);
        Vector expected1 = new Vector(1, 0, 0);
        assertEquals(expected1, sphere.getNormal(p1), "ERROR: Bad normal to sphere at X-axis");

        // TC02: Point on the positive Y-axis
        Point p2 = new Point(0, 1, 0);
        Vector expected2 = new Vector(0, 1, 0);
        assertEquals(expected2, sphere.getNormal(p2), "ERROR: Bad normal to sphere at Y-axis");

        // TC03: Point on the positive Z-axis
        Point p3 = new Point(0, 0, 1);
        Vector expected3 = new Vector(0, 0, 1);
        assertEquals(expected3, sphere.getNormal(p3), "ERROR: Bad normal to sphere at Z-axis");
    }
}
