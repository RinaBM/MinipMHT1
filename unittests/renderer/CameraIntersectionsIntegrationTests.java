package renderer;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import primitives.Point;
import primitives.Vector;
import primitives.Ray;
import geometries.Plane;
import geometries.Sphere;
import geometries.Triangle;
import java.util.List;
import java.util.ArrayList;
import renderer.Camera;

/**
 * Integration tests for Camera and geometries intersections.
 */
public class CameraIntersectionsIntegrationTests {

    private List<Ray> generateRaysForViewPlane(Camera camera) {
        List<Ray> rays = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                rays.add(camera.constructRay(3, 3, j, i));
            }
        }
        return rays;
    }

    @Test
    public void testSphereIntersections() {
        Camera camera = Camera.getBuilder()
                .setLocation(new Point(0, 0, 0))
                .setDirection(new Vector(0, 0, -1), new Vector(0, -1, 0))
                .setVpDistance(1)
                .setVpSize(3, 3)
                .build();

        Sphere sphere = new Sphere(new Point(0, 0, -3), 1);
        List<Ray> rays = generateRaysForViewPlane(camera);
        int count = countIntersections(sphere, rays);
        assertEquals(2, count, "Wrong number of intersections with Sphere");
    }

    @Test
    public void testPlaneIntersections() {
        Camera camera = Camera.getBuilder()
                .setLocation(new Point(0, 0, 0))
                .setDirection(new Vector(0, 0, -1), new Vector(0, -1, 0))
                .setVpDistance(1)
                .setVpSize(3, 3)
                .build();

        List<Ray> rays = generateRaysForViewPlane(camera);
        Plane plane = new Plane(new Point(0, 0, -5), new Point(1, 0, -5), new Point(0, 1, -5));
        int count = countIntersections(plane, rays);
        assertEquals(9, count, "Wrong number of intersections with Plane");
    }

    @Test
    public void testTriangleIntersections() {
        Camera camera = Camera.getBuilder()
                .setLocation(new Point(0, 0, 0))
                .setDirection(new Vector(0, 0, -1), new Vector(0, -1, 0))
                .setVpDistance(1)
                .setVpSize(3, 3)
                .build();

        List<Ray> rays = generateRaysForViewPlane(camera);
        Triangle triangle = new Triangle(new Point(0, 1, -2), new Point(1, -1, -2), new Point(-1, -1, -2));
        int count = countIntersections(triangle, rays);
        assertEquals(1, count, "Wrong number of intersections with Triangle");
    }

    private int countIntersections(geometries.Intersectable geometry, List<Ray> rays) {
        int count = 0;
        for (Ray ray : rays) {
            List<Point> intersections = geometry.findIntersections(ray);
            if (intersections != null) {
                count += intersections.size();
            }
        }
        return count;
    }
}
