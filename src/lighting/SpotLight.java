package lighting;

import primitives.Color;
import primitives.Point;
import primitives.Vector;

/**
 * SpotLight represents a spotlight source emitting light in a specific direction
 * from a point in space.
 */
public class SpotLight extends PointLight {

    private final Vector direction;

    /**
     * Constructor for SpotLight.
     *
     * @param intensity the color of the spotlight
     * @param position  position of the spotlight
     * @param direction direction the light is aimed at
     */
    public SpotLight(Color intensity, Point position, Vector direction) {
        super(intensity, position);
        this.direction = direction.normalize();
    }

    @Override
    public Color getIntensity(Point p) {
        Vector l = super.getL(p);
        if (l == null) return Color.BLACK;

        double dirL = direction.dotProduct(l);
        if (dirL <= 0) return Color.BLACK;

        return super.getIntensity(p).scale(dirL);
    }

    /**
     * Set constant attenuation factor (kC).
     *
     * @param kC constant decay
     * @return this (for method chaining)
     */
    public SpotLight setKc(double kC) {
        super.setKc(kC);
        return this;
    }

    /**
     * Set linear attenuation factor (kL).
     *
     * @param kL linear decay
     * @return this (for method chaining)
     */
    public SpotLight setKl(double kL) {
        super.setKl(kL);
        return this;
    }

    /**
     * Set quadratic attenuation factor (kQ).
     *
     * @param kQ quadratic decay
     * @return this (for method chaining)
     */
    public SpotLight setKq(double kQ) {
        super.setKq(kQ);
        return this;
    }
}
