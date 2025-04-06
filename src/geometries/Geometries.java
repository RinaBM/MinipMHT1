package geometries;

public class Geometries
{
    @Override
    public List<Point> findIntersections(Ray ray)
    {
        List<Point> intersections = null;

        for (Intersectable geometry : geometries)
        {
            List<Point> geoIntersections = geometry.findIntersections(ray);
            if (geoIntersections != null)
            {
                if (intersections == null)
                {
                    intersections = new ArrayList<>();
                }
                intersections.addAll(geoIntersections);
            }
        }

        return intersections;
    }



}
