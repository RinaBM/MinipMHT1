package renderer;

import primitives.Util;
import primitives.Point;
import primitives.Ray;
import primitives.Vector;
import primitives.Color;
import java.util.concurrent.atomic.AtomicInteger;
import scene.Scene;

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
    private ImageWriter imageWriter;
    private RayTracerBase rayTracer;
    private int nX; //resolutionX
    private int nY; // resolutionY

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
        nX =1;
        nY=1;

    }

    /**
     * Constructs a ray through a specific pixel.
     * @param nX number of horizontal pixels
     * @param nY number of vertical pixels
     * @param j  pixel column index
     * @param i  pixel row index
     * @return Ray through the specified pixel
     */
    public Ray constructRay(int nX, int nY, int j, int i)
    {
        Point pc = location.add(vTo.scale(vpDistance));
        double rY = vpHeight / nY;
        double rX = vpWidth / nX;

        double xJ = (j - (nX - 1) / 2.0) * rX;
        double yI = -(i - (nY - 1) / 2.0) * rY;

        Point pIJ = pc;
        if (!Util.isZero(xJ))
        {
            pIJ = pIJ.add(vRight.scale(xJ));
        }
        if (!Util.isZero(yI))
        {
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
        return this.nX;
    }

    /**
     * Returns the vertical resolution (number of pixels across the height).
     * @return the height in pixels
     */
    public int getHeight()
    {
        return this.nY;
    }

    /**
     * Clone the camera
     *
     * @return cloned Camera object
     */
    @Override
    public Camera clone()
    {
        try
        {
            Camera copy = (Camera) super.clone();

            // Deep copy of vectors and point
            if (location != null)
                copy.location = new Point(location);
            if (vTo != null)
                copy.vTo = new Vector(vTo);
            if (vUp != null)
                copy.vUp = new Vector(vUp);
            if (vRight != null)
                copy.vRight = new Vector(vRight);

            copy.rayTracer = this.rayTracer;
            copy.imageWriter = this.imageWriter;

            return copy;
        }
        catch (CloneNotSupportedException e)
        {
            Camera newCamera = new Camera();

            newCamera.location = (location != null) ? new Point(location) : null;
            newCamera.vTo = (vTo != null) ? new Vector(vTo) : null;
            newCamera.vUp = (vUp != null) ? new Vector(vUp) : null;
            newCamera.vRight = (vRight != null) ? new Vector(vRight) : null;
            newCamera.vpDistance = vpDistance;
            newCamera.vpWidth = vpWidth;
            newCamera.vpHeight = vpHeight;
            newCamera.nX = nX;
            newCamera.nY = nY;

            newCamera.rayTracer = this.rayTracer;
            newCamera.imageWriter = this.imageWriter;

            return newCamera;
        }
    }

    /**
     * Sets the ray tracer object directly.
     *
     * @param rayTracer an object of type RayTracerBase
     * @return the Camera itself
     */
    public Camera setRayTracer(RayTracerBase rayTracer)
    {
        if (rayTracer == null)
        {
            throw new IllegalArgumentException("RayTracer cannot be null");
        }
        this.rayTracer = rayTracer;
        return this;
    }

    /**
    /**
     * Renders the image by tracing rays for each pixel.
     * This method loops over all the pixels in the view plane
     * and calls castRay to calculate and color each pixel.
     *
     * @return the Camera object for method chaining.
     */
    public Camera renderImage()
    {
        int nY = this.nY;
        int nX = this.nX;

        final AtomicInteger row = new AtomicInteger(0);

        Thread[] threads = new Thread[threadsCount];

        for (int i = 0; i < threadsCount; i++) {
            threads[i] = new Thread(() -> {
                for (int y = row.getAndIncrement(); y < nY; y = row.getAndIncrement())
                {
                    for (int x = 0; x < nX; x++)
                    {
                        Ray ray = constructRay(nX, nY, x, y); // מחליף ל-constructRayThroughPixel אם זה השם שלך
                        Color color = rayTracer.traceRay(ray);
                        imageWriter.writePixel(x, y, color);
                    }
                }
            });
            threads[i].start();
        }

        for (Thread thread : threads)
        {
            try
            {
                thread.join();
            } catch (InterruptedException e)
            {
                throw new RuntimeException(e);
            }
        }

        return this;
    }





    /**
     * Draws a grid on the image.
     * The grid will only color the lines, leaving the other pixels unchanged.
     * The grid lines are drawn at regular intervals.
     *
     * @param color the color of the grid lines
     * @param interval the interval between grid lines
     * @return the Camera object itself
     */
    public Camera printGrid(int interval,Color color)
    {
        for (int i = 0; i < nY; i++)
        {
            for (int j = 0; j < nX; j++)
            {
                // Draw vertical lines at regular intervals
                if (j % interval == 0)
                {
                    imageWriter.writePixel(j, i, color);
                }
                // Draw horizontal lines at regular intervals
                else if (i % interval == 0)
                {
                    imageWriter.writePixel(j, i, color);
                }
            }
        }

        // Return the Camera object for chaining
        return this;
    }


    /**
     * Write the image to file
     *
     * @param fileName the name of the file (without extension)
     * @return the Camera object itself
     */
    public Camera writeToImage(String fileName)
    {
        imageWriter.writeToImage(fileName);
        return this;
    }

    /**
     * Casts a ray through a specific pixel and calculates the color.
     * This method is called for each pixel in the view plane.
     *
     * @param j pixel column index
     * @param i pixel row index
     */
    private void castRay(int j, int i)
    {
        // Construct a ray through the pixel
        Ray ray = constructRay(nX, nY, j, i);

        // Calculate the color by tracing the ray
        Color color = rayTracer.traceRay(ray);

        if (color == null)
        {
            color = Color.BLACK; // הגנה מפני null
        }
        // Write the color to the image
        imageWriter.writePixel(j, i, color);
    }

    /**
     * Sets the ImageWriter for the camera.
     *
     * @param imageWriter the ImageWriter object
     * @return the Camera object itself (for chaining)
     */
    public Camera setImageWriter(ImageWriter imageWriter)
    {
        if (imageWriter == null) {
            throw new IllegalArgumentException("ImageWriter cannot be null");
        }
        this.imageWriter = imageWriter;
        return this;
    }


    //////////////////////////////
    /**
     * Builder class for Camera.
     */
    public static class Builder
    {
        private final Camera camera;

        /**
         * Default Builder constructor
         */
        public Builder()
        {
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
         * @param nX horizontal resolution (pixels)
         * @param nY vertical resolution (pixels)
         * @return the builder
         */
        public Builder setResolution(int nX, int nY)
        {

            if (nX <= 0 || nY <= 0)
            {
                throw new IllegalArgumentException("Resolution values must be positive");
            }

            camera.nX = nX;
            camera.nY = nY;

            camera.imageWriter = new ImageWriter(nX, nY);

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
            if (camera.location == null)
            {
                throw new java.util.MissingResourceException("Missing location", "Camera", "location");
            }
            if (camera.vTo == null || camera.vUp == null || camera.vRight ==null)
            {
                if (camera.vTo == null || camera.vUp == null)
                {
                    throw new java.util.MissingResourceException("Missing direction vectors", "Camera", "vTo/vUp");
                }

                if (camera.vRight == null)
                {
                    camera.vRight = camera.vTo.crossProduct(camera.vUp).normalize();
                }
            }
            if (camera.vpWidth == 0 || camera.vpHeight == 0 || camera.vpDistance == 0)
            {
                throw new java.util.MissingResourceException("Missing view plane parameters", "Camera", "vpWidth/vpHeight/vpDistance");
            }

            // Calculate right vector and normalize all vectors
            camera.vRight = camera.vTo.crossProduct(camera.vUp).normalize();
            camera.vUp = camera.vRight.crossProduct(camera.vTo).normalize();


            // Return a copy of the camera
            return camera.clone();
        }

        public Builder setRayTracer(Scene scene, RayTracerType rayTracerType)
        {
            if (rayTracerType == RayTracerType.SIMPLE)
            {
                camera.rayTracer = new SimpleRayTracer(scene);
            } else
            {
                camera.rayTracer = null;
            }
            return this;
        }
    }



    //#########threads##########
    private int threadsCount = 1;
    public Camera setMultithreading(int threads)
    {
        this.threadsCount = threads;
        return this;
    }


}