package primitives;

/**
 * Material class represents the material properties of geometric objects.
 * This is a Plain Data Structure (PDS) for material coefficients.
 * Used for light reflection calculations in the Phong lighting model.
 *
 * @author Rina and Isca
 */
public class Material
{

    /**
     * Diffuse reflection coefficient for each RGB component.
     * Initialized to (1,1,1) by default.
     */
    public Double3 kA = Double3.ONE;
    public Double3 kT = Double3.ZERO//transparency coefficient, default is (0,0,0)
            , kR = Double3.ZERO; // Reflection coefficient, default is (0,0,0)

    public Double3 kS = Double3.ZERO;
    // Specular reflection coefficient, default is (0,0,0)
    public Double3 kD = Double3.ZERO; // Diffuse reflection coefficient, default is (0,0,0)
    public int shininess = 0;

    /**
     * Default constructor.
     * Uses compiler's implicit default constructor.
     */
    public Material()
    {
        // Empty constructor for javadoc clarity
    }

    /**
     * Sets the diffuse reflection coefficient using a Double3 value.
     * @param kA the diffuse reflection coefficient as Double3
     * @return this Material object for method chaining
     */
    public Material setKd(Double3 kA)
    {
        this.kA = kA;
        return this;
    }

    /**
     * Sets the diffuse reflection coefficient using a single double value.
     * The value will be applied to all RGB components equally.
     *
     * @param kA the diffuse reflection coefficient as double
     * @return this Material object for method chaining
     */
    public Material setKd(double kA)
    {
        this.kA = new Double3(kA);
        return this;
    }


    public Material setShininess(int shininess) {
        this.shininess = shininess;
        return this;
    }
}