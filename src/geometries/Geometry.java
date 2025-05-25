package geometries;
import primitives.Color;
import primitives.Point;
import primitives.Vector;

/**
 *  Geometry is an abstract base class representing a geometric shape
 * All geometric shapes must implement the getNormal method.
 /**
 *
 */
public abstract class Geometry implements Intersectable
{
    /**
     * The color of the geometry.
     */
    protected Color emission = Color.BLACK;
    public Color getEmission()
    {
        return emission;
    }
    public Geometry setEmission(Color emission)
    {
        this.emission = emission;
        return this;
    }





    /**
     * Returns the normal vector to the geometry at the given point.
     *
     * @param point the point on the surface of the geometry
     * @return the normal vector at the given point
     */
    public abstract Vector getNormal(Point point);
}
