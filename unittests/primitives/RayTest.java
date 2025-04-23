package primitives;

import org.junit.jupiter.api.Test;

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
}