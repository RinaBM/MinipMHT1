package renderer;
import java.util.List;
import primitives.*;
import lighting.LightSource;
import scene.Scene;
import lighting.PointLight;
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

    @Override
    public Color traceRay(Ray ray)
    {
        Intersection closestIntersection = findClosestIntersection(ray);
        return closestIntersection == null ?
                (scene.background != null ? scene.background : Color.BLACK) :
                calcColor(closestIntersection, ray);
    }

    /**
     * Finds the closest intersection point of a ray with scene geometries.
     */
    private Intersection findClosestIntersection(Ray ray) {
        List<Intersection> intersections = scene.geometries.calculateIntersections(ray);
        return intersections == null ? null : ray.findClosestIntersection(intersections);
    }

    /**
     * Calculates the color at a given point in the scene (for backward compatibility).
     */
    private Color calcColor(Intersection intersection, Ray ray) {
        if (!preprocessIntersection(intersection, ray.getDir()))
        {
            return Color.BLACK;
        }
        Color color = calcColor(intersection, MAX_CALC_COLOR_LEVEL, INITIAL_K);

        if (scene.ambientLight != null) {
            color = color.add(scene.ambientLight.getIntensity().scale(intersection.geometry.getMaterial().kA));
        }

        return color;
    }

    /**
     * Preprocesses the intersection data for further calculations.
     */
    private boolean preprocessIntersection(Intersection intersection, Vector vector) {
        intersection.v = vector.normalize();
        intersection.normal = intersection.geometry.getNormal(intersection.point);
        intersection.vNormal = alignZero(intersection.v.dotProduct(intersection.normal));
        return intersection.vNormal != 0;
    }

    /**
     * Calculates the color at an intersection point with recursion support.
     */
    private Color calcColor(Intersection intersection, int level, Double3 k) {
        Color color = calcColorLocalEffects(intersection, k);
        return 1 == level ? color : color.add(calcGlobalEffects(intersection, level, k));
    }

    /**
     * Calculates the color at the intersection point based on local effects.
     */
    private Color calcColorLocalEffects(Intersection intersection, Double3 k)
    {
        Color color = intersection.geometry.getEmission();

        if (scene.lights != null) {
            for (LightSource lightSource : scene.lights) {
                if (setLightSource(intersection, lightSource)) {
                    Double3 ktr = transparency(intersection);
                    if (!(ktr.product(k).lowerThan(MIN_CALC_COLOR_K))) {
                        Color iL = lightSource.getIntensity(intersection.point).scale(ktr);
                        color = color.add(iL.scale(calcDiffuse(intersection)))
                                .add(iL.scale(calcSpecular(intersection)));
                    }
                }
            }
        }
        return color;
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
     * Calculates the specular (mirror-like) reflection component.
     */
    private Double3 calcSpecular(Intersection intersection) {
        Vector r = intersection.l.add(intersection.normal.scale(-2 * intersection.lNormal)).normalize();
        double vr = r.dotProduct(intersection.v) * (-1);
        return intersection.material.kS.scale(Math.max(0, Math.pow(vr, intersection.material.shininess)));
    }

    /**
     * Calculates the diffuse component of the color at the intersection point.
     */
    private Double3 calcDiffuse(Intersection intersection) {
        if (intersection.lNormal > 0) {
            return intersection.material.kD.scale(intersection.lNormal);
        }
        return intersection.material.kD.scale(intersection.lNormal * (-1));
    }

    /**
     * Calculates global effects (transparency and reflection).
     */
    private Color calcGlobalEffects(Intersection intersection, int level, Double3 k) {
        return calcColorGlobalEffect(constructRefractedRay(intersection), level, k, intersection.material.kT)
                .add(calcColorGlobalEffect(constructReflectedRay(intersection), level, k, intersection.material.kR));
    }

    /**
     * Calculates a single global effect (transparency or reflection).
     */
    private Color calcColorGlobalEffect(Ray ray, int level, Double3 k, Double3 kx) {
        Double3 kkx = k.product(kx);
        if (kkx.lowerThan(MIN_CALC_COLOR_K)) return Color.BLACK;
        Intersection intersection = findClosestIntersection(ray);
        if (intersection == null) {
            return scene.background != null ? scene.background.scale(kx) : Color.BLACK;
        }
        return preprocessIntersection(intersection, ray.getDir())
                ? calcColor(intersection, level-1, kkx).scale(kx) : Color.BLACK;
    }

    /**
     * Constructs a reflected ray.
     */
    private Ray constructReflectedRay(Intersection intersection) {
        Vector r = intersection.v.add(intersection.normal.scale(-2 * intersection.vNormal)).normalize();
        return new Ray(intersection.point, r, intersection.normal);
    }

    /**
     * Constructs a refracted ray.
     */
    private Ray constructRefractedRay(Intersection intersection) {
        return new Ray(intersection.point, intersection.v, intersection.normal);
    }

    /**
     * Calculates the transparency coefficient for shadow calculations.
     */
    private Double3 transparency(Intersection intersection) {
        Double3 ktr = Double3.ONE;
        Vector pointToLight = intersection.l.scale(-1);
        Ray shadowRay = new Ray(intersection.point, pointToLight, intersection.normal);
        double distanceLight = intersection.light.getDistance(intersection.point);
        List<Intersection> intersections = scene.geometries.calculateIntersections(shadowRay, distanceLight);

        if (intersections == null || intersections.isEmpty()) {
            return ktr;
        }

        for (Intersection i : intersections) {
            ktr = ktr.product(i.material.kT);
            if (ktr.lowerThan(MIN_CALC_COLOR_K)) {
                return Double3.ZERO;
            }
        }
        return ktr;
    }


    /**
     * Calculates the average transparency coefficient from multiple shadow rays (soft shadow).
     *
     * @param intersection the intersection data
     * @return average transparency from soft shadow rays
     */
    private Double3 softTransparency(Intersection intersection) {
        PointLight pointLight = (PointLight) intersection.light;
        double radius = pointLight.getRadius();
        if (radius <= 0) {
            return transparency(intersection); // fallback
        }

        List<Ray> rays = RayBeamGenerator.generateBeam(
                pointLight.getPosition(), intersection.point, intersection.normal,
                radius, 81); // 9x9 sampling

        Double3 total = Double3.ZERO;
        for (Ray r : rays) {
            Intersection temp = findClosestIntersection(r);
            if (temp == null) {
                total = total.add(Double3.ONE);
            } else {
                total = total.add(temp.material.kT);
            }
        }

        return total.reduce(rays.size());
    }



}