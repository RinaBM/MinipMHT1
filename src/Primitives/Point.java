package Primitives;
import geometries.Double3;

public class Point
{
    protected final Double3 xyz;
    public static final Point ZERO = new Point(0, 0, 0);

    /**
     * Constructor for Point with 3 double parameters
     * @param x,y,z X,Y,Z coordinate
     */
    public Point(double x, double y, double z)
    {
        this.xyz = new Double3(x, y, z);
    }

    /**
     * Constructor for Point with Double3 parameter
     * @param xyz A Double3 object containing 3 coordinates
     */
    public Point(Double3 xyz)
    {
        this.xyz = xyz;
    }

    @Override
    public String toString()
    {
        return null; // מימוש ריק
    }

    @Override
    public boolean equals(Object obj)
    {
        return false; // מימוש ריק
    }

    /**
     * Subtracts a Point from this Point, resulting in a Vector
     * @param other The Point to subtract
     * @return A Vector from the other Point to this Point
     */
    public Vector subtract(Point other)
    {
        return new Vector(xyz.subtract(other.xyz));
    }


    /**
     * Adds a Vector to this Point, resulting in a new Point
     * @param vector The Vector to add
     * @return A new Point resulting from adding the Vector to this Point
     */
    public Point add(Vector vector)
    {
        return new Point(xyz.add(vector.xyz));
    }


    /**
     *  * Calculates the squared distance between this Point and another Point.
     *  * @param other the second point
     *  * @return Square the distance between two points
     */
    public double distanceSquared(Point other)
    {
        Double3 diff = xyz.subtract(other.xyz);
        return diff.d1() * diff.d1() + diff.d2() * diff.d2() + diff.d3() * diff.d3();
    }

    /**
     *  * Calculates the distance between this Point and another Point
     *  * @param other the second point
     *  * @return the distance between two points
     */
    public double distance(Point other)
    {
        return Math.sqrt(distanceSquared(other));  //distance between two points
    }







}
