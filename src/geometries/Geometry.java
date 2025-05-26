package geometries;
import primitives.Color;
import primitives.Point;
import primitives.Vector;
import primitives.Material;

/**
 *  Geometry is an abstract base class representing a geometric shape
 * All geometric shapes must implement the getNormal method.
 /**
 *
 */
public abstract class Geometry extends Intersectable
{
    /**
     * The color of the geometry.
     */
    protected Color emission = Color.BLACK;

    /**
     * The material properties of the geometry.
     * Initialized with default material.
     */
    private Material material = new Material();

    public Geometry setEmission(Color emission)
    {
        this.emission = emission;
        return this;
    }

    /**
     * Sets the material properties of the geometry.
     *
     * @param material the material to set
     * @return this Geometry object for method chaining
     */
    public Geometry setMaterial(Material material)
    {
        this.material = material;
        return this;
    }

    public Color getEmission()
    {
        return emission;
    }

    /**
     * Gets the material properties of the geometry.
     *
     * @return the material of this geometry
     */
    public Material getMaterial() {return material;}

    /**
     * Returns the normal vector to the geometry at the given point.
     *
     * @param point the point on the surface of the geometry
     * @return the normal vector at the given point
     */
    public abstract Vector getNormal(Point point);
}
