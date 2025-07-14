package geometries;
import java.util.List;
import primitives.Point;
import primitives.Ray;
import primitives.Vector;
import static primitives.Util.alignZero;
/**
 * Sphere represents a 3D sphere defined by a center point and a radius.
 * This class extends RadialGeometry.
 * The radius must be positive. The center is immutable.
 * @author Rina and Isca
 */
public class Sphere extends RadialGeometry
{
    final Point center;


    /**
     * Compute this sphere’s axis‐aligned bounding box for cheap rejection.
     */
    @Override
    protected BoundingBox computeBoundingBox() {
        double r = radius;  // inherited from RadialGeometry
        Point min = new Point(
                center.getX() - r,
                center.getY() - r,
                center.getZ() - r
        );
        Point max = new Point(
                center.getX() + r,
                center.getY() + r,
                center.getZ() + r
        );
        return new BoundingBox(min, max);
    }

    /**
     * Constructs a Sphere with the specified center and radius.
     * @param center the center point of the sphere
     * @param radius the radius of the sphere
     */
    public Sphere(Point center, double radius)
    {
        super(radius);
        this.center = center;
    }

/**
 * Calculates the normal vector to the sphere at a given point on its surface.
 * The vector is from the center to the point, normalized.
 * @param point the point on the surface of the sphere
 * @return the normalized normal vector at the given point
 */
    @Override
    public Vector getNormal(Point point)
    {
        return point.subtract(center).normalize();
    }

    /**
     * Calculates all intersection points between a given ray and the sphere within maxDistance.
     * This method is part of the NVI (Non-Virtual Interface) design pattern,
     * and is called internally by {@link Intersectable#calculateIntersections(Ray, double)}.
     *
     * The method solves the geometric equation of a sphere-ray intersection:
     * (P0 + tV - O)^2 = r^2, and returns all intersection points where 0 < t <= maxDistance.
     *
     * @param ray the ray to check intersection with the sphere
     * @param maxDistance maximum distance from ray origin to consider intersections
     * @return a list of {@link Intersection} objects representing the intersection
     *         points with the sphere within maxDistance, or {@code null} if there are no intersections.
     */
    @Override
    protected List<Intersection> calculateIntersectionsHelper(Ray ray, double maxDistance)
    {
        Point p0 = ray.getP0();
        Vector v = ray.getDir();
        Point o = center;

        Vector u;
        try
        {
            u = o.subtract(p0);
        } catch (IllegalArgumentException e)
        {
            // הקרן מתחילה בדיוק ממרכז הכדור
            if (radius <= maxDistance)
                return List.of(new Intersection(this, ray.getPoint(radius)));
            else
                return null;
        }

        double tm = alignZero(v.dotProduct(u));
        double dSquared = alignZero(u.lengthSquared() - tm * tm);
        double rSquared = radius * radius;

        if (dSquared >= rSquared) return null;

        double th = alignZero(Math.sqrt(rSquared - dSquared));
        double t1 = alignZero(tm - th);
        double t2 = alignZero(tm + th);

        // שימוש במתודת העזר המעודכנת עם maxDistance
        if (t1 > 0 && t2 > 0)
            return intersectionsFromTs(this, ray, maxDistance, t1, t2);
        else if (t1 > 0)
            return intersectionsFromTs(this, ray, maxDistance, t1);
        else if (t2 > 0)
            return intersectionsFromTs(this, ray, maxDistance, t2);

        return null;
    }
}