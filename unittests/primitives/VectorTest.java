package unittests.primitives;

import primitives.Vector;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link primitives.Vector} class
 * @author Isca Sagron and Rina Shira
 */
class VectorTest
{
    Vector v1 = new Vector(1, 2, 3);
    Vector v2 = new Vector(4, -2, 0.5);
    private final static double DELTA = 0.000001;

    /**
     * Test method for {@link primitives.Vector#add(primitives.Vector)}.
     */
    @Test
    void testAdd()
    {
        // ============ Equivalence Partitions Tests ==============
        // TC01: adding two regular vectors [v1 + v2] ,should return [expected]
        Vector expected = new Vector(5, 0, 3.5);
        assertEquals(expected, v1.add(v2), "ERROR: Vector + Vector gives wrong result");

        // =============== Boundary Values Tests ==================
        // TC11: adding vectors that cancel each other → should throw an exception
        Vector v1_opposite = new Vector(-1, -2, -3);
        assertThrows(IllegalArgumentException.class, () -> v1.add(v1_opposite), "ERROR: add() resulting in zero vector should throw an exception");
    }

    /**
     * Test method for {@link primitives.Vector#subtract(primitives.Vector)}.
     */
    @Test
    void testSubtract()
    {
        // ============ Equivalence Partitions Tests ==============
        // TC01: subtracting [v1] from [v2], should return [expected]
        Vector expected = new Vector(3, -4, -2.5);
        assertEquals(expected, v2.subtract(v1), "ERROR: wrong result from vector subtraction");

        // =============== Boundary Values Tests ==================
        // TC11: subtracting vector from itself should throw an exception
        assertThrows(IllegalArgumentException.class, () -> v1.subtract(v1), "ERROR: subtracting a vector from itself should throw an exception (zero vector)");
    }


    /**
     * Test method for {@link primitives.Vector#scale(double)}.
     */
    @Test
    void testScale()
    {
        Vector expected = new Vector(2, 4, 6);
        // ============ Equivalence Partitions Tests ==============
        // TC01: scaling [v1] by 2, should return [expected]
        assertEquals(expected, v1.scale(2), "ERROR: scale() by 2 gives wrong result");

        // =============== Boundary Values Tests ==================
        // TC11: scaling by 0 should throw exception (zero vector is not allowed)
        assertThrows(IllegalArgumentException.class, () -> v1.scale(0), "ERROR: scale() by 0 should throw an exception (zero vector)");
    }


    /**
     * Test method for {@link primitives.Vector#dotProduct(primitives.Vector)}.
     */
    @Test
    void testDotProduct()
    {
        // ============ Equivalence Partitions Tests ==============
        // TC01: dot product of v1 and v2 ,should return 1.5
        assertEquals(1.5, v1.dotProduct(v2), DELTA, "ERROR: dotProduct() wrong value");

        Vector v3 = new Vector(0, 1, 0);
        Vector v4 = new Vector(1, 0, 0);
        // =============== Boundary Values Tests ==================
        // TC11: dot product of orthogonal vectors, should be 0
        assertEquals(0, v3.dotProduct(v4), DELTA, "ERROR: dotProduct() of orthogonal vectors is not 0");
    }

    /**
     * Test method for {@link primitives.Vector#crossProduct(primitives.Vector)}.
     */
    @Test
    void testCrossProduct()
    {
        Vector vr = v1.crossProduct(v2);

        // ============ Equivalence Partitions Tests ==============
        // TC01: result is orthogonal to both operands
        // Verify orthogonality
        assertEquals(0, vr.dotProduct(v1), DELTA, "ERROR: result is not orthogonal to first vector");
        assertEquals(0, vr.dotProduct(v2), DELTA, "ERROR: result is not orthogonal to second vector");

        // =============== Boundary Values Tests ==================
        // TC11: cross product of parallel vectors should throw
        Vector parallel = new Vector(2, 4, 6); // same direction as v1
        assertThrows(IllegalArgumentException.class, () -> v1.crossProduct(parallel), "ERROR: cross product of parallel vectors should throw an exception (zero vector)");
    }


    /**
     * Test method for {@link primitives.Vector#lengthSquared()}.
     */
    @Test
    void testLengthSquared()
    {
        // ============ Equivalence Partitions Tests ==============
        // TC01: lengthSquared of [v1], should return 14
        assertEquals(14, v1.lengthSquared(), DELTA, "ERROR: lengthSquared() gives wrong result");
    }


    @Test
    void length()
    {
        // ============ Equivalence Partitions Tests ==============
        //TC01: length of [v1], should return 3.7416573867739413
        assertEquals(3.7416573867739413, v1.length(), DELTA, "ERROR: length() wrong result");
    }

    /**
     * Test method for {@link primitives.Vector#normalize()}.
     */
    @Test
    void testNormalize()
    {
        Vector v = new Vector(0, 3, 4);
        Vector u = v.normalize();

        // ============ Equivalence Partitions Tests ==============
        // TC01: normalized vector should have length 1
        assertEquals(1, u.length(), DELTA, "ERROR: normalize() result is not of length 1");
        // TC02: normalized vector should be in the same direction as original
        // → cross product of v and u should be zero vector → throw exception
        assertThrows(IllegalArgumentException.class, () -> v.crossProduct(u), "ERROR: normalize() result not parallel to original");

        // =============== Boundary Values Tests ==================
        // TC11: normalizing a zero vector should throw exception
        assertThrows(IllegalArgumentException.class, () -> new Vector(0, 0, 0).normalize(), "ERROR: normalize() on zero vector should throw exception");
    }

}