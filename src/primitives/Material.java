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

    public Double3 kD = Double3.ZERO; // Diffuse reflection coefficient
    public Double3 kS = Double3.ZERO; // Specular reflection coefficient
    public Double3 kT = Double3.ZERO; // Transparency coefficient
    public Double3 kR = Double3.ZERO; // Reflection coefficient
    public Double3 kA = Double3.ZERO; // Ambient reflection coefficient
    public int shininess = 0;         // Shininess factor

    /** Sets diffuse reflection coefficient */
    public Material setKD(Double3 kD) {
        this.kD = kD;
        return this;
    }

    /** Sets diffuse reflection coefficient from double */
    public Material setKD(double kD) {
        this.kD = new Double3(kD);
        return this;
    }

    /** Sets specular reflection coefficient */
    public Material setKS(Double3 kS) {
        this.kS = kS;
        return this;
    }

    /** Sets specular reflection coefficient from double */
    public Material setKS(double kS) {
        this.kS = new Double3(kS);
        return this;
    }

    /** Sets transparency coefficient */
    public Material setKt(Double3 kT) {
        this.kT = kT;
        return this;
    }

    /** Sets transparency coefficient from double */
    public Material setKt(double kT) {
        this.kT = new Double3(kT);
        return this;
    }

    /** Sets reflection coefficient */
    public Material setKr(Double3 kR) {
        this.kR = kR;
        return this;
    }

    /** Sets reflection coefficient from double */
    public Material setKr(double kR) {
        this.kR = new Double3(kR);
        return this;
    }

    /** Sets ambient reflection coefficient */
    public Material setKa(Double3 kA) {
        this.kA = kA;
        return this;
    }

    /** Sets ambient reflection coefficient from double */
    public Material setKa(double kA) {
        this.kA = new Double3(kA);
        return this;
    }



    public Material setShininess(int shininess) {
        this.shininess = shininess;
        return this;
    }
}