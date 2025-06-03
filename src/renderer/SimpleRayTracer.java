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
     * Calculates local lighting effects (diffuse + specular) at the intersection point.
     * Iterates over all light sources, applies setLightSource, checks ktr and adds
     * contributions from visible light sources only.
     *
     * @param intersection the intersection data containing geometry, point, material
     * @param k the global attenuation coefficient
     * @return the resulting local color
     */
    private Color calcColorLocalEffects(Intersection intersection, Double3 k) {
        Color color = intersection.geometry.getEmission();

        for (LightSource light : scene.lights) {
            if (!setLightSource(intersection, light)) continue;

            Double3 ktr = transparency(intersection);
            if (ktr.product(k).lowerThan(MIN_CALC_COLOR_K)) continue;

            Color iL = light.getIntensity(intersection.point).scale(ktr);
            color = color.add(iL.scale(
                    calcDiffusive(intersection).add(calcSpecular(intersection))
            ));
        }

        return color;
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
                    color = color.add(calcColorLocalEffects(intersection, Double3.ONE));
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

    private Double3 transparency(Intersection intersection) {
        Vector lightDir = intersection.l.scale(-1); // light to point
        Vector offset = intersection.normal.scale(intersection.vNormal > 0 ? DELTA : -DELTA);
        Point movedPoint = intersection.point.add(offset);
        Ray lightRay = new Ray(movedPoint, lightDir);

        List<Intersection> intersections = scene.geometries.calculateIntersections(lightRay);
        if (intersections == null) return Double3.ONE;

        Double3 ktr = Double3.ONE;
        for (Intersection i : intersections) {
            if (ktr.lowerThan(MIN_CALC_COLOR_K))
                return Double3.ZERO;
            ktr = ktr.product(i.material.kT);
        }

        return ktr;
    }



}