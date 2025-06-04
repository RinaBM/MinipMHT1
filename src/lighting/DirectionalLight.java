package lighting;

import primitives.Color;
import primitives.Point;
import primitives.Vector;


/**
 * DirectionalLight represents a constant light source that shines in a specific direction,
 * like sunlight, with no attenuation.
 */
public class DirectionalLight extends Light implements LightSource {

    private final Vector direction;

    /**
     * Constructs a DirectionalLight with a given color and direction.
     * The direction vector is normalized.
     *
     * @param intensity the light color/intensity
     * @param direction the direction the light is shining to
     */
    public DirectionalLight(Color intensity, Vector direction) {
        super(intensity);
        this.direction = direction.normalize();
    }

    /**
     * Returns the constant intensity of the directional light (no attenuation).
     *
     * @param p the point to calculate intensity at (ignored)
     * @return the light intensity
     */
    @Override
    public Color getIntensity(Point p)
    {
        return intensity;
    }

    /**
     * Returns the light direction for the given point.
     * For directional light, this is constant for all points.
     *
     * @param p the point to get the direction to
     * @return the normalized light direction
     */
    @Override
    public Vector getL(Point p)
    {
        return direction;
    }

    /**
     * get distance from the light source to a point
     * @param point the point to which the distance is calculated
     * @return the distance from the light source to the point
     */
    @Override
    public double getDistance(Point point) {
        return Double.POSITIVE_INFINITY;
    }
}
