package geometries;
import primitives.Point;
import primitives.Ray;
import java.util.List;

public abstract interface Intersectable
{
  public List<Point> findIntersections(Ray ray);
}

