package geometries;
import java.util.List;
import primitives.Point;
import primitives.Ray;
import primitives.Vector;

/**
 * Tube represents an infinite cylindrical tube in 3D space.
 * It is defined by a central axis (ray) and a radius.
 * This class extends RadialGeometry.*
 The tube does not include end caps and is infinite in both directions.</p>
 * @author Isca and Rina
 */
public class Tube extends RadialGeometry
{
    final Ray axisRay;

    /**
     * Constructs a Tube with the given axis ray and radius.
     *
     * @param axisRay the central axis of the tube
     * @param radius the radius of the tube
     */
    public Tube(Ray axisRay, double radius)
    {
        super(radius);
        this.axisRay = axisRay;
    }

    /**
     * Returns the normal vector to the tube at the given point.
     * The normal is perpendicular to the axis at the closest point to the given point.
     *
     * @param point the point on the tube surface
     * @return the normal vector at the point
     */
    @Override
    public Vector getNormal(Point point)
    {
        // projection of (P - P0) onto the axis direction
        Point p0 = axisRay.getP0();
        Vector dir = axisRay.getDir();

        double t = point.subtract(p0).dotProduct(dir);
        Point o = p0.add(dir.scale(t));

        return point.subtract(o).normalize();
    }

//    @Override
//    public List<Point> findIntersections(Ray ray)
//    {
//        return null;
//    }

    @Override
    protected List<Intersection> calculateIntersectionsHelper(Ray ray) {return null;}


}
