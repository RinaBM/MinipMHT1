package renderer;

import primitives.Point;
import primitives.Ray;
import primitives.Vector;

import static primitives.Util.isZero;

/**
 * The Blackboard class represents a virtual sampling grid
 * for generating multiple rays for soft shadow calculations.
 */
public class BlackBoard {

    private final int res; // grid resolution (sqrt of ray count)
    private final double size; // side size of the board (light radius)
    private final Vector vUp;
    private final Vector vRight;
    private final Vector vTo;
    private final Point p0; // light position

    /**
     * Constructs a BlackBoard instance.
     *
     * @param res  resolution of the grid (sqrt of total rays)
     * @param size size of the sampling board (light radius)
     * @param vTo  direction from light to surface point
     *llel to vTo)
     * @param p0   center point of the board (light position)
     */
    public BlackBoard(int res, double size, Vector vTo, Vector unused_vUp, Point p0) {
        this.res = res;
        this.size = size;
        this.vTo = vTo.normalize();

        // נבחר וקטור עזר שלא מקביל ל־vTo
        Vector temp = Math.abs(vTo.dotProduct(Vector.AXIS_Y)) < 0.9 ? Vector.AXIS_Y : Vector.AXIS_Z;

        // בונים מערכת מאונכת
        this.vRight = this.vTo.crossProduct(temp).normalize();
        this.vUp = this.vRight.crossProduct(this.vTo).normalize();
        this.p0 = p0;
    }


    /**
     * Constructs a ray from the board to the surface point (p).
     * Skips rays outside the circular light radius.
     *
     * @param j column in the board
     * @param i row in the board
     * @param p surface point to connect
     * @return Ray from board to p or null if outside
     */
    public Ray constructRay(int j, int i, Point p) {
        double pixelSize = size / res;
        double xOffset = (j - (res - 1) / 2.0) * pixelSize;
        double yOffset = (i - (res - 1) / 2.0) * pixelSize;

        Point pij = p0;
        if (!isZero(xOffset)) pij = pij.add(vRight.scale(xOffset));
        if (!isZero(yOffset)) pij = pij.add(vUp.scale(yOffset));

        if (pij.distance(p0) > size / 2) return null;

        Vector dir = p.subtract(pij);
        if (isZero(dir.lengthSquared())) return null;

        return new Ray(pij, dir);
    }
}
