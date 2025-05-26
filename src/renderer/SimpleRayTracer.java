package renderer;
import java.util.List;
import primitives.Color;
import primitives.Ray;
import scene.Scene;
import primitives.Point;
import geometries.Intersectable. Intersection;


public class SimpleRayTracer extends RayTracerBase
{

    public SimpleRayTracer(Scene scene)
    {
        super(scene);
    }


    @Override
    public Color traceRay(Ray ray)
    {
        List<Intersection> intersections = scene.geometries.calculateIntersections(ray);
        Intersection closest = ray.findClosestIntersection(intersections);

        if (closest == null) {
            return Color.BLACK; // תמיד החזר שחור אם אין intersection
        } else {
            return calcColor(closest);
        }
    }


    private Color calcColor(Intersection intersection)
    {
        Color baseColor = intersection.geometry.getEmission(); // צבע זרחני

        // אם אין emission, השתמש בשחור
        if (baseColor == null)
        {
            baseColor = Color.BLACK;
        }

        // הוספת תאורה סביבתית
        if (scene.ambientLight != null)
        {
            Color ambientLight = scene.ambientLight.getIntensity();
            Color ambientReflection = ambientLight.scale(intersection.geometry.getMaterial().kA);
            baseColor = baseColor.add(ambientReflection);
        }

        return baseColor;
    }

}
