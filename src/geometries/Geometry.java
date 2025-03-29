package geometries;

import primitives.Point;
import primitives.Vector;

/**
 *  Geometry is an abstract base class representing a geometric shape
 * in 3D Euclidean space.
 * <p>
 * All geometric shapes must implement the getNormal method.
 * </p>
 /**
 *
 */
public abstract class Geometry {

    /**
     * Returns the normal vector to the geometry at the given point.
     *
     * @param point the point on the surface of the geometry
     * @return the normal vector at the given point
     */
    public abstract Vector getNormal(Point point);
}
