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
     * Calculates all intersection points between a given ray and the sphere.
     * This method is part of the NVI (Non-Virtual Interface) design pattern,
     * and is called internally by {@link Intersectable#calculateIntersections(Ray)}.
     *
     * The method solves the geometric equation of a sphere-ray intersection:
     * (P0 + tV - O)^2 = r^2, and returns all intersection points where t > 0.
     *
     * @param ray the ray to check intersection with the sphere
     * @return a list of {@link Intersection} objects representing the intersection
     *         points with the sphere, or {@code null} if there are no intersections.
     */

    @Override
    protected List<Intersection> calculateIntersectionsHelper(Ray ray)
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
            return List.of(new Intersection(this, ray.getPoint(radius)));
        }

        double tm = alignZero(v.dotProduct(u));
        double dSquared = alignZero(u.lengthSquared() - tm * tm);
        double rSquared = radius * radius;

        if (dSquared >= rSquared) return null;

        double th = alignZero(Math.sqrt(rSquared - dSquared));
        double t1 = alignZero(tm - th);
        double t2 = alignZero(tm + th);

        List<Intersection> result = null;

        // שימוש במתודת העזר הקיימת
        if (t1 > 0 && t2 > 0)
            return intersectionsFromTs(this, ray, t1, t2);
        else if (t1 > 0)
            return intersectionsFromTs(this, ray, t1);
        else if (t2 > 0)
            return intersectionsFromTs(this, ray, t2);

        return null;

    }

}