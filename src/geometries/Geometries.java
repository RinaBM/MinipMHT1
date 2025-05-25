package geometries;
import primitives.Ray;
import primitives.Point;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * A collection of geometric objects that can be intersected by a ray.
 */
public class Geometries extends Intersectable
{

    /** List of geometric objects */
    private final List<Intersectable> geometries = new LinkedList<>();

    /** Default constructor - creates an empty collection */
    public Geometries() {}

    /**
     * Constructor with initial geometric objects
     * @param geometries objects to add
     */
    public Geometries(Intersectable... geometries)
    {
        add(geometries);
    }

    /**
     * Adds objects to the collection
     * @param geometries objects to add
     */
    public void add(Intersectable... geometries)
    {
        for (Intersectable g : geometries)
        {
            this.geometries.add(g);
        }
    }

    /**
     * Finds intersection points with the ray (currently returns null)
     * @param ray the ray
     * @return null
     */
//    @Override
//    public List<Point> findIntersections(Ray ray)
//    {
//        List<Point> result = new ArrayList<>();
//
//        for (Intersectable item : geometries)
//        {
//            List<Point> intersections = item.findIntersections(ray);
//            if (intersections != null) {
//                result.addAll(intersections);
//            }
//        }
//
//        return result.isEmpty() ? null : result;
//    }


    @Override
    protected List<Intersection> calculateIntersectionsHelper(Ray ray)
    {
        List<Intersection> result = null;

        for (Intersectable item : geometries)
        {
            List<Intersection> intersections = item.calculateIntersections(ray);
            if (intersections != null)
            {
                if (result == null)
                {
                    result = new LinkedList<>();
                }
                result.addAll(intersections);
            }
        }

        return result;
    }




    /** קוד קודם
    @Override
    public List<Point> findIntersections(Ray ray) {
        List<Point> result = null;

        for (Intersectable item : geometries) {
            List<Point> intersections = item.findIntersections(ray);
            if (intersections != null) {
                if (result == null) {
                    result = new ArrayList<>();
                }
                result.addAll(intersections);
            }
        }

        return result;
    }
*/

}