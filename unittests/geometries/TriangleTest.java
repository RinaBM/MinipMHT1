package geometries;

import geometries.Triangle;
import primitives.Point;
import primitives.Vector;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Triangle class.
 * Tests the getNormal() method inherited from Polygon.
 *
 * @author Isca Sagron and Rina Shira
 */
public class TriangleTest {

    /**
     * Test method for {@link geometries.Triangle#getNormal(Point)}.
     */
    @Test
    void testGetNormal() {
        Triangle tri = new Triangle(
                new Point(0, 0, 0),
                new Point(1, 0, 0),
                new Point(0, 1, 0)
        );

        Vector normal = tri.getNormal(new Point(0, 0, 0));
        Vector expected = new Vector(0, 0, 1);

        assertEquals(expected, normal, "Bad normal to triangle");
    }
}
