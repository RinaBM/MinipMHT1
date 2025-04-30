package renderer;
import static primitives.Util.isZero;
import primitives.Point;
import primitives.Ray;
import primitives.Vector;

public class Camera implements Cloneable
{

    // Position of the camera
    private Point location;

    // Direction vectors
    private Vector vTo;
    private Vector vUp;
    private Vector vRight;

    // View Plane attributes
    private double height   =0.0;
    private double width    =0.0;
    private double distance =0.0;

    // Resolution (amount of pixels)
    private int nX = 0;
    private int nY = 0;

    /**
     * Default constructor.
     */
    private Camera(){};

    /**
     * Returns a new Builder to configure the Camera.
     *
     * @return Builder instance
     */
    public static Builder getBuilder()
    {
        return new Builder();
    }

    /**
     * Constructs a ray through a given pixel (currently unimplemented).
     *
     * @param nX amount of pixels in X direction (width)
     * @param nY amount of pixels in Y direction (height)
     * @param j pixel column index
     * @param i pixel row index
     * @return Ray through the pixel (currently null)
     */
    public Ray constructRay(int nX, int nY, int j, int i)
    {
        return null; // To be implemented later
    }



    /**
     * Builder class for Camera.
     */
    public static class Builder
    {
        //final
        private Camera camera;

        /**
         * Default constructor: initializes a new Camera.
         */
        public Builder()
        {
            camera = new Camera();
        }

        /**
         * Constructor with existing Camera object.
         *
         * @param camera existing Camera to configure
         */
        public Builder(Camera camera)
        {
            this.camera = camera;
        }

        /**
         * Sets the location of the camera.
         * @param location the camera location
         * @return this Builder instance
         */
        public Builder setLocation(Point location)
        {
            if (location == null)
                throw new IllegalArgumentException("Location cannot be null");
            camera.location = location;
            return this;
        }

        /**
         * Sets the direction vectors of the camera.
         * @param to the forward direction vector
         * @param up the upward direction vector
         * @return this Builder instance
         */
        public Builder setDirection(Vector to, Vector up)
        {
            if (to == null || up == null)
                throw new IllegalArgumentException("Direction vectors cannot be null");
            camera.vTo = to.normalize();
            camera.vUp = up.normalize();
            if (!camera.vTo.isOrthogonal(camera.vUp))
                throw new IllegalArgumentException("vTo and vUp must be orthogonal");
            camera.vRight = camera.vTo.crossProduct(camera.vUp).normalize();
            return this;
        }


        /**
         * Sets the camera direction using a target point and an up vector.
         * @param target the point the camera is looking at
         * @param up the upward direction vector
         * @return this Builder instance
         */
        public Builder setDirection(Point target, Vector up)
        {
            if (camera.location == null)
                throw new IllegalArgumentException("Location must be set before setting direction");
            if (target == null || up == null)
                throw new IllegalArgumentException("Target and up vectors cannot be null");
            return setDirection(target.subtract(camera.location), up);
        }

        /**
         * Sets the camera direction using only a target point.
         * @param target the point the camera is looking at
         * @return this Builder instance
         */
        public Builder setDirection(Point target)
        {
            if (camera.location == null)
                throw new IllegalArgumentException("Location must be set before setting direction");
            if (target == null)
                throw new IllegalArgumentException("Target point cannot be null");
            return setDirection(target, new Vector(0, 1, 0));
        }

        /**
         * Sets the view plane size.
         * @param width the width of the view plane
         * @param height the height of the view plane
         * @return this Builder instance
         */
        public Builder setVpSize(double width, double height)
        {
            if (width <= 0 || height <= 0)
                throw new IllegalArgumentException("Width and height must be positive");
            camera.width = width;
            camera.height = height;
            return this;
        }

        /**
         * Sets the distance between the camera and the view plane.
         * @param distance the distance to set
         * @return this Builder instance
         */
        public Builder setVpDistance(double distance)
        {
            if (distance <= 0)
                throw new IllegalArgumentException("Distance must be positive");
            camera.distance = distance;
            return this;
        }

        /**
         * Sets the resolution of the view plane.
         * @param nX number of pixels in width
         * @param nY number of pixels in height
         * @return this Builder instance
         */
        public Builder setResolution(int nX, int nY)
        {
            if (nX <= 0 || nY <= 0)
                throw new IllegalArgumentException("Resolution values must be positive");
            camera.nX = nX;
            camera.nY = nY;
            return this;
        }

        /**
         * Finalizes the building process and returns the constructed Camera.
         * @return a new Camera object
         */
        public Camera build()
        {
            if (camera.location == null || camera.vTo == null || camera.vUp == null ||
                    camera.width == 0.0 || camera.height == 0.0 || camera.distance == 0.0)
                throw new java.util.MissingResourceException("Missing fields for building Camera", "Camera", "Field missing");
            try
            {
                return (Camera) camera.clone();
            } catch (CloneNotSupportedException e)
            {
                throw new RuntimeException("Clone not supported", e);
            }
        }

    }
}
