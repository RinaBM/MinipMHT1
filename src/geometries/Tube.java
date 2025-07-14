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
     * Compute a bounded AABB for culling (approximates the infinite extent).
     */
    @Override
    protected BoundingBox computeBoundingBox() {
        Point  origin = axisRay.getP0();
        Vector dir    = axisRay.getDir().normalize();
        double EXTENT = 1000.0;
        Point axisMin = origin.add(dir.scale(-EXTENT));
        Point axisMax = origin.add(dir.scale( EXTENT));
        double r = radius;

        double minX = Math.min(axisMin.getX(), axisMax.getX()) - r;
        double minY = Math.min(axisMin.getY(), axisMax.getY()) - r;
        double minZ = Math.min(axisMin.getZ(), axisMax.getZ()) - r;
        double maxX = Math.max(axisMin.getX(), axisMax.getX()) + r;
        double maxY = Math.max(axisMin.getY(), axisMax.getY()) + r;
        double maxZ = Math.max(axisMin.getZ(), axisMax.getZ()) + r;

        return new BoundingBox(
                new Point(minX, minY, minZ),
                new Point(maxX, maxY, maxZ)
        );
    }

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

    protected List<Intersection> calculateIntersectionsHelper(Ray ray, double maxDistance) {
        return null;
    }


}
