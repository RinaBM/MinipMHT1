package renderer;
import java.util.List;
import primitives.*;
import lighting.LightSource;
import scene.Scene;
import geometries.Intersectable.Intersection;

import static primitives.Util.alignZero;

public class SimpleRayTracer extends RayTracerBase
{
    /** Minimum coefficient threshold for recursion termination */
    private static final double MIN_CALC_COLOR_K = 0.001;
    private static final double DELTA = 0.1;
    /** Maximum recursion level for global effects calculation */
    private static final int MAX_CALC_COLOR_LEVEL = 10;
    /** Initial coefficient for global effects calculation */
    private static final Double3 INITIAL_K = Double3.ONE;


    public SimpleRayTracer(Scene scene)
    {
        super(scene);
    }

    /**
     * Finds the closest intersection point of a ray with scene geometries.
     */
    private Intersection findClosestIntersection(Ray ray) {
        List<Intersection> intersections = scene.geometries.calculateIntersections(ray);
        return intersections == null ? null : ray.findClosestIntersection(intersections);
    }

    /**
     * Calculates global effects (transparency and reflection).
     */
    private Color calcGlobalEffects(Intersection intersection, int level, Double3 k) {
        Color color = Color.BLACK;
        Material material = intersection.geometry.getMaterial();

        Double3 kr = material.kR;
        Double3 kkr = k.product(kr);
        if (!kkr.lowerThan(MIN_CALC_COLOR_K)) {
            // קרא עם intersection בלבד
            Ray reflectedRay = constructReflectedRay(intersection);
            color = color.add(calcGlobalEffect(reflectedRay, level, kr, kkr));
        }

        Double3 kt = material.kT;
        Double3 kkt = k.product(kt);
        if (!kkt.lowerThan(MIN_CALC_COLOR_K)) {
            // קרא עם intersection בלבד
            Ray refractedRay = constructRefractedRay(intersection);
            color = color.add(calcGlobalEffect(refractedRay, level, kt, kkt));
        }

        return color;
    }
    @Override
    public Color traceRay(Ray ray)
    {
        Intersection closestIntersection = findClosestIntersection(ray);
        return closestIntersection == null ?
                (scene.background != null ? scene.background : Color.BLACK) :
                calcColor(closestIntersection, ray);
    }


    /**
     * Preprocesses the intersection data for further calculations.
     */
    private boolean preprocessIntersection(Intersection intersection, Vector vector) {
        intersection.v = vector.normalize();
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
        private Color calcColorLocalEffects(Intersection intersection, Double3 k)
        {
            Color color = Color.BLACK;
            if (scene.lights != null) {
                for (LightSource lightSource : scene.lights) {
                    if (setLightSource(intersection, lightSource)) {
                        // שני לקריאה פשוטה ל-transparency
                        Double3 ktr = transparency(intersection);

                        // השתמשי ב-k בבדיקה
                        if (!(ktr.product(k).lowerThan(MIN_CALC_COLOR_K))) {
                            Color iL = lightSource.getIntensity(intersection.point).scale(ktr);
                            color = color.add(iL.scale(calcDiffusive(intersection)))
                                    .add(iL.scale(calcSpecular(intersection)));
                        }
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
    /**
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
            if (alignZero(distanceLight - distance) > 0 &&
                    i.geometry.getMaterial().kT.lowerThan(MIN_CALC_COLOR_K)) {
                return false;
            }
        }
        return true;
    }
    */


    /**
     * Calculates the color at a given point in the scene (for backward compatibility).
     */
    private Color calcColor(Intersection intersection, Ray ray) {
        if (!preprocessIntersection(intersection, ray.getDir()))
        {
            return Color.BLACK;
        }
        return calcColor(intersection, MAX_CALC_COLOR_LEVEL, INITIAL_K);
    }

    /**
     * Calculates the color at an intersection point with recursion support.
     */
    private Color calcColor(Intersection intersection, int level, Double3 k) {
        if (intersection.v == null) {
            Vector v = new Vector(0, 0, -1);
            if (!preprocessIntersection(intersection, v)) {
                return Color.BLACK;
            }
        }

        Color color = intersection.geometry.getEmission();

        if (scene.ambientLight != null) {
            color = color.add(scene.ambientLight.getIntensity().scale(intersection.geometry.getMaterial().kA));
        }

        // העבר את k למתודה
        color = color.add(calcColorLocalEffects(intersection, k));

        return level == 1 ? color : color.add(calcGlobalEffects(intersection, level, k));
    }


    /**
     * Constructs a reflected ray.
     */
    private Ray constructReflectedRay(Intersection intersection)
    {
        double vn = alignZero(intersection.v.dotProduct(intersection.normal));
        Vector r = intersection.v.add(intersection.normal.scale(-2 * vn));
        return new Ray(intersection.point, r, intersection.normal);
    }

    /**
     * Constructs a refracted ray.
     */
    private Ray constructRefractedRay(Intersection intersection) {
        return new Ray(intersection.point, intersection.v, intersection.normal);
    }
    /**
     * Calculates a single global effect (transparency or reflection).
     */
    private Color calcGlobalEffect(Ray ray, int level, Double3 kx, Double3 kkx)
    {
        Intersection intersection = findClosestIntersection(ray);
        return intersection == null ?
                (scene.background != null ? scene.background.scale(kx) : Color.BLACK.scale(kx)) :
                calcColor(intersection, level - 1, kkx).scale(kx);
    }

    /**
     * Calculates the transparency coefficient for shadow calculations.
     */
    private Double3 transparency(Intersection intersection) {
        Double3 ktr = Double3.ONE;
        Vector pointToLight = intersection.l.scale(-1);
        Vector delta = intersection.normal.scale(intersection.normal.dotProduct(pointToLight) > 0 ? DELTA : -DELTA);
        Ray lightRay = new Ray(intersection.point.add(delta), pointToLight);

        double lightDistance = intersection.light.getDistance(intersection.point);
        List<Intersection> intersections = scene.geometries.calculateIntersections(lightRay, lightDistance);

        if (intersections == null) {
            return Double3.ONE;
        }

        for (Intersection geoIntersection : intersections) {
            if (alignZero(geoIntersection.point.distance(intersection.point) - lightDistance) <= 0) {
                ktr = ktr.product(geoIntersection.geometry.getMaterial().kT);
                if (ktr.lowerThan(MIN_CALC_COLOR_K)) {
                    return Double3.ZERO;
                }
            }
        }
        return ktr;
    }
}