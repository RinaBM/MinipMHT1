package renderer;

import primitives.Color;
import primitives.Ray;
import scene.Scene;

/**
 * Abstract class for ray tracing.
 * Contains the scene for which rays are traced.
 */
public abstract class RayTracerBase {
    /**
     * The scene to trace rays on.
     */
    protected final Scene scene;

    /**
     * Constructor that initializes the scene.
     *
     * @param scene the scene to trace rays in
     */
    public RayTracerBase(Scene scene) {
        this.scene = scene;
    }

    /**
     * Traces a ray and calculates its color.
     *
     * @param ray the ray to trace
     * @return the color calculated for the ray
     */
    public abstract Color traceRay(Ray ray);
}
