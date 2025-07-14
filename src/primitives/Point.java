package primitives;

/**
 * Point represents a point in 3D Cartesian space using Double3 values.
 * @author Rina and Isca
 */

public class Point
{
    /** The origin point (0,0,0) */
    public static final Point ZERO = new Point(Double3.ZERO);

    protected final Double3 xyz;

    /**
     * Constructs a point with three coordinate values.
     * @param x the X coordinate
     * @param y the Y coordinate
     * @param z the Z coordinate
     */
    public Point(double x, double y, double z)
    {
        this.xyz = new Double3(x, y, z);
    }

    /**
     * Constructs a point from a Double3 object.
     * @param xyz a Double3 object containing the coordinates
     */
    public Point(Double3 xyz)
    {
        this.xyz = xyz;
    }

    /**
     * Returns a vector from another point to this point.
     * @param other the point to subtract
     * @return a vector representing the difference
     */
    public Vector subtract(Point other)
    {
        return new Vector(xyz.subtract(other.xyz));
    }

    /**
     * Returns a new point by adding a vector to this point.
     * @param vector the vector to add
     * @return the resulting point
     */
    public Point add(Vector vector)
    {
        return new Point(xyz.add(vector.xyz));
    }

    /**
     * Calculates the squared distance between this point and another.
     * @param other the other point
     * @return the squared distance
     */
    public double distanceSquared(Point other)
    {
        Double3 diff = xyz.subtract(other.xyz);
        return diff.d1() * diff.d1() + diff.d2() * diff.d2() + diff.d3() * diff.d3();
    }

    /**
     * Calculates the Euclidean distance between this point and another.
     * @param other the other point
     * @return the distance
     */
    public double distance(Point other)
    {
        return Math.sqrt(distanceSquared(other));
    }

    /**
     * Returns a string representation of the point.
     * @return a string in the format (x,y,z)
     */
    @Override
    public String toString()
    {
        return "Point" + xyz.toString();
    }

    /**
     * Compares this point with another for equality.
     * @param obj the object to compare
     * @return true if both points are equal
     */
    @Override
    public boolean equals(Object obj)
    {
        if (this == obj) return true;
        return obj instanceof Point other && this.xyz.equals(other.xyz);
    }
    public Point(Point other) {
        this(other.xyz);
    }

    /**
     * Retrieves the x-coordinate of this point.
     *
     * @return x-coordinate value
     */
    public double getX() {
        return xyz.d1();
    }

    /**
     * Retrieves the y-coordinate of this point.
     *
     * @return y-coordinate value
     */
    public double getY() {
        return xyz.d2();
    }

    /**
     * Retrieves the z-coordinate of this point.
     *
     * @return z-coordinate value
     */
    public double getZ() {
        return xyz.d3();
    }

}
