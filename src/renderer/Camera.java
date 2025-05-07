package renderer;

import primitives.Color;
import primitives.Point;
import primitives.Ray;
import primitives.Vector;
import primitives.Util;
import scene.Scene;

/**
 * Camera class implementing the Builder pattern.
 * Supports configuring camera parameters flexibly, including different ways to set the direction.
 */
public class Camera implements Cloneable {
    private ImageWriter imageWriter;
    private RayTracerBase rayTracer;
    private int nX = 1;
    private int nY = 1;

    private Point location;
    private Vector vTo;
    private Vector vUp;
    private Vector vRight;
    private double vpDistance;
    private double vpWidth;
    private double vpHeight;

    /**
     * Returns a new Builder instance for creating a Camera.
     *
     * @return Builder instance
     */
    public static Builder getBuilder() {
        return new Builder();
    }

    private Camera(Builder builder) {
        this.location = builder.location;
        this.vTo = builder.vTo.normalize();
        this.vUp = builder.vUp.normalize();
        this.vRight = vTo.crossProduct(vUp).normalize();
        this.vUp = vRight.crossProduct(vTo).normalize();
        this.vpDistance = builder.vpDistance;
        this.vpWidth = builder.vpWidth;
        this.vpHeight = builder.vpHeight;
        this.nX = builder.nX;
        this.nY = builder.nY;
        this.imageWriter = builder.imageWriter;
        this.rayTracer = builder.rayTracer;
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
        private int nX = 1;
        private int nY = 1;
        private ImageWriter imageWriter;
        private RayTracerBase rayTracer;

        public Builder setLocation(Point location) {
            this.location = location;
            return this;
        }

        public Builder setDirection(Vector vTo, Vector vUp) {
            this.vTo = vTo;
            this.vUp = vUp;
            return this;
        }

        public Builder setDirection(Point target, Vector vUp) {
            this.vTo = target.subtract(this.location).normalize();
            this.vUp = vUp.normalize();
            return this;
        }

        public Builder setVpDistance(double vpDistance) {
            this.vpDistance = vpDistance;
            return this;
        }

        public Builder setVpSize(double vpWidth, double vpHeight) {
            if (vpWidth <= 0 || vpHeight <= 0)
                throw new IllegalArgumentException("View plane size must be positive");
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
            if (resolutionX <= 0 || resolutionY <= 0) {
                throw new IllegalArgumentException("Resolution values must be positive");
            }
            this.nX = resolutionX;
            this.nY = resolutionY;
            return this;
        }

        /**
         * Sets the ray tracer for the camera.
         *
         * @param scene        the scene for tracing
         * @param rayTracerType type of ray tracer
         * @return the builder
         */
        public Builder setRayTracer(Scene scene, RayTracerType rayTracerType) {
            if (rayTracerType == RayTracerType.SIMPLE) {
                this.rayTracer = new SimpleRayTracer(scene);
            } else {
                this.rayTracer = null;
            }
            return this;
        }

        public Camera build() {
            if (nX <= 0 || nY <= 0) {
                throw new IllegalArgumentException("Resolution must be positive");
            }
            this.imageWriter = new ImageWriter(nX, nY);
            if (this.rayTracer == null) {
                this.rayTracer = new SimpleRayTracer(new Scene("Default Scene"));
            }
            return new Camera(this);
        }
    }

    /**
     * Constructs a ray through a specific pixel.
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

    public int getWidth() { return this.nX; }

    public int getHeight() { return this.nY; }

    /**
     * Renders the image (currently not implemented).
     *
     * @return the camera instance
     */
    public Camera renderImage() {
        throw new UnsupportedOperationException("renderImage() not implemented yet");
    }

    /**
     * Prints a grid on the image (currently not implemented).
     *
     * @param interval spacing between grid lines
     * @param color    color of the grid lines
     * @return the camera instance
     */
    public Camera printGrid(int interval, Color color) {
        throw new UnsupportedOperationException("printGrid() not implemented yet");
    }

    /**
     * Writes the image to a file.
     *
     * @param filename name of the file (without extension)
     * @return the camera instance
     */
    public Camera writeToImage(String filename) {
        imageWriter.writeToImage(filename);
        return this;
    }
}
