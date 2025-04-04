package unittests.primitives;

import primitives.Point;
import primitives.Vector;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for {@link primitives.Point} class
 * @authors Isca Sagron and Rina Shira
 */
class PointTest
{
    /**
     * First point for tests
     */
    private static final Point p1 = new Point(1, 2, 3);
    /**
     * Second point for tests
     */
    private static final Point p2 = new Point(2, 4, 6);
    /**
     * Third point for tests
     */
    private static final Point p3 = new Point(2, 4, 5);
    /**
     * Vector for tests
     */
    private static final Vector v1 = new Vector(1, 2, 3);
    public static final Vector ZERO = new Vector(0, 0, 0);
    /**
     * Delta value for accuracy when comparing the numbers of type 'double' in assertEquals
     */
    private static final double DELTA = 0.00001;

    /**
     * Test method for {@link primitives.Point#subtract(primitives.Point)}.
     */
    @org.junit.jupiter.api.Test
    void testSubtract()
    {
        // ============ Equivalence Partitions Tests ==============
        // TC01: subtracting (p1) - (p2) should return (v1)
        assertEquals(v1,p2.subtract(p1), "ERROR: subtract() gives wrong result");

        // =============== Boundary Values Tests ==================
        // TC01: subtracts point from itself, should throw an exception
        assertThrows(IllegalArgumentException.class, () -> p1.subtract(p1), "ERROR: subtract() for equal points should throw an exception");
    }

    /**
     * Test method for {@link primitives.Point#add(primitives.Vector)}.
     */
    @org.junit.jupiter.api.Test
    void testAdd()
    {
        // ============ Equivalence Partitions Tests ==============
        // TC01: adds vector v1 to p1, should return p2
        assertEquals( p2 ,p1.add(v1), "ERROR: Point + Vector gives wrong result");

        // =============== Boundary Values Tests ==================
        // TC01: adding the zero vector should throw an exception
        assertThrows(IllegalArgumentException.class, () -> p1.add(ZERO), "ERROR: add() with zero vector should throw an exception");
    }

    /**
     * Test method for {@link primitives.Point#distanceSquared(primitives.Point)}.
     */
    @org.junit.jupiter.api.Test
    void testDistanceSquared()
    {
        // ============ Equivalence Partitions Tests ==============
        // TC01: distance squared between p1 to p3, should return 9
        assertEquals(9, P1.distanceSquared(P3), DELTA,"ERROR: squared distance between points is wrong");

        // =============== Boundary Values Tests ==================
        // TC11: distanceSquared between identical points should return 0
        assertEquals(0,P1.distanceSquared(P1),DELTA,"ERROR: squared distance between points is wrong");
    }

    @org.junit.jupiter.api.Test
    void testDistance()
    {
        // ============ Equivalence Partitions Tests ==============
        // TC01: distance between p1 to p3, should return 3
        assertEquals(3, p1.distance(p3), DELTA, "ERROR: wrong distance result");

        // =============== Boundary Values Tests ==================
        // TC01: distance between the same point, should return 0
        assertEquals(0, p1.distance(p1), DELTA, "ERROR: distance between identical points should be 0");
    }
}








