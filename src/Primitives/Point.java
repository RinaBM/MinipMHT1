package Primitives;
import geometries.Double3;

public class Point
{
    protected final Double3 xyz;
    public static final Point ZERO = new Point(0, 0, 0);


    public Point(double x, double y, double z)
    {
        this.xyz = new Double3(x, y, z);
    }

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

    public Vector subtract(Point other)
    {
        return new Vector(this.xyz.subtract(Point.xyz));
    }

    public Point add(Vector vector)
    {
        return new Point(this.xyz.add(vector.xyz));
    }


    /**
     *  * @param other the second point
     *  * @return Square the distance between two points
     */
    public double distanceSquared(Point other)
    {
        return (((this.x-other.x)*(this.x-other.x)) +((this.y-other.y)*(this.y-other.y))+((this.z-other.z)*(this.z-other.z))); //distance between two points
    }

    /**
     *  * @param other the second point
     *  * @return the distance between two points
     */
    public double distance(Point other)
    {
        return Math.sqrt(distanceSquared(other));  //distance between two points
    }
}
