package geometries;

import primitives.Vector;
import lighting.LightSource;
import primitives.Material;
import primitives.Point;
import primitives.Ray;

import java.util.*;

import static primitives.Util.alignZero;

public abstract class Intersectable {

  // Bounding box is computed lazily after subclass initialization
  private BoundingBox bbox;

  /**
   * Compute this shape’s axis-aligned bounding box.
   *
   * @return the bounding box of this geometry
   */
  protected abstract BoundingBox computeBoundingBox();

  /**
   * @return the lazily computed bounding box for this shape, or null if none
   */
  public final BoundingBox getBoundingBox() {
    if (bbox == null) {
      bbox = computeBoundingBox();
    }
    return bbox;
  }

  /**
   * Public entry point: test the ray against the AABB first (if present),
   * then call the subclass’s intersection code (with distance).
   *
   * @param ray the ray to intersect
   * @param maxDistance maximum distance from ray origin to consider intersections
   * @return list of intersection objects or null if no intersections within distance
   */
  public final List<Intersection> calculateIntersections(Ray ray, double maxDistance) {
    return calculateIntersectionsHelper(ray, maxDistance);
  }

  /**
   * Public entry point without distance limitation.
   * Performs bounding box check before calling subclass.
   *
   * @param ray the ray to intersect
   * @return list of intersection objects or null if no intersection
   */
  public final List<Intersection> calculateIntersections(Ray ray) {
    BoundingBox b = getBoundingBox();
    if (b != null && !b.intersects(ray)) {
      return null;
    }
    return calculateIntersectionsHelper(ray);
  }

  /**
   * Compatibility fallback for BVHNode and Geometries that use
   * calculateIntersectionsHelper(Ray) without distance filtering.
   *
   * @param ray the ray to intersect
   * @return list of intersections
   */
  protected List<Intersection> calculateIntersectionsHelper(Ray ray) {
    return calculateIntersectionsHelper(ray, Double.POSITIVE_INFINITY);
  }

  /**
   * Abstract method for calculating intersections with maximum distance constraint.
   * Subclasses must implement this to provide geometry-specific intersection logic.
   *
   * @param ray the ray to check for intersections
   * @param maxDistance maximum distance from ray origin to consider intersections
   * @return list of intersection objects or null if no intersections within distance
   */
  protected List<Intersection> calculateIntersectionsHelper(Ray ray, double maxDistance){return null;};

  /**
   * Converts Intersection list to Point list
   *
   * @param ray the ray to intersect
   * @return list of points or null
   */
  public final List<Point> findIntersections(Ray ray) {
    var list = calculateIntersections(ray);
    return list == null ? null : list.stream().map(i -> i.point).toList();
  }

  /**
   * @return true if this shape has no volume/boundary
   */
  public boolean isEmpty() {
    BoundingBox b = getBoundingBox();
    return b == null || b.isEmpty();
  }

  /**
   * Helper to convert list of t-values to intersections with distance filtering.
   */
  protected static List<Intersection> intersectionsFromTs(Geometry geometry, Ray ray, double maxDistance, double... ts) {
    return Arrays.stream(ts)
            .filter(t -> t > 0 && alignZero(t - maxDistance) <= 0)
            .mapToObj(t -> new Intersection(geometry, ray.getPoint(t), geometry.getMaterial()))
            .toList();
  }

  public static class Intersection {
    public final Geometry geometry;
    public final Point point;
    public final Material material;
    public Vector normal;
    public primitives.Vector v;
    public double vNormal;
    public LightSource light;
    public Vector l;
    public double lNormal;

    public Intersection(Geometry geometry, Point point, Material material) {
      this.geometry = geometry;
      this.point = point;
      this.material = material;
    }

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
}
