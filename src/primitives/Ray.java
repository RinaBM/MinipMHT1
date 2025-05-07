package primitives;
import java.util.List;

import static primitives.Util.isZero;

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


    /**
     * Calculates a point on the ray at a given distance from the ray's origin.
     *
     * @param t distance from the origin (can be positive, zero or negative)
     * @return the point at distance t along the ray's direction
     * @throws IllegalArgumentException if t is zero and causes an invalid vector scaling
     */
    public Point getPoint(double t)
    {
        if (isZero(t))
        {
            return head;
        }
        return head.add(direction.scale(t));
    }
    /**
     * Finds the closest point to the ray's origin (P₀) from a list of points.
     *
     * @param points the list of points to check
     * @return the closest point to the ray's origin, or null if the list is null or empty
     */
    public Point findClosestPoint(List<Point> points)
    {
        if (points == null || points.isEmpty()) return null;
        Point closest = points.get(0);
        double minDist = closest.distance(this.head);
        for (Point p : points)
        {
            double dist = p.distance(this.head);
            if (dist < minDist)
            {
                minDist = dist;
                closest = p;
            }
        }
        return closest;
    }

}


