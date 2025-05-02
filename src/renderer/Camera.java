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


    }
}
