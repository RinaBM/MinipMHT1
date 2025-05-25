package renderer;

import primitives.Color;
import primitives.Ray;
import scene.Scene;
import primitives.Point;

/**
 * SimpleRayTracer is a basic ray tracer implementation that supports
 * ambient light only. It traces rays and determines their resulting color
 * based on the closest intersection and the ambient light in the scene.
 */
public class SimpleRayTracer extends RayTracerBase
{

    /**
     * Constructor for SimpleRayTracer.
     * Initializes the ray tracer with the provided scene.
     *
     * @param scene the scene to render
     */

    public SimpleRayTracer(Scene scene)
    {
        super(scene);
    }

    /**
     * Traces a single ray through the scene.
     * Returns the background color if there are no intersections.
     * Otherwise, returns the ambient light at the closest intersection point.
     *
     * @param ray the ray to trace
     * @return the resulting color for the ray
     */

    @Override
    public Color traceRay(Ray ray)
    {
        var intersections = scene.geometries.findIntersections(ray);
        if (intersections == null || intersections.isEmpty())
        {
            return scene.background;
        }
        Point closestPoint = ray.findClosestPoint(intersections);
        return calcColor(closestPoint);
    }

    /**
     * Calculates the color at a given point.
     * In this implementation, it returns only the ambient light.
     *
     * @param point the point on the geometry
     * @return the color at the point (ambient light)
     */

    private Color calcColor(Point point)
    {
        return scene.ambientLight.getIntensity();
    }


}
