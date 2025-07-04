package renderer;

import geometries.Intersectable.Intersection;
import lighting.DirectionalLight;
import lighting.LightSource;
import lighting.PointLight;
import primitives.*;
import scene.Scene;

import java.util.List;

import static java.lang.Math.*;
import static primitives.Util.alignZero;

/**
 * Class SimpleRayTracer is a class of simple ray tracers
 */
public class SimpleRayTracer extends RayTracerBase {

    private static final int MAX_CALC_COLOR_LEVEL = 10;
    private static final double MIN_CALC_COLOR_K = 0.001;
    private static final Double3 INITIAL_K = Double3.ONE;
    private static final double EPS = 0.1;

    private double numOfRays;

    public SimpleRayTracer(Scene scene) {
        super(scene);
    }

    private Ray constructReflectedRay(Intersection intersection) {
        Vector r = intersection.v.add(intersection.normal.scale(-2 * intersection.vNormal)).normalize();
        return new Ray(intersection.point, r, intersection.normal);
    }

    private Ray constructRefractedRay(Intersection intersection) {
        return new Ray(intersection.point, intersection.v, intersection.normal);
    }

    private Color calcColor(Intersection intersection, Ray ray) {
        if (!preprocessIntersection(intersection, ray.getDir())) return Color.BLACK;
        Color color = calcColor(intersection, MAX_CALC_COLOR_LEVEL, INITIAL_K);
        if (scene.ambientLight != null) {
            color = color.add(scene.ambientLight.getIntensity().scale(intersection.geometry.getMaterial().kA));
        }
        return color;
    }

    private boolean preprocessIntersection(Intersection intersection, Vector vector) {
        intersection.v = vector.normalize();
        intersection.normal = intersection.geometry.getNormal(intersection.point);
        intersection.vNormal = alignZero(intersection.v.dotProduct(intersection.normal));
        return intersection.vNormal != 0;
    }

    private Color calcColor(Intersection intersection, int level, Double3 k) {
        Color color = calcColorLocalEffects(intersection, k);
        return level == 1 ? color : color.add(calcGlobalEffects(intersection, level, k));
    }

    private Color calcColorLocalEffects(Intersection intersection, Double3 k) {
        Color color = intersection.geometry.getEmission();
        if (scene.lights != null) {
            for (LightSource lightSource : scene.lights) {
                if (setLightSource(intersection, lightSource)) {
                    Double3 ktr = (intersection.light instanceof PointLight && ((PointLight) intersection.light).getRadius() > 0)
                            ? softTransparency(intersection)
                            : transparency(intersection);
                    if (!ktr.product(k).lowerThan(MIN_CALC_COLOR_K)) {
                        Color iL = lightSource.getIntensity(intersection.point).scale(ktr);
                        color = color.add(iL.scale(calcDiffuse(intersection)).add(iL.scale(calcSpecular(intersection))));
                    }
                }
            }
        }
        return color;
    }

    private boolean setLightSource(Intersection intersection, LightSource lightSource) {
        intersection.light = lightSource;
        intersection.l = lightSource.getL(intersection.point);
        intersection.lNormal = alignZero(intersection.l.dotProduct(intersection.normal));
        return alignZero(intersection.lNormal * intersection.vNormal) > 0;
    }

    private Double3 calcSpecular(Intersection intersection) {
        Vector r = intersection.l.add(intersection.normal.scale(-2 * intersection.lNormal)).normalize();
        double vr = r.dotProduct(intersection.v) * -1;
        return intersection.material.kS.scale(pow(max(0, vr), intersection.material.shininess));
    }

    private Double3 calcDiffuse(Intersection intersection) {
        return intersection.material.kD.scale(abs(intersection.lNormal));
    }

    private Color calcGlobalEffects(Intersection intersection, int level, Double3 k) {
        return calcColorGlobalEffect(constructRefractedRay(intersection), level, k, intersection.material.kT)
                .add(calcColorGlobalEffect(constructReflectedRay(intersection), level, k, intersection.material.kR));
    }

    private Color calcColorGlobalEffect(Ray ray, int level, Double3 k, Double3 kx) {
        Double3 kkx = k.product(kx);
        if (kkx.lowerThan(MIN_CALC_COLOR_K)) return Color.BLACK;
        Intersection intersection = findClosestIntersection(ray);
        if (intersection == null) return scene.background != null ? scene.background.scale(kx) : Color.BLACK;
        return preprocessIntersection(intersection, ray.getDir()) ? calcColor(intersection, level - 1, kkx).scale(kx) : Color.BLACK;
    }

    private Double3 transparency(Intersection intersection) {
        Double3 ktr = Double3.ONE;
        Vector pointToLight = intersection.l.scale(-1);
        Ray shadowRay = new Ray(intersection.point, pointToLight, intersection.normal);
        double distanceLight = intersection.light.getDistance(intersection.point);
        List<Intersection> intersections = scene.geometries.calculateIntersections(shadowRay, distanceLight);
        if (intersections != null) {
            for (Intersection i : intersections) {
                ktr = ktr.product(i.material.kT);
                if (ktr.lowerThan(MIN_CALC_COLOR_K)) return Double3.ZERO;
            }
        }
        return ktr;
    }

    private Double3 softTransparency(Intersection intersection) {
        PointLight pointLight = (PointLight) intersection.light;
        double radius = pointLight.getRadius();
        if (radius <= 0) return transparency(intersection);

        int res = (int) Math.round(Math.sqrt(this.numOfRays));
        BlackBoard board = new BlackBoard(
                res, radius,
                intersection.l,
                new Vector(0, -intersection.l.dotProduct(Vector.AXIS_Z), intersection.l.dotProduct(Vector.AXIS_Y)),
                pointLight.getPosition()
        );

        Double3 total = Double3.ZERO;
        int count = 0;

        // הסרתי את הדגימה הכפולה - רק לולאה אחת!
        for (int i = 0; i < res; i++) {
            for (int j = 0; j < res; j++) {
                Ray ray = board.constructRay(j, i, intersection.point);
                if (ray == null) continue;

                Ray shadowRay = new Ray(ray.getP0(), ray.getDir(), intersection.normal);
                List<Intersection> blocks = scene.geometries.calculateIntersections(shadowRay, pointLight.getDistance(intersection.point));

                Double3 ktr = Double3.ONE;
                if (blocks != null) {
                    for (Intersection b : blocks) {
                        ktr = ktr.product(b.material.kT);
                        if (ktr.lowerThan(MIN_CALC_COLOR_K)) {
                            ktr = Double3.ZERO;
                            break;
                        }
                    }
                }
                total = total.add(ktr);
                count++;
            }
        }

        return count == 0 ? Double3.ONE : total.reduce(count);
    }
    public SimpleRayTracer setNumOfRays(double numOfRays) {
        this.numOfRays = numOfRays;
        return this;
    }

    private Intersection findClosestIntersection(Ray ray) {
        List<Intersection> intersections = scene.geometries.calculateIntersections(ray);
        return intersections == null ? null : ray.findClosestIntersection(intersections);
    }

    @Override
    public Color traceRay(Ray ray) {
        Intersection intersection = findClosestIntersection(ray);
        return intersection == null ? scene.background : calcColor(intersection, ray);
    }
}
