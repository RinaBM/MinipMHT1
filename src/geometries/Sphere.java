package geometries;

import primitives.Point;
import primitives.Vector;

/**
 * Sphere represents a 3D sphere defined by a center point and a radius.
 * This class extends RadialGeometry.
 * <p>
 * The radius must be positive. The center is immutable.
 * </p>
 * @author Rina and Isca
 */
public class Sphere extends RadialGeometry {
    final Point center;

    /**
     * Constructs a Sphere with the specified center and radius.
     *
     * @param center the center point of the sphere
     * @param radius the radius of the sphere
     */
    public Sphere(Point center, double radius) {
        super(radius);
        this.center = center;
    }

    /**
     * Returns the normal vector to the sphere at the given point.
     *
     * @param point the point on the surface of the sphere
     * @return the normalized normal vector at the point
     */
    @Override
    public Vector getNormal(Point point) {
        return point.subtract(center).normalize();
    }
}
