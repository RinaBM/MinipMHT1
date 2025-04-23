package geometries;
// bla bla bla

import static primitives.Util.isZero;
import primitives.Point;
import primitives.Ray;
import primitives.Vector;

/**
 * Cylinder represents a finite cylinder in 3D space.
 * It extends Tube and adds a height constraint.
 * The base is defined by the ray, and the cylinder extends by height in the direction of the ray.
 */
public class Cylinder extends Tube
{
    final double height;

    /**
     * Constructs a Cylinder with the specified axis ray, radius, and height.
     *
     * @param axisRay the axis of the cylinder
     * @param radius the radius of the cylinder
     * @param height the height of the cylinder
     */
    public Cylinder(Ray axisRay, double radius, double height)
    {
        super(axisRay, radius);
        this.height = height;
    }


    @Override
/**
 * Returns the normal vector at a given point on the surface of the cylinder.
 * <p>
 * The method handles three cases:
 * <ul>
 *   <li>Point is on the bottom base → returns -direction</li>
 *   <li>Point is on the top base → returns +direction</li>
 *   <li>Point is on the side (mantle) → returns normal as in a tube</li>
 * </ul>
 *
 * @param point the point on the surface of the cylinder
 * @return the normal vector at the given point
 */
    public Vector getNormal(Point point)
    {
        Point p0 = axisRay.getP0();     // נקודת התחלה של הציר
        Vector dir = axisRay.getDir();  // כיוון הציר (מנורמל)
        double height = this.height;    // גובה הצילינדר

        Vector p0ToP = point.subtract(p0);       // וקטור מהבסיס לנקודה
        double t = p0ToP.dotProduct(dir);        // היטל של הנקודה על כיוון הציר

        // אם הנקודה על הבסיס התחתון
        if (isZero(t))
        {
            return dir.scale(-1); // נורמל הפוך לכיוון הציר
        }

        // אם הנקודה על הבסיס העליון
        if (isZero(t - height))
        {
            return dir; // נורמל בכיוון הציר
        }

        // אחרת – נקודה על מעטפת הצילינדר (צד)
        Point o = axisRay.getPoint(t); // נקודה על הציר שהכי קרובה ל־point
        return point.subtract(o).normalize();
    }


}
