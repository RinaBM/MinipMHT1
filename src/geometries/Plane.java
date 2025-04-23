package geometries;
// bla bla bla

import primitives.Point;
import primitives.Ray;
import primitives.Vector;

import java.util.List;

import static primitives.Util.isZero;

/**
 * Plane class represents a three-dimensional plane in space.
 * The plane is defined by a point and a normal vector.
 * The normal is calculated using the cross product of two edge vectors.
 * @author Isca and Rina
 */
public class Plane extends Geometry implements Intersectable {

    private final Point q0;
    private final Vector normal;

    /**
     * Constructor that builds a plane from three non-collinear points.
     * Calculates the normal using the cross product of the vectors from p1 to p2 and from p1 to p3.
     *
     * @param p1 first point on the plane
     * @param p2 second point on the plane
     * @param p3 third point on the plane
     */
    public Plane(Point p1, Point p2, Point p3) {
        this.q0 = p1;

        Vector v1 = p2.subtract(p1);
        Vector v2 = p3.subtract(p1);

        this.normal = v1.crossProduct(v2).normalize();
    }

    /**
     * Returns the normal vector of the plane.
     * For all points on a plane, the normal vector is the same.
     * @param point the point on the plane (not used in this implementation)
     * @return the normal vector of the plane
     */
    @Override
    public Vector getNormal(Point point) {
        return normal;
    }

    /**
     * Returns the normal vector of the plane (overloaded).
     *
     * @return the normal vector
     */
    public Vector getNormal() {
        return normal;
    }

    @Override
    public List<Point> findIntersections(Ray ray) {
        return null;
    }
}
