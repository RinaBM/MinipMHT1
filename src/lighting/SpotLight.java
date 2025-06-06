package lighting;

import primitives.Color;
import primitives.Point;
import primitives.Vector;

import static primitives.Util.alignZero;

/**
 * SpotLight represents a spotlight source emitting light in a specific direction
 * from a point in space.
 */
public class SpotLight extends PointLight {

    private final Vector direction;
    private double narrowBeam = 1;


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
        Vector l = getL(p);
        double projection = alignZero(direction.dotProduct(l));


        if (projection <= 0) return Color.BLACK;

        // Narrow beam logic
        double factor = narrowBeam == 0 ? 1 : Math.pow(projection, narrowBeam);

        double distance = p.distance(position);
        double attenuation = kC + kL * distance + kQ * distance * distance;

        return intensity.scale(factor / attenuation);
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


    @Override
    public Vector getL(Point p) {
        return p.subtract(position).normalize();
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

    /**
     * Sets the narrowness of the beam.
     *
     * @param narrowBeam the narrowness factor, must be greater than zero
     * @return the current SpotLight instance
     */
    public SpotLight setNarrowBeam(double narrowBeam) {
        if (narrowBeam <= 0)
            throw new IllegalArgumentException("narrowBeam must be greater than zero");
        this.narrowBeam = narrowBeam;
        return this;
    }
}
