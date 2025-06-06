
package geometries;
import primitives.Vector;
import lighting.LightSource;
import primitives.Material;
import primitives.Point;
import primitives.Ray;
import java.util.*;

public abstract class Intersectable {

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

  public final List<Intersection> calculateIntersections(Ray ray) {
    return calculateIntersectionsHelper(ray);
  }

  protected abstract List<Intersection> calculateIntersectionsHelper(Ray ray);

  /***
   *  A uniform reference method for creating a list of intersection points of type Intersection
   * from an array of t values, for a ray and a data body
   */
  protected static List<Intersection> intersectionsFromTs(Geometry geometry, Ray ray, double... ts) {
    return Arrays.stream(ts)
            .filter(t -> t > 0)
            .mapToObj(t -> new Intersection(geometry, ray.getPoint(t), geometry.getMaterial()))
            .toList();
  }
}
