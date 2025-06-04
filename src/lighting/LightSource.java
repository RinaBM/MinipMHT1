package lighting;
import primitives.Color;
import primitives.Point;
import primitives.Vector;

public interface LightSource
{
    /**
     * Getter for the intensity field.
     * @return the intensity of the light
     */
    Color getIntensity(Point p);
    /**
     * Getter for the vector from the light source to a p.
     * @param p the p to which the vector is calculated
     * @return the vector from the light source to the p
     */
    Vector getL(Point p);

    double getDistance(Point point);
}


