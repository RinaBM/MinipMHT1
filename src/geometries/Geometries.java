package geometries;
import primitives.Point;
import primitives.Ray;
import java.util.List;
import java.util.ArrayList;

public class Geometries
{
    private final List<Intersectable> geometries = new ArrayList<>();

    @Override
    public List<Point> findIntersections(Ray ray)
    {
        List<Point> result = null;  //List of all intersection points, starting from NULL

        for (Intersectable item : geometries)
        {
            List<Point> intersections = item.findIntersections(ray);
            if (intersections != null)
            {
                if (result == null)
                {
                    intersections = new ArrayList<>();
                }
                result.addAll(intersections);
            }
        }

        return result;
    }

}
