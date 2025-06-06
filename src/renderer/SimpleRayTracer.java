package renderer;
import java.util.List;
import primitives.*;
import lighting.LightSource;
import scene.Scene;
import geometries.Intersectable.Intersection;

import static primitives.Util.alignZero;

public class SimpleRayTracer extends RayTracerBase
{
    private static final double MIN_CALC_COLOR_K = 0.001;


    public SimpleRayTracer(Scene scene)
    {
        super(scene);
    }

    /** Prepares intersection data with view direction and returns true if lighting is relevant. */
    private boolean preprocessIntersection(Intersection intersection, Vector v)
    {
        intersection.v = v;
        intersection.normal = intersection.geometry.getNormal(intersection.point); // ← חשוב!
        intersection.vNormal = alignZero(intersection.v.dotProduct(intersection.normal));
        return intersection.vNormal != 0;
    }


    /**
     * Sets the light source data on the intersection and returns whether lighting is relevant.
     * @param intersection the intersection object
     * @param light        the light source affecting this point
     * @return true if lighting should be applied, false if ignored due to invalid angle
     */
    private boolean setLightSource(Intersection intersection, LightSource light) {
        intersection.light = light;
        intersection.l = light.getL(intersection.point);
        intersection.lNormal = alignZero(intersection.l.dotProduct(intersection.normal));
        return intersection.lNormal * intersection.vNormal > 0;
    }

    /**
     * Calculates the specular (mirror-like) reflection component of the light at the intersection point,
     * based on the Phong reflection model using the view direction and light direction.
     * @param intersection the intersection data containing normal, light direction, and material
     * @return the specular intensity as a Double3 value
     */
    private Double3 calcSpecular(Intersection intersection) {
        Vector r = intersection.normal.scale(intersection.lNormal).subtract(intersection.l);
        double minusVR = alignZero(intersection.v.scale(-1).dotProduct(r));
        if (minusVR <= 0) return Double3.ZERO;

        return intersection.material.kS.scale(Math.pow(minusVR, intersection.material.shininess));
    }

    /**
     * Calculates the diffusive (matte) reflection component of the light at the intersection point,
     * proportional to the cosine of the angle between the light direction and the surface normal.
     * @param intersection the intersection data containing normal, light direction, and material
     * @return the diffusive intensity as a Double3 value
     */
    private Double3 calcDiffusive(Intersection intersection) {
        return intersection.material.kD.scale(Math.abs(intersection.lNormal));
    }

    /**
     * Calculates the color at the intersection point based on local effects.
     * This method iterates through all the light sources in the scene
     * and calculates the diffuse and specular components of the color
     * at the intersection point.
     *
     * @param intersection - the intersection object containing the geometry and point of intersection
     * @return The color at the intersection point based on local effects.
     */

    private Color calcColorLocalEffects(Intersection intersection) {
        Color color = intersection.geometry.getEmission();
        for (LightSource lightSource : scene.lights) {
            // Set the light source for the intersection point
            if (setLightSource(intersection, lightSource)) {
                // Calculate the diffuse and specular components of the color
                Color iL = lightSource.getIntensity(intersection.point);
                color = color.add(iL.scale(calcDiffuse(intersection))).add(iL.scale(calcSpecular(intersection)));
            }
        }
        return color;
    }

    /**
     * Calculates the diffuse component of the color at the intersection point.
     * This method scales the diffuse coefficient of the material by the dot product of the light direction and the normal vector.
     *
     * @param intersection - the intersection object containing the geometry and point of intersection
     * @return The diffuse component of the color at the intersection point.
     */
    private Double3 calcDiffuse(Intersection intersection) {
        if (intersection == null || intersection.material == null)
            throw new IllegalArgumentException("intersection or material is null");
        if (intersection.lNormal > 0) {
            return intersection.material.kD.scale(intersection.lNormal);
        }
        return intersection.material.kD.scale(intersection.lNormal * (-1));
    }

    @Override
    public Color traceRay(Ray ray)
    {
        List<Intersection> intersections = scene.geometries.calculateIntersections(ray);
        Intersection closest = ray.findClosestIntersection(intersections);

        if (closest == null) {
            return Color.BLACK; // תמיד החזר שחור אם אין intersection
        } else {
            return calcColor(closest, ray);
        }
    }

    /**
     * Calculates the full color at the intersection point, combining emission,
     * ambient light, and local lighting effects (diffuse + specular).
     *
     * @param intersection the intersection to shade
     * @return the computed color at the point
     */

    private Color calcColor(Intersection intersection ,Ray ray)
    {
        Color color = intersection.geometry.getEmission();
        // Ambient light
        if (scene.ambientLight != null)
        {
            color = color.add(
                    scene.ambientLight.getIntensity().scale(intersection.material.kA)
            );
        }
        Vector v = ray.getDir();
        if (!preprocessIntersection(intersection, v))
        {
            return Color.BLACK;
        }
        if (scene.lights != null)
        {
            for (LightSource light : scene.lights)
            {
                if (setLightSource(intersection, light))
                {
                    color = color.add(calcColorLocalEffects(intersection));
                }
            }
        }
        return color;
    }

    /**
     * Computes transparency (ktr) from the intersection point to the light source.
     * Accumulates attenuation due to transparent geometries.
     *
     * @param intersection the evaluated intersection
     * @return transparency factor toward the light source
     */
    private static final double DELTA = 0.1;

}