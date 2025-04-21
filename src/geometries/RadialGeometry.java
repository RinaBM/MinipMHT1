package geometries;
// bla bla bla

/**
 * RadialGeometry is an abstract class representing all geometries with a radius,
 * such as Sphere, Tube, and Cylinder.
 * It includes the radius and radius squared fields as final, making the class immutable.
 **/
public abstract class RadialGeometry extends Geometry {
    final double radius;
    final double radiusSquared;

    /**
     * Constructs a RadialGeometry with the given radius.
     *
     * @param radius the radius of the radial geometry
     */
    public RadialGeometry(double radius) {
        this.radius = radius;
        this.radiusSquared = radius * radius;
    }
}
