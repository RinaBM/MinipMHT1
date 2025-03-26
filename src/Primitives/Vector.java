package Primitives;

import geometries.Double3;

public class Vector extends Point
{

    /**
     * Constructs a vector from three coordinate values.
     *
     * @param x,y,z x,y,z-component
     * @throws IllegalArgumentException if the vector is the zero vector
     */
    public Vector(double x, double y, double z)
    {
        super(x,y,z);
        if (xyz.equals(Double3.ZERO))
        {
            throw  new IllegalArgumentException("zero vector is not allowed");
        }
    }

    /**
     * Constructs a vector from a Double3 object.
     * @param xyz the Double3 representing the vector components
     * @throws IllegalArgumentException if the vector is the zero vector
     */
    public Vector(Double3 xyz)
    {
        super(xyz);
        if (xyz.equals(Double3.ZERO))
        {
            throw  new IllegalArgumentException("zero vector is not allowad");
        }
    }

    public Vector add(Vector other)
    {
        return new Vector(this.xyz.add(other.xyz));
    }

    public Vector scale(double s)
    {
        return new Vector(this.xyz.scale(s));
    }

    /**
     * Computes the dot-product (scalar product) of this vector and another.
     *
     * @param other the other vector
     * @return scalar result of the dot product
     */
    public double dotProduct(Vector other)
    {
        return this.xyz.getD1() * other.xyz.getD1() + this.xyz.getD2() * other.xyz.getD2() + this.xyz.getD3() * other.xyz.getD3();
    }

    /**
     * Computes the cross-product (vector product) of this vector and another.
     * The result is a new vector orthogonal to both original vectors.
     *
     * @param other the other vector
     * @return new Vector representing the cross product
     */
    public Vector crossProduct(Vector other)
    {
        double x = this.xyz.getD2() * other.xyz.getD2() - this.xyz.getD3() * other.xyz.getD2();
        double y = this.xyz.getD3() * other.xyz.getD1() - this.xyz.getD1() * other.xyz.getD3();
        double z = this.xyz.getD1() * other.xyz.getD2() - this.xyz.getD2() * other.xyz.getD1();
        return new Vector(x, y, z);
    }

    /**
     * Computes the squared length (magnitude) of the vector.
     *
     * @return squared length of the vector
     */
    public double lengthSquared()
    {
        return dotProduct(this); // לפי הנוסחה |v|^2 = v · v
    }

    /**
     * Computes the length (magnitude) of the vector.
     *
     * @return Euclidean length of the vector
     */
    public double length()
    {
        return Math.sqrt(lengthSquared());
    }

    /**
     * Returns a normalized (unit) vector in the same direction as this vector.
     *
     * @return a new normalized vector (unit vector)
     */
    public Vector normalize()
    {
        double len = length();
        if (len == 0)
        {
            throw new ArithmeticException("Cannot normalize the zero vector");
        }
        return scale(1 / len);
    }



}
