package renderer;

import primitives.Point;
import primitives.Ray;
import primitives.Vector;
import primitives.Util;

/**
 * Camera class implementing the Builder pattern.
 * Supports configuring camera parameters flexibly, including different ways to set the direction.
 */
public class Camera {

    private Point location;
    private Vector vTo;
    private Vector vUp;
    private Vector vRight;
    private double vpDistance;
    private double vpWidth;
    private double vpHeight;
    private int resolutionX;
    private int resolutionY;

    /**
     * Returns a new Builder instance for creating a Camera.
     *
     * @return Builder instance
     */
    public static Builder getBuilder() {
        return new Builder();
    }

    /**
     * Private constructor used by the Builder.
     *
     * @param builder the builder instance
     */
    private Camera(Builder builder) {
        this.location = builder.location;
        this.vTo = builder.vTo.normalize();
        this.vUp = builder.vUp.normalize();
        this.vpDistance = builder.vpDistance;
        this.vpWidth = builder.vpWidth;
        this.vpHeight = builder.vpHeight;
        this.resolutionX = builder.resolutionX;
        this.resolutionY = builder.resolutionY;
        this.vRight = vTo.crossProduct(vUp).normalize();
    }

    /**
     * Builder class for Camera.
     */
    public static class Builder {
        private Point location;
        private Vector vTo;
        private Vector vUp;
        private double vpDistance;
        private double vpWidth;
        private double vpHeight;
        private int resolutionX;
        private int resolutionY;

        /**
         * Sets the direction using a target point only.
         * Assumes the default "up" vector is (0, 1, 0).
         *
         * @param target the point to look at
         * @return the builder
         */
        public Builder setDirection(Point target) {
            return setDirection(target, new Vector(0, 1, 0));
        }

        /**
         * Sets the location of the camera.
         *
         * @param location camera position
         * @return the builder
         */
        public Builder setLocation(Point location) {
            this.location = location;
            return this;
        }

        /**
         * Sets the direction using vTo and vUp vectors.
         *
         * @param vTo the direction vector
         * @param vUp the up vector
         * @return the builder
         */
        public Builder setDirection(Vector vTo, Vector vUp) {
            this.vTo = vTo;
            this.vUp = vUp;
            return this;
        }

        /**
         * Sets the direction using a target point and an up vector.
         * Calculates vTo based on the location and target.
         *
         * @param target the point to look at
         * @param vUp    the up vector
         * @return the builder
         */
        public Builder setDirection(Point target, Vector vUp) {
            this.vTo = target.subtract(this.location).normalize();
            this.vUp = vUp.normalize();
            return this;
        }

        /**
         * Sets the view plane distance.
         *
         * @param vpDistance distance from camera to view plane
         * @return the builder
         */
        public Builder setVpDistance(double vpDistance) {
            this.vpDistance = vpDistance;
            return this;
        }

        /**
         * Sets the view plane size.
         *
         * @param vpWidth  width of the view plane
         * @param vpHeight height of the view plane
         * @return the builder
         */
        public Builder setVpSize(double vpWidth, double vpHeight) {
            this.vpWidth = vpWidth;
            this.vpHeight = vpHeight;
            return this;
        }

        /**
         * Sets the resolution of the view plane.
         *
         * @param resolutionX horizontal resolution (pixels)
         * @param resolutionY vertical resolution (pixels)
         * @return the builder
         */
        public Builder setResolution(int resolutionX, int resolutionY) {
            this.resolutionX = resolutionX;
            this.resolutionY = resolutionY;
            return this;
        }

        /**
         * Builds the Camera instance.
         *
         * @return the Camera
         */
        public Camera build() {
            // Normalize vTo and vUp אם לא מנורמלים (כדי להיות בטוחים)
            vTo = vTo.normalize();
            vUp = vUp.normalize();
            Vector right = vTo.crossProduct(vUp).normalize();
            vUp = right.crossProduct(vTo).normalize();


            return new Camera(this);
        }
    }

    /**
     * Constructs a ray through a specific pixel.
     *
     * @param nX number of horizontal pixels
     * @param nY number of vertical pixels
     * @param j  pixel column index
     * @param i  pixel row index
     * @return Ray through the specified pixel
     */
    public Ray constructRay(int nX, int nY, int j, int i) {
        Point pc = location.add(vTo.scale(vpDistance));
        double rY = vpHeight / nY;
        double rX = vpWidth / nX;
        double yI = -(i - (nY - 1) / 2.0) * rY;
        double xJ = (j - (nX - 1) / 2.0) * rX;

        Point pij = pc;
        if (!Util.isZero(xJ)) {
            pij = pij.add(vRight.scale(xJ));
        }
        if (!Util.isZero(yI)) {
            pij = pij.add(vUp.scale(yI));
        }

        return new Ray(location, pij.subtract(location));
    }
}
