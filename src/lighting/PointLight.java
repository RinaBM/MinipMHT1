package lighting;

import primitives.Color;
import primitives.Point;
import primitives.Vector;

/**
 * PointLight represents a light source that emits light in all directions from a specific position,
 * with attenuation (decay) depending on distance.
 */
public class PointLight extends Light implements LightSource {


    protected final Point position;
    protected double kC = 1.0;
    protected double kL = 0.0;
    protected double kQ = 0.0;

    /**
     * Constructor for PointLight.
     *
     * @param intensity light color
     * @param position  location of the point light
     */
    public PointLight(Color intensity, Point position) {
        super(intensity);
        this.position = position;
    }

    /**
     * Set constant attenuation factor (kC).
     *
     * @param kC constant decay
     * @return this (for method chaining)
     */
    public PointLight setKc(double kC) {
        this.kC = kC;
        return this;
    }

    /**
     * Set linear attenuation factor (kL).
     *
     * @param kL linear decay
     * @return this (for method chaining)
     */
    public PointLight setKl(double kL) {
        this.kL = kL;
        return this;
    }

    /**
     * Set quadratic attenuation factor (kQ).
     *
     * @param kQ quadratic decay
     * @return this (for method chaining)
     */
    public PointLight setKq(double kQ) {
        this.kQ = kQ;
        return this;
    }

    @Override
    public Color getIntensity(Point p) {
        double dSquared = p.distanceSquared(position);
        double d = Math.sqrt(dSquared);
        double attenuation = kC + kL * d + kQ * dSquared;
        return intensity.scale(1.0 / attenuation);
    }

    @Override
    public Vector getL(Point p) {
        return p.equals(position) ? null : p.subtract(position).normalize();
    }

    public double getDistance(Point p) {
        return p.distance(position);
    }
}
