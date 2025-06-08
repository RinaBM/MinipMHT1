
package geometries;
import primitives.Vector;
import lighting.LightSource;
import primitives.Material;
import primitives.Point;
import primitives.Ray;
import java.util.*;
import static primitives.Util.alignZero;


public abstract class Intersectable
{

  public static class Intersection
  {
    public final Geometry geometry;
    public final Point point;
    public final Material material;
    public Vector normal;
    public primitives.Vector v;
    public double vNormal;
    public LightSource light;
    public Vector l;
    public double lNormal;

    /**
     * Constructs an Intersection object with full initialization.
     * @param geometry the intersected geometry object
     * @param point    the intersection point
     * @param material the material of the geometry at the intersection point
     */
    public Intersection(Geometry geometry, Point point, Material material)
    {
      this.geometry = geometry;
      this.point = point;
      this.material = material;
    }

    /** Constructs an intersection using the geometry's material. */
    public Intersection(Geometry geometry, Point point) {
      this(geometry, point, geometry != null ? geometry.getMaterial() : null);
    }



    @Override
    public boolean equals(Object obj) {
      if (this == obj) return true;
      if (obj == null || getClass() != obj.getClass()) return false;
      Intersection other = (Intersection) obj;
      return geometry == other.geometry && point.equals(other.point);
    }

    @Override
    public String toString() {
      return "Intersection{" +
              "geometry=" + geometry +
              ", point=" + point +
              '}';
    }
  }

  public final List<Point> findIntersections(Ray ray) {
    var list = calculateIntersections(ray);
    return list == null ? null : list.stream().map(i -> i.point).toList();
  }

  /**
   * Calculates intersections of a ray with this geometry without distance limit.
   * @param ray the ray to check for intersections
   * @return list of intersection objects or null if no intersections
   */
  public final List<Intersection> calculateIntersections(Ray ray) {
    return calculateIntersections(ray, Double.POSITIVE_INFINITY);
  }

  /**
   * Calculates intersections of a ray with this geometry up to a maximum distance.
   * @param ray the ray to check for intersections
   * @param maxDistance maximum distance from ray origin to consider intersections
   * @return list of intersection objects or null if no intersections within distance
   */
  public final List<Intersection> calculateIntersections(Ray ray, double maxDistance) {
    return calculateIntersectionsHelper(ray, maxDistance);
  }

  /**
   * Abstract method for calculating intersections with maximum distance constraint.
   * Subclasses must implement this to provide geometry-specific intersection logic.
   * @param ray the ray to check for intersections
   * @param maxDistance maximum distance from ray origin to consider intersections
   * @return list of intersection objects or null if no intersections within distance
   */
  protected abstract List<Intersection> calculateIntersectionsHelper(Ray ray, double maxDistance);

  /**
   * Creates intersections from t values with distance filtering.
   */
  protected static List<Intersection> intersectionsFromTs(Geometry geometry, Ray ray, double maxDistance, double... ts) {
    return Arrays.stream(ts)
            .filter(t -> t > 0 && alignZero(t - maxDistance) <= 0)
            .mapToObj(t -> new Intersection(geometry, ray.getPoint(t), geometry.getMaterial()))
            .toList();
  }


}
