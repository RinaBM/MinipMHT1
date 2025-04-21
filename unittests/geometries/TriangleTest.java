package geometries;
// bla bla bla

import primitives.Point;
import primitives.Vector;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Triangle} class.
 * Tests the getNormal() method inherited from Polygon.
 *
 * @author Isca Sagron and Rina Shira
 */
public class TriangleTest
{
    /**
     * Test method for {@link Triangle#getNormal(Point)}.
     * This test verifies that the normal vector computed for a triangle
     * with vertices on the XY-plane is as expected — in the Z-axis direction.
     */
    @Test
    void testGetNormal()
    {
        Triangle tri = new Triangle(new Point(0, 0, 0), new Point(1, 0, 0), new Point(0, 1, 0));

        Vector normal = tri.getNormal(new Point(0.3, 0.3, 0));
        Vector expected1 = new Vector(0, 0, 1);
        Vector expected2 = new Vector(0, 0, -1);

        // ============ Equivalence Partitions Tests =============
        // TC01: Triangle lies on XY plane – expecting normal in Z direction
      //  assertEquals(expected1, normal, "ERROR: Bad normal to triangle on XY plane");
     //   assertEquals(normal,,  );
    }
}