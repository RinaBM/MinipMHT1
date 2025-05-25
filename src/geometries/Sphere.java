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
    Plane plane = new Plane(new Point(0, 0, 1), new Point(1, 0, 1), new Point(0, 1, 1));


//    @Override
//    public List<Point> findIntersections(Ray ray)
//    {
//        Point p0 = ray.getP0();
//        Vector v = ray.getDir();
//        Point o = center;
//
//        Vector u;
//        try {
//            u = o.subtract(p0);
//        } catch (IllegalArgumentException e)
//        {
//            // הקרן מתחילה במרכז הכדור
//            return List.of(ray.getPoint(radius));
//        }
//
//        double tm = alignZero(v.dotProduct(u));
//        double d = alignZero(Math.sqrt(u.lengthSquared() - tm * tm));
//        if (d >= radius) return null;
//
//        double th = alignZero(Math.sqrt(radius * radius - d * d));
//        double t1 = alignZero(tm - th);
//        double t2 = alignZero(tm + th);
//
//        if (t1 > 0 && t2 > 0)
//            return List.of(ray.getPoint(t1), ray.getPoint(t2));
//        if (t1 > 0)
//            return List.of(ray.getPoint(t1));
//        if (t2 > 0)
//            return List.of(ray.getPoint(t2));
//        return null;
//    }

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

        if (t1 > 0 && t2 > 0)
            result = List.of(
                    new Intersection(this, ray.getPoint(t1)),
                    new Intersection(this, ray.getPoint(t2))
            );
        else if (t1 > 0)
            result = List.of(new Intersection(this, ray.getPoint(t1)));
        else if (t2 > 0)
            result = List.of(new Intersection(this, ray.getPoint(t2)));

        return result;
    }




}