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
    private static final double DELTA = 0.1;

    public SimpleRayTracer(Scene scene)
    {
        super(scene);
    }

    @Override
    public Color traceRay(Ray ray)
    {
        List<Intersection> intersections = scene.geometries.calculateIntersections(ray);
        if (intersections == null || intersections.isEmpty()) {
            return scene.background != null ? scene.background : Color.BLACK;
        }

        Intersection closest = ray.findClosestIntersection(intersections);
        return calcColor(closest, ray);
    }

    /**
     * Calculates the color at a given point in the scene.
     */
    private Color calcColor(Intersection intersection, Ray ray) {
        if (!preprocessIntersection(intersection, ray.getDir())) {
            return Color.BLACK;
        }

        Color color = intersection.geometry.getEmission();

        // Ambient light
        if (scene.ambientLight != null) {
            color = color.add(scene.ambientLight.getIntensity().scale(intersection.material.kA));
        }

        // Add local effects (diffuse + specular from light sources)
        color = color.add(calcColorLocalEffects(intersection));

        return color;
    }

    /**
     * Preprocesses the intersection data for further calculations.
     */
    private boolean preprocessIntersection(Intersection intersection, Vector vector) {
        intersection.v = vector;
        intersection.normal = intersection.geometry.getNormal(intersection.point);
        intersection.vNormal = alignZero(intersection.v.dotProduct(intersection.normal));
        return !Util.isZero(intersection.vNormal);
    }

    /**
     * Sets the light source data on the intersection and returns whether lighting is relevant.
     */
    private boolean setLightSource(Intersection intersection, LightSource lightSource) {
        intersection.light = lightSource;
        intersection.l = lightSource.getL(intersection.point);
        intersection.lNormal = alignZero(intersection.l.dotProduct(intersection.normal));
        return alignZero(intersection.lNormal * intersection.vNormal) > 0;
    }

    /**
     * Calculates the color at the intersection point based on local effects.
     * This method iterates through all the light sources in the scene
     * and calculates the diffuse and specular components.
     */
    private Color calcColorLocalEffects(Intersection intersection) {
        Color color = Color.BLACK;

        if (scene.lights != null) {
            for (LightSource lightSource : scene.lights) {
                if (setLightSource(intersection, lightSource) && unshaded(intersection)) {
                    Color iL = lightSource.getIntensity(intersection.point);
                    color = color.add(iL.scale(calcDiffusive(intersection)))
                            .add(iL.scale(calcSpecular(intersection)));
                }
            }
        }
        return color;
    }

    /**
     * Calculates the specular (mirror-like) reflection component.
     */
    private Double3 calcSpecular(Intersection intersection) {
        Vector r = intersection.l.subtract(intersection.normal.scale(2 * intersection.lNormal));
        double minusVR = alignZero(intersection.v.scale(-1).dotProduct(r));
        if (minusVR <= 0) return Double3.ZERO;

        return intersection.material.kS.scale(Math.pow(minusVR, intersection.material.shininess));
    }

    /**
     * Calculates the diffusive (matte) reflection component.
     */
    private Double3 calcDiffusive(Intersection intersection) {
        return intersection.material.kD.scale(Math.abs(intersection.lNormal));
    }

    /**
     * Checks if a point is unshaded (not blocked) from a light source.
     */
    private boolean unshaded(Intersection intersection) {
        Vector pointToLight = intersection.l.scale(-1);
        Vector delta = intersection.normal.scale(intersection.lNormal < 0 ? DELTA : -DELTA);
        Ray shadowRay = new Ray(intersection.point.add(delta), pointToLight);

        List<Intersection> intersections = scene.geometries.calculateIntersections(shadowRay);
        if (intersections == null || intersections.isEmpty()) {
            return true;
        }

        double distanceLight = intersection.light.getDistance(intersection.point);

        for (Intersection i : intersections) {
            double distance = shadowRay.getP0().distance(i.point);
            if (alignZero(distanceLight - distance) > 0) {
                return false;
            }
        }
        return true;
    }
}