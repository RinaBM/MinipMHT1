package primitives;
import static primitives.Util.isZero;

/**
 * Vector represents a vector in 3D space, derived from Point.
 * @author Rina and Isca
 */
public class Vector extends Point
{

    /**
     * Constructs a vector from three coordinate values.
     * @param x x-component
     * @param y y-component
     * @param z z-component
     * @throws IllegalArgumentException if the vector is the zero vector
     */
    public Vector(double x, double y, double z)
    {
        super(x, y, z);
        if (xyz.equals(Double3.ZERO))
            throw new IllegalArgumentException("Vector cannot be zero");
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
            throw new IllegalArgumentException("Vector cannot be zero");
    }

    /**
     * Returns the sum of this vector and another.
     * @param other the other vector
     * @return a new vector representing the sum
     */
    public Vector add(Vector other) {
        return new Vector(this.xyz.add(other.xyz));
    }

    /**
     * Returns the result of subtracting another vector from this one.
     *
     * @param other the other vector
     * @return a new vector representing the difference
     */
    public Vector subtract(Vector other) {
        return new Vector(this.xyz.subtract(other.xyz));
    }

    /**
     * Returns a new vector scaled by a scalar.
     * @param scalar the scaling factor
     * @return a new scaled vector
     */
    public Vector scale(double scalar) {
        return new Vector(xyz.scale(scalar));
    }

    /**
     * Computes the dot-product (scalar product) of this vector and another.
     *
     * @param other the other vector
     * @return scalar result of the dot product
     */
    public double dotProduct(Vector other)
    {
        return xyz.d1() * other.xyz.d1() + xyz.d2() * other.xyz.d2() + xyz.d3() * other.xyz.d3();
    }


    /**
     * Computes the cross-product (vector product) of this vector and another.
     * The result is orthogonal to both original vectors.
     *
     * @param other the other vector
     * @return new Vector representing the cross product
     */
    public Vector crossProduct(Vector other)
    {
        double x = this.xyz.d2() * other.xyz.d3() - this.xyz.d3() * other.xyz.d2();
        double y = this.xyz.d3() * other.xyz.d1() - this.xyz.d1() * other.xyz.d3();
        double z = this.xyz.d1() * other.xyz.d2() - this.xyz.d2() * other.xyz.d1();
        return new Vector(x, y, z);
    }

    /**
     * Computes the squared length (magnitude) of the vector.
     * @return squared length of the vector
     */
    public double lengthSquared() {
        return dotProduct(this);
    }

    /**
     * Computes the Euclidean length (magnitude) of the vector.
     *
     * @return the length of the vector
     */
    public double length() {
        return Math.sqrt(lengthSquared());
    }

    /**
     * Returns a normalized (unit) vector in the same direction.
     *
     * @return a new normalized vector
     */
    public Vector normalize()
    {
        double len = length();
        if (isZero(len))
            throw new ArithmeticException("Cannot normalize the zero vector");
        return scale(1 / len);
    }

    /**
     * Returns string representation of the vector.
     *
     * @return string in format (x,y,z)
     */
    @Override
    public String toString() {
        return "Vector" + xyz.toString();
    }

    /**
     * Checks equality of two vectors.
     *
     * @param obj the object to compare
     * @return true if vectors are equal
     */
    @Override
    public boolean equals(Object obj)
    {
        if (this == obj) return true;
        return obj instanceof Vector other && this.xyz.equals(other.xyz);
    }

    /**
     * Checks if this vector is orthogonal (perpendicular) to another vector.
     *
     * @param other the other vector
     * @return true if the vectors are orthogonal, false otherwise
     */
    public boolean isOrthogonal(Vector other)
    {
        return Util.isZero(this.dotProduct(other));
    }
    // Standard axis vectors
    public static final Vector AXIS_X = new Vector(1, 0, 0);
    public static final Vector AXIS_Y = new Vector(0, 1, 0);
    public static final Vector AXIS_Z = new Vector(0, 0, 1);


    // הוסף למחלקת Vector - קונסטרקטור העתקה
    public Vector(Vector other) {
        this(other.xyz); // או this(other.getX(), other.getY(), other.getZ());
    }

}
