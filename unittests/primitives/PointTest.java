package primitives;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for {@link primitives.Point} class
 * Tests the operations of Point including subtraction, addition, and distance.
 *
 * @author Isca Sagron and Rina Shira
 */
class PointTest {

    private static final Point p1 = new Point(1, 2, 3);
    private static final Point p2 = new Point(2, 4, 6);
    private static final Point p3 = new Point(2, 4, 5);
    private static final Vector v1 = new Vector(1, 2, 3);

    private static final double DELTA = 0.00001;

    /**
     * Test method for {@link primitives.Point#subtract(Point)}.
     */
    @Test
    void testSubtract() {
        // ============ Equivalence Partition Test =============
        assertEquals(v1, p2.subtract(p1), "ERROR: subtract() gives wrong result");

        // ============ Boundary Value Test ====================
        assertThrows(IllegalArgumentException.class,
                () -> p1.subtract(p1),
                "ERROR: subtract() for equal points should throw an exception");
    }

    /**
     * Test method for {@link primitives.Point#add(Vector)}.
     */
    @Test
    void testAdd() {
        // ============ Equivalence Partition Test =============
        assertEquals(p2, p1.add(v1), "ERROR: Point + Vector gives wrong result");
    }

    /**
     * Test method for {@link primitives.Point#distanceSquared(Point)}.
     */
    @Test
    void testDistanceSquared() {
        // ============ Equivalence Partition Test =============
        assertEquals(9, p1.distanceSquared(p3), DELTA,
                "ERROR: squared distance between points is wrong");

        // ============ Boundary Value Test ====================
        assertEquals(0, p1.distanceSquared(p1), DELTA,
                "ERROR: squared distance between a point and itself should be 0");
    }

    /**
     * Test method for {@link primitives.Point#distance(Point)}.
     */
    @Test
    void testDistance() {
        // ============ Equivalence Partition Test =============
        assertEquals(3, p1.distance(p3), DELTA,
                "ERROR: wrong distance result");

        // ============ Boundary Value Test ====================
        assertEquals(0, p1.distance(p1), DELTA,
                "ERROR: distance between identical points should be 0");
    }
}
