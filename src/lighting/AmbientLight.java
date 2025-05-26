package lighting;

import primitives.Color;

/**
 * Class representing ambient light in the scene.
 * The ambient light is a global light that illuminates all objects equally.
 */
public class AmbientLight extends Light
{
    /** A static constant for no ambient light (black) */
    public static final AmbientLight NONE = new AmbientLight(Color.BLACK);

    /**
     * Constructs an AmbientLight with the given intensity.
     *
     * @param intensity the color/intensity of the ambient light
     */
    public AmbientLight(Color intensity) {super(intensity);}
}
