package primitives;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RayTest
{
    /**
     * Test method for {@link primitives.Ray#getPoint(double)}.
     */
    @Test
    void testGetPoint()
    {
        Ray ray = new Ray(new Point(1, 2, 3), new Vector(1, 0, 0));

        // ============ Equivalence Partitions Tests ==============
        // TC01: t > 0 (positive distance)
        assertEquals(new Point(3, 2, 3), ray.getPoint(2), "ERROR: getPoint() wrong for positive t");
        // TC02: t < 0 (negative distance)
        assertEquals(new Point(-1, 2, 3), ray.getPoint(-2), "ERROR: getPoint() wrong for negative t");


        // =============== Boundary Values Tests ==================
        // TC11: t == 0 (origin point)
        assertEquals(new Point(1, 2, 3), ray.getPoint(0), "ERROR: getPoint() wrong for t == 0");
    }
    @Test
    void testFindClosestPoint()
    {
        Ray ray = new Ray(new Point(0, 0, 0), new Vector(1, 0, 0));

        // ============ Equivalence Partitions Tests ==============

        // TC01: Closest point is in the middle of the list
        Point p1 = new Point(5, 0, 0);
        Point p2 = new Point(1, 0, 0); // closest
        Point p3 = new Point(10, 0, 0);
        List<Point> points = List.of(p1, p2, p3);
        assertEquals(p2, ray.findClosestPoint(points), "ERROR: Wrong closest point when middle point is closest");

        // =============== Boundary Values Tests ==================

        // TC11: The list is empty → expect null
        assertNull(ray.findClosestPoint(List.of()), "ERROR: Should return null for empty list");

        // TC12: Closest point is the first in the list
        points = List.of(p2, p1, p3);
        assertEquals(p2, ray.findClosestPoint(points), "ERROR: Wrong closest point when first point is closest");

        // TC13: Closest point is the last in the list
        points = List.of(p1, p3, p2);
        assertEquals(p2, ray.findClosestPoint(points), "ERROR: Wrong closest point when last point is closest");
    }
}
