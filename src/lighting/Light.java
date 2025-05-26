package lighting;

import primitives.Color;

/**
 * Abstract base class for all light sources in the scene.
 * Provides common functionality for light intensity management.
 *
 * @author Rina and Isca
 */
abstract class Light
{
    /**
     * The intensity (color and brightness) of the light source.
     * This field is immutable after construction.
     */
    protected final Color intensity;

    /**
     * Constructs a Light with the specified intensity.
     *
     * @param intensity the color and intensity of the light source
     */
    protected Light(Color intensity) {this.intensity = intensity;}

    /**
     * Gets the intensity of the light source.
     *
     * @return the color intensity of this light source
     */
    public Color getIntensity() {return intensity;}
}