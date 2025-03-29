package geometries;

import primitives.Point;
import primitives.Vector;

/**
 * Plane represents a geometric plane in 3D space.
 * The plane is defined either by three non-collinear points or by a point and a normal vector.
 * <p>
 * The normal vector is stored as a normalized vector to guarantee correct behavior.
 * </p>

 */
public class Plane extends Geometry {
    final Point q0;
    final Vector normal;

    /**
     * Constructs a plane from three non-collinear points.
     * The normal vector is computed from the cross product of the edge vectors.
     *
     * @param p1 first point
     * @param p2 second point
     * @param p3 third point
     */
    public Plane(Point p1, Point p2, Point p3) {
        this.q0 = p1;
        this.normal = p2.subtract(p1).crossProduct(p3.subtract(p1)).normalize();
    }

    /**
     * Constructs a plane from a point and a normal vector.
     * The normal vector is normalized internally.
     *
     * @param point  a point on the plane
     * @param normal the normal vector (not necessarily normalized)
     */
    public Plane(Point point, Vector normal) {
        this.q0 = point;
        this.normal = normal.normalize();
    }

    /**
     * Returns the normalized normal vector of the plane.
     *
     * @param point unused in this implementation (required by interface)
     * @return the normalized normal vector
     */
    @Override
    public Vector getNormal(Point point) {
        return normal;
    }
}
