package primitives;

import static org.junit.jupiter.api.Assertions.*;

class PointTest {

    @org.junit.jupiter.api.Test
    void testSubtract() {
    }

    @org.junit.jupiter.api.Test
    void testAdd() {
    }

    @org.junit.jupiter.api.Test
    void testDistanceSquared()
    {
        Point  P1          = new Point(1, 2, 3);
        Point  P3          = new Point(2, 4, 5);

        assertEquals(9, P1.distanceSquared(P3), 0.00001,"ERROR: squared distance between points is wrong");
        assertEquals(0,P1.distanceSquared(P1),0.00001,"ERROR: squared distance between points is wrong"));
    }

    @org.junit.jupiter.api.Test
    void testDistance() {
    }

    @org.junit.jupiter.api.Test
    void testTestToString() {
    }

    @org.junit.jupiter.api.Test
    void testTestEquals() {
    }
}