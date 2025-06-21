package geometries;
import static primitives.Util.isZero;
import primitives.Point;
import primitives.Ray;
import primitives.Vector;
import primitives.*;
import java.util.List;


import static primitives.Util.alignZero;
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

    @Override
    protected List<Intersection> calculateIntersectionsHelper(Ray ray, double maxDistance)
    {
        List<Intersection> intersections = new java.util.ArrayList<>();
        Point p0 = axisRay.getP0();
        Vector dir = axisRay.getDir();
        Point rayP0 = ray.getP0();
        Vector rayDir = ray.getDir();

        // Check intersections with the cylinder caps (top and bottom)

        // Bottom cap (at t=0)
        double denominator = rayDir.dotProduct(dir);
        if (!isZero(denominator)) {
            double t = p0.subtract(rayP0).dotProduct(dir) / denominator;
            if (t > 0 && alignZero(t - maxDistance) <= 0) {
                Point intersection = ray.getPoint(t);
                if (intersection.distanceSquared(p0) <= radiusSquared) {
                    intersections.add(new Intersection(this, intersection));
                }
            }
        }

        // Top cap (at t=height)
        Point topCenter = p0.add(dir.scale(height));
        if (!isZero(denominator)) {
            double t = topCenter.subtract(rayP0).dotProduct(dir) / denominator;
            if (t > 0 && alignZero(t - maxDistance) <= 0) {
                Point intersection = ray.getPoint(t);
                if (intersection.distanceSquared(topCenter) <= radiusSquared) {
                    intersections.add(new Intersection(this, intersection));
                }
            }
        }

        // Check intersections with the cylinder side (infinite tube intersections within height)
        Vector deltaP = rayP0.subtract(p0);

        // Project vectors onto plane perpendicular to cylinder axis
        Vector rayDirProj, deltaPProj;
        try {
            double rayDirDot = rayDir.dotProduct(dir);
            rayDirProj = rayDir.subtract(dir.scale(rayDirDot));
        } catch (IllegalArgumentException e) {
            // Ray direction is parallel to cylinder axis - no side intersections
            return intersections.isEmpty() ? null : intersections;
        }

        try {
            double deltaPDot = deltaP.dotProduct(dir);
            deltaPProj = deltaP.subtract(dir.scale(deltaPDot));
        } catch (IllegalArgumentException e) {
            // Ray starts on cylinder axis
            deltaPProj = null;
        }

        if (deltaPProj == null) {
            // Ray starts on axis - simple case
            double a = rayDirProj.lengthSquared();
            if (isZero(a)) return intersections.isEmpty() ? null : intersections;

            double t = radius / Math.sqrt(a);
            if (t > 0 && alignZero(t - maxDistance) <= 0) {
                Point intersection = ray.getPoint(t);
                double projOnAxis = intersection.subtract(p0).dotProduct(dir);
                if (projOnAxis >= 0 && projOnAxis <= height) {
                    intersections.add(new Intersection(this, intersection));
                }
            }
        } else {
            // General quadratic equation for tube intersection
            double a = rayDirProj.lengthSquared();
            if (isZero(a)) return intersections.isEmpty() ? null : intersections;

            double b = 2 * rayDirProj.dotProduct(deltaPProj);
            double c = deltaPProj.lengthSquared() - radiusSquared;

            double discriminant = b * b - 4 * a * c;
            if (discriminant < 0) return intersections.isEmpty() ? null : intersections;

            double sqrtD = Math.sqrt(discriminant);
            double t1 = (-b - sqrtD) / (2 * a);
            double t2 = (-b + sqrtD) / (2 * a);

            // Check both intersections
            for (double t : new double[]{t1, t2}) {
                if (t > 0 && alignZero(t - maxDistance) <= 0) {
                    Point intersection = ray.getPoint(t);
                    double projOnAxis = intersection.subtract(p0).dotProduct(dir);
                    if (projOnAxis >= 0 && projOnAxis <= height) {
                        intersections.add(new Intersection(this, intersection));
                    }
                }
            }
        }

        return intersections.isEmpty() ? null : intersections;
    }
}
