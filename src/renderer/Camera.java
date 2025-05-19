package renderer;
import primitives.Point;
import primitives.Ray;
import primitives.Vector;
import primitives.Util;

/**
 * Camera class implementing the Builder pattern.
 * Supports configuring camera parameters flexibly, including different ways to set the direction.
 */
public class Camera implements Cloneable
{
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
    public static Builder getBuilder()
    {
        return new Builder();
    }

    /**
     * Private constructor used by the Builder.
     */
    private Camera()
    {
        location = null;
        vTo = null;
        vUp = null;
        vRight = null;
    }

    /**
     * Constructs a ray through a specific pixel.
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

        double xJ = (j - (nX - 1) / 2.0) * rX;
        double yI = -(i - (nY - 1) / 2.0) * rY;

        Point pIJ = pc;
        if (!Util.isZero(xJ)) {
            pIJ = pIJ.add(vRight.scale(xJ));
        }
        if (!Util.isZero(yI)) {
            pIJ = pIJ.add(vUp.scale(yI));
        }

        Vector dir = pIJ.subtract(location).normalize();
        return new Ray(location, dir);
    }

    /**
     * Returns the horizontal resolution (number of pixels across the width).
     *
     * @return the width in pixels
     */
    public int getWidth()
    {
        return this.resolutionX;
    }

    /**
     * Returns the vertical resolution (number of pixels across the height).
     * @return the height in pixels
     */
    public int getHeight()
    {
        return this.resolutionY;
    }

    /**
     * Clone the camera
     *
     * @return cloned Camera object
     */
    @Override
    protected Camera clone() {
        try {
            return (Camera) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Camera clone not supported", e);
        }
    }

    /**
     * Builder class for Camera.
     */
    public static class Builder
    {
        private final Camera camera;

        /**
         * Default Builder constructor
         */
        public Builder() {
            this.camera = new Camera();
        }

        /**
         * Sets the direction using a target point only.
         * Assumes the default "up" vector is (0, 1, 0).
         *
         * @param target the point to look at
         * @return the builder
         */
        public Builder setDirection(Point target)
        {
            return setDirection(target, new Vector(0, 1, 0));
        }

        /**
         * Sets the location of the camera.
         *
         * @param location camera position
         * @return the builder
         */
        public Builder setLocation(Point location)
        {
            if (location == null)
            {
                throw new IllegalArgumentException("Location cannot be null");
            }
            camera.location = location;
            return this;
        }

        /**
         * Sets the direction using vTo and vUp vectors.
         *
         * @param vTo the direction vector
         * @param vUp the up vector
         * @return the builder
         */
        public Builder setDirection(Vector vTo, Vector vUp)
        {
            if (vTo == null || vUp == null)
            {
                throw new IllegalArgumentException("Direction vectors cannot be null");
            }
            camera.vTo = vTo.normalize();
            camera.vUp = vUp.normalize();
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
        public Builder setDirection(Point target, Vector vUp)
        {
            if (target == null || vUp == null)
            {
                throw new IllegalArgumentException("Target or up vector cannot be null");
            }
            if (camera.location == null)
            {
                throw new IllegalArgumentException("Camera location must be set before setting direction with target");
            }
            camera.vTo = target.subtract(camera.location).normalize();
            camera.vUp = vUp.normalize();
            return this;
        }

        /**
         * Sets the view plane distance.
         *
         * @param vpDistance distance from camera to view plane
         * @return the builder
         */
        public Builder setVpDistance(double vpDistance)
        {
            if (vpDistance <= 0)
            {
                throw new IllegalArgumentException("View plane distance must be positive");
            }
            camera.vpDistance = vpDistance;
            return this;
        }

        /**
         * Sets the view plane size.
         *
         * @param vpWidth  width of the view plane
         * @param vpHeight height of the view plane
         * @return the builder
         */
        public Builder setVpSize(double vpWidth, double vpHeight)
        {
            if (vpWidth <= 0 || vpHeight <= 0)
                throw new IllegalArgumentException("View plane size must be positive");
            camera.vpWidth = vpWidth;
            camera.vpHeight = vpHeight;
            return this;
        }

        /**
         * Sets the resolution of the view plane.
         * @param resolutionX horizontal resolution (pixels)
         * @param resolutionY vertical resolution (pixels)
         * @return the builder
         */
        public Builder setResolution(int resolutionX, int resolutionY)
        {
            if (resolutionX <= 0 || resolutionY <= 0)
            {
                throw new IllegalArgumentException("Resolution values must be positive");
            }
            camera.resolutionX = resolutionX;
            camera.resolutionY = resolutionY;
            return this;
        }

        /**
         * Builds the Camera instance.
         * Validates all required fields are set and calculates right vector.
         * @return the Camera
         */
        public Camera build()
        {
            // Check that required fields are set
            if (camera.location == null) {
                throw new java.util.MissingResourceException("Missing location", "Camera", "location");
            }
            if (camera.vTo == null || camera.vUp == null) {
                throw new java.util.MissingResourceException("Missing direction vectors", "Camera", "vTo/vUp");
            }
            if (camera.vpWidth == 0 || camera.vpHeight == 0 || camera.vpDistance == 0) {
                throw new java.util.MissingResourceException("Missing view plane parameters", "Camera", "vpWidth/vpHeight/vpDistance");
            }

            // Calculate right vector and normalize all vectors
            camera.vRight = camera.vTo.crossProduct(camera.vUp).normalize();
            camera.vUp = camera.vRight.crossProduct(camera.vTo).normalize();

            // Return a copy of the camera
            return camera.clone();
        }
    }
}