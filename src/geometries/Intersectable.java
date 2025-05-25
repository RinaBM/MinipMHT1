// --- קוד Refactoring למחלקה Intersectable ---

package geometries;

import primitives.Point;
import primitives.Ray;
import java.util.*;

public abstract class Intersectable {

  public static class Intersection {
    public final Geometry geometry;
    public final Point point;

    public Intersection(Geometry geometry, Point point) {
      this.geometry = geometry;
      this.point = point;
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

  /**
   * מתודת עזר אחידה ליצירת רשימת נקודות חיתוך מסוג Intersection
   * מתוך מערך ערכים של t, עבור קרן וגוף נתונים
   */
  protected static List<Intersection> intersectionsFromTs(Geometry geometry, Ray ray, double... ts) {
    return Arrays.stream(ts)
            .filter(t -> t > 0)
            .mapToObj(t -> new Intersection(geometry, ray.getPoint(t)))
            .toList();
  }
}
