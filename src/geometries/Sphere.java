package geometries;
// bla bla bla
import java.util.List;
import primitives.Point;
import primitives.Ray;
import primitives.Vector;

/**
 * Sphere represents a 3D sphere defined by a center point and a radius.
 * This class extends RadialGeometry.
 * The radius must be positive. The center is immutable.
 * @author Rina and Isca
 */
public class Sphere extends RadialGeometry implements Intersectable{
    final Point center;

    /**
     * Constructs a Sphere with the specified center and radius.
     * @param center the center point of the sphere
     * @param radius the radius of the sphere
     */
    public Sphere(Point center, double radius) {
        super(radius);
        this.center = center;
    }
    @Override
/**
 * Calculates the normal vector to the sphere at a given point on its surface.
 * The vector is from the center to the point, normalized.
 * @param point the point on the surface of the sphere
 * @return the normalized normal vector at the given point
 */
    public Vector getNormal(Point point)
    {
        return point.subtract(center).normalize();
    }
    Plane plane = new Plane(
            new Point(0, 0, 1),
            new Point(1, 0, 1),
            new Point(0, 1, 1)
    );





}
