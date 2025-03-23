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
        return this.Double3(other);
    }

    public Point add(Vector vector)
    {
        return new Point(this.xyz.add(vector.xyz));
    }

    public double distanceSquared(Point other)
    {
        return 0; // מימוש ריק
    }

    public double distance(Point other)
    {
        return 0; // מימוש ריק
    }
}
