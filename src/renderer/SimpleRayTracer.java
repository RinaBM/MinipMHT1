package renderer;

import primitives.Color;
import primitives.Ray;
import scene.Scene;
import primitives.Point;

public class SimpleRayTracer extends RayTracerBase
{

    public SimpleRayTracer(Scene scene)
    {
        super(scene);
    }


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

    private Color calcColor(Point point)
    {
        return scene.ambientLight.getIntensity();
    }


}
