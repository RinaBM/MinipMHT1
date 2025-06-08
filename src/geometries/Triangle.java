package geometries;
import primitives.Point;
import java.util.List;
import primitives.Ray;
import primitives.Vector;
import static primitives.Util.alignZero;

/**
 * Triangle represents a triangle in 3D space defined by 3 vertices.
 * It is a subclass of Polygon with exactly 3 vertices
 */
public class Triangle extends Polygon
{

    /**
     * Constructs a Triangle from three points.
     *
     * @param p1 first vertex
     * @param p2 second vertex
     * @param p3 third vertex
     */
    public Triangle(Point p1, Point p2, Point p3)
    {
        super(p1, p2, p3);
    }

    /**
     * Calculates the intersection point between a ray and the triangle, if it exists.
     * First, the intersection with the triangle's plane is found.
     * Then, the method checks whether the intersection point lies inside the triangle
     * using vector cross-products and dot-products to verify consistent orientation.
     *
     * @param ray the ray to check intersection with the triangle
     * @return a list with one {@link Intersection} object if the ray intersects the triangle,
     *         or {@code null} if there is no intersection or it lies outside the triangle bounds.
     */
    @Override
    protected List<Intersection> calculateIntersectionsHelper(Ray ray, double maxDistance)
    {
        List<Intersection> intersections = plane.calculateIntersections(ray, maxDistance);
        if (intersections == null) return null;

        Point p0 = ray.getP0();
        Vector v = ray.getDir();

        Vector v1 = vertices.get(0).subtract(p0);
        Vector v2 = vertices.get(1).subtract(p0);
        Vector v3 = vertices.get(2).subtract(p0);

        Vector n1 = v1.crossProduct(v2).normalize();
        Vector n2 = v2.crossProduct(v3).normalize();
        Vector n3 = v3.crossProduct(v1).normalize();

        double s1 = alignZero(v.dotProduct(n1));
        double s2 = alignZero(v.dotProduct(n2));
        double s3 = alignZero(v.dotProduct(n3));


        if ((s1 > 0 && s2 > 0 && s3 > 0) || (s1 < 0 && s2 < 0 && s3 < 0))
        {
            return List.of(new Intersection(this, intersections.get(0).point));
        }

        return null;
    }

}