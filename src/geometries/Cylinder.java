package geometries;

import primitives.Point;
import primitives.Ray;
import primitives.Vector;

/**
 * Cylinder represents a finite cylinder in 3D space.
 * It extends Tube and adds a height constraint.
 * <p>
 * The base is defined by the ray, and the cylinder extends by height in the direction of the ray.
 * </p>
 *
 */
public class Cylinder extends Tube {
    final double height;

    /**
     * Constructs a Cylinder with the specified axis ray, radius, and height.
     *
     * @param axisRay the axis of the cylinder
     * @param radius the radius of the cylinder
     * @param height the height of the cylinder
     */
    public Cylinder(Ray axisRay, double radius, double height) {
        super(axisRay, radius);
        this.height = height;
    }

    /**
     * Returns the normal vector at the given point on the cylinder surface.
     * <p>Currently not implemented for full behavior.</p>
     *
     * @param point the point on the cylinder
     * @return the normal vector (returns null for now)
     */
    @Override
    public Vector getNormal(Point point) {
        return null; // to be implemented in future stage
    }
}
