package Primitives;

public class Ray
{
    private final Point head;
    private final Vector direction;

    /**
     * Constructor for Ray with Point and Vector parameters.
     * @param point The starting point of the ray
     * @param vector The direction vector of the ray (will be normalized)
     */
    public Ray(Point point, Vector vector)
    {
        head = point;
        direction = vector.normalize();
    }

}
