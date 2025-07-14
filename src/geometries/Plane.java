package geometries;
import primitives.Point;
import primitives.Ray;
import primitives.Vector;
import static primitives.Util.alignZero;
import static primitives.Util.isZero;
import java.util.List;

/**
 * Plane class represents a three-dimensional plane in space.
 * The plane is defined by a point and a normal vector.
 * The normal is calculated using the cross product of two edge vectors.
 * @author Isca and Rina
 */
public class Plane extends Geometry
{

    private final Point q0;
    private final Vector normal;



    /**
     * Computes an (infinite) axis-aligned bounding box for the plane.
     * Since a plane is unbounded, it extends to ±∞ on all axes.
     */
    @Override
    protected BoundingBox computeBoundingBox() {
        return new BoundingBox(
                new Point(Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY),
                new Point(Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY)
        );
    }


    /**
     * Constructor that builds a plane from three non-collinear points.
     * Calculates the normal using the cross product of the vectors from p1 to p2 and from p1 to p3.
     *
     * @param p1 first point on the plane
     * @param p2 second point on the plane
     * @param p3 third point on the plane
     */
    public Plane(Point p1, Point p2, Point p3)
    {
        this.q0 = p1;

        Vector v1 = p2.subtract(p1);
        Vector v2 = p3.subtract(p1);

        this.normal = v1.crossProduct(v2).normalize();
    }

    /**
     * Constructs a plane defined by a point and a normal vector.
     *
     * @param point  a point lying on the plane
     * @param normal the normal vector to the plane (will be normalized internally)
     */
    public Plane(Point point, Vector normal)
    {
        this.q0 = point;
        this.normal = normal.normalize();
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

    /**
     * Calculates the intersection point between a ray and the plane, if it exists.
     * This includes checking for ray-plane parallelism and ensuring the intersection
     * point lies in the positive direction of the ray.
     *
     * @param ray the ray to check intersection with the plane
     * @return a list with one {@link Intersection} if intersection exists, or {@code null} otherwise.
     */
    @Override
    protected List<Intersection> calculateIntersectionsHelper(Ray ray, double maxDistance)
    {
        if (q0.equals(ray.getP0())) return null;

        Vector v = ray.getDir();
        Point p0 = ray.getP0();

        double nv = normal.dotProduct(v);
        if (isZero(nv)) return null; // הקרן מקבילה למישור

        Vector u = q0.subtract(p0);
        double t = alignZero(normal.dotProduct(u) / nv);
        //if (t <= 0) return null;
        if (t <= 0 || alignZero(t - maxDistance) > 0) return null;

        Point intersectionPoint = ray.getPoint(t);
        return List.of(new Intersection(this, intersectionPoint));
    }

}
