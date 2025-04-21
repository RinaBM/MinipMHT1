package primitives;
// bla bla bla

/**
 * Ray represents a half-line (a ray) in 3D space defined by a starting point and a direction vector.
 * <p>
 * The direction vector is always normalized upon construction.
 * </p>
 * @author Rina and Isca
 */
public class Ray
{
    private final Point head;
    private final Vector direction;

    /**
     * Constructs a Ray with a given point and direction vector.
     * The direction vector is normalized automatically.
     *
     * @param point  the origin point of the ray (P₀)
     * @param vector the direction vector of the ray
     */
    public Ray(Point point, Vector vector)
    {
        this.head = point;
        this.direction = vector.normalize();
    }

    /**
     * Returns the origin point of the ray (P₀).
     *
     * @return the head of the ray
     */
    public Point getP0() {
        return head;
    }

    /**
     * Returns the direction vector of the ray (v̂).
     *
     * @return the normalized direction vector
     */
    public Vector getDir() {
        return direction;
    }

    @Override
    public String toString() {
        return "Ray{" + "head=" + head + ", direction=" + direction + '}';
    }

    @Override
    public boolean equals(Object obj)
    {
        if (this == obj) return true;
        return obj instanceof Ray other
                && head.equals(other.head)
                && direction.equals(other.direction);
    }
}
