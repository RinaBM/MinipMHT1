package geometries;
import org.junit.jupiter.api.Test;
import primitives.Point;
import primitives.Ray;
import primitives.Vector;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Sphere#findIntersections(Ray)}.
 */
class SphereTests
{

    Sphere sphere = new Sphere(new Point(1, 0, 0), 1);

    // ============ Equivalence Partitions Tests ==============

    /** TC01: Ray is outside the sphere – no intersection */
    @Test
    void test_TC01_outside() {
        Ray ray = new Ray(new Point(-1, 0, 2), new Vector(1, 0, 0));
        assertNull(sphere.findIntersections(ray));
    }

    /** TC02: Ray starts before the sphere and goes through it – 2 points */
    @Test
    void test_TC02_entersAndExits()
    {
        Ray ray = new Ray(new Point(-1, 0, 0), new Vector(1, 0, 0));
        List<Point> expected = List.of(new Point(0, 0, 0), new Point(2, 0, 0));
        List<Point> result = sphere.findIntersections(ray);
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(expected, result);
    }

    /** TC03: Ray starts inside the sphere – 1 point */
    @Test
    void test_TC03_inside() {
        Ray ray = new Ray(new Point(1, 0.5, 0), new Vector(1, 0, 0));
        List<Point> result = sphere.findIntersections(ray);
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(new Point(1 + Math.sqrt(0.75), 0.5, 0), result.get(0));
    }

    /** TC04: Ray starts after the sphere – no intersection */
    @Test
    void test_TC04_after()
    {
        Ray ray = new Ray(new Point(3, 0, 0), new Vector(1, 0, 0));
        assertNull(sphere.findIntersections(ray));
    }

    // =============== Boundary Values Tests ==================

    /** TC11: Ray starts at sphere and goes inside – 1 point */
    @Test
    void test_TC11_fromSurfaceInward()
    {
        Ray ray = new Ray(new Point(0, 0, 0), new Vector(1, 0, 0));
        List<Point> result = sphere.findIntersections(ray);
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(new Point(2, 0, 0), result.get(0));
    }

    /** TC12: Ray starts at sphere and goes outside – no intersection */
    @Test
    void test_TC12_fromSurfaceOutward() {
        Ray ray = new Ray(new Point(2, 0, 0), new Vector(1, 0, 0));
        assertNull(sphere.findIntersections(ray));
    }

    /** TC21: Ray starts before the sphere and goes through center – 2 points */
    @Test
    void test_TC21_throughCenter() {
        Ray ray = new Ray(new Point(-1, 0, 0), new Vector(1, 0, 0));
        List<Point> expected = List.of(new Point(0, 0, 0), new Point(2, 0, 0));
        List<Point> result = sphere.findIntersections(ray);
        assertEquals(expected, result);
    }

    /** TC22: Ray starts at center – 1 point */
    @Test
    void test_TC22_fromCenter() {
        Ray ray = new Ray(new Point(1, 0, 0), new Vector(1, 0, 0));
        List<Point> result = sphere.findIntersections(ray);
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(new Point(2, 0, 0), result.get(0));
    }

    /** TC23: Ray starts at surface and goes outward (same direction) – no intersection */
    @Test
    void test_TC23_surfaceOutward() {
        Ray ray = new Ray(new Point(0, 0, 0), new Vector(-1, 0, 0));
        assertNull(sphere.findIntersections(ray));
    }

    /** TC31: Ray is tangent – before point of tangency – no intersection */
    @Test
    void test_TC31_tangentBefore() {
        Ray ray = new Ray(new Point(0, 1, -1), new Vector(0, 0, 1));
        assertNull(sphere.findIntersections(ray));
    }

    /** TC32: Ray is tangent – at point of tangency – no intersection */
    @Test
    void test_TC32_tangentAt() {
        Ray ray = new Ray(new Point(0, 1, 0), new Vector(0, 0, 1));
        assertNull(sphere.findIntersections(ray));
    }

    /** TC33: Ray is tangent – after point of tangency – no intersection */
    @Test
    void test_TC33_tangentAfter() {
        Ray ray = new Ray(new Point(0, 1, 1), new Vector(0, 0, 1));
        assertNull(sphere.findIntersections(ray));
    }

    /** TC41: Ray is orthogonal to center line, outside the sphere – no intersection */
    @Test
    void test_TC41_orthogonalOutside() {
        Ray ray = new Ray(new Point(3, 0, 0), new Vector(0, 1, 0));
        assertNull(sphere.findIntersections(ray));
    }

    /** TC42: Ray is orthogonal, starts inside – 1 point */
    @Test
    void test_TC42_orthogonalInside() {
        Ray ray = new Ray(new Point(1, 0.5, 0), new Vector(0, 1, 0));
        List<Point> result = sphere.findIntersections(ray);
        assertEquals(1, result.size());
        assertEquals(new Point(1, 1, 0), result.get(0));
    }

    /**
     * Test method for {@link geometries.Sphere#getNormal(Point)}.
     */

    @Test
    void testGetNormal()
    {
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
