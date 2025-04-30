package renderer;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import primitives.Point;
import primitives.Vector;
import primitives.Ray;
import geometries.Plane;
import geometries.Sphere;
import geometries.Triangle;

import java.util.List;
import java.util.ArrayList;

/**
 * Integration tests for Camera and geometries intersections
 */
public class CameraIntersectionsIntegrationTests
{

    /**
     * Helper method to generate rays through all pixels in the view plane.
     *
     * @param camera the camera
     * @return list of rays through the view plane
     */
    // done
    private List<Ray> generateRaysForViewPlane(Camera camera)
    {
        List<Ray> rays = new ArrayList<>();
        for (int i = 0; i < 3; i++)
        {
            for (int j = 0; j < 3; j++)
            {
                rays.add(camera.constructRay(3, 3, j, i));
            }
        }
        return rays;
    }


    /**
     * Integration test for Camera and Sphere intersection.
     * <p>
     * Creates a camera and a sphere, generates rays through a 3x3 view plane,
     * and verifies that the correct number of intersection points is found.
     * Expected number of intersections: 2.
     */
    @Test
    //done
    //, ובדיקה שיש 2 כמו שצפוי. בדיקה כמה חיתוכים יש בין הקרניים לספירה
    public void testSphereIntersections()
    {
        //בונים אובייקט Camera
        Camera camera = Camera.getBuilder()
                .setLocation(new Point(0, 0, 0))
                .setDirection(new Vector(0, 0, -1), new Vector(0, -1, 0))
                .setVpDistance(1)
                .setVpSize(3, 3)
                .setResolution(3, 3)
                .build();

        //יוצרים ספירה שמרכז שלה ב-(0,0,-3) ורדיוס 1.
        Sphere sphere = new Sphere(new Point(0, 0, -3), 1);

        //יוצרים רשימה של כל הקרניים שיוצאות מהמצלמה לכל הפיקסלים (3x3). על ידי שימוש במתודת העזר שבנינו קודם
        List<Ray> rays = generateRaysForViewPlane(camera);

        //מגדירים משתנה כדי לספור כמה חיתוכים מצאנו בסך הכל.
        int intersectionCount = 0;

        for (Ray ray : rays)  //מתחילים לעבור על כל קרן ברשימת הקרניים.
        {
            //עבור כל קרן:
            //בודקים אם יש חיתוכים (findIntersections(ray)).
            //אם אין (null) ➔ מוסיפים 0.
            //אם יש ➔ מוסיפים את מספר נקודות החיתוך שמצאנו.
            //למה צריך: כי קרן יכולה להיחתך בספירה ב־0, 1 או 2 נקודות.
            intersectionCount += sphere.findIntersections(ray) == null ? 0 : sphere.findIntersections(ray).size();
        }

        //בדיקה סופית:
        //מצפים שיהיו בדיוק 2 חיתוכים (לפי ההגדרות של הסצנה).
        //אם לא ➔ הטסט ייכשל ויוציא הודעת שגיאה: "Wrong number of intersections with Sphere".
        assertEquals(2, intersectionCount, "Wrong number of intersections with Sphere");
    }

    /**
     * Integration test for Camera and Plane intersection.
     * <p>
     * Creates a camera and a plane, generates rays through a 3x3 view plane,
     * and verifies that each ray intersects the plane exactly once,
     * totaling 9 intersection points.
     */
    //done
    @Test
    public void testPlaneIntersections()
    {
        Camera camera = Camera.getBuilder()
                .setLocation(new Point(0, 0, 0))
                .setDirection(new Vector(0, 0, -1), new Vector(0, -1, 0))
                .setVpDistance(1)
                .setVpSize(3, 3)
                .setResolution(3, 3)
                .build();

        //יוצרים מישור שממוקם ב-(0,0,-5) ומכוון קדימה בציר Z.
        //כלומר, המישור מאונך לקרניים (ניצב להן).
        Plane plane = new Plane(new Point(0, 0, -5), new Vector(0, 0, 1));

        //מייצרים את כל הקרניים שיוצאות מהמצלמה דרך כל הפיקסלים.
        List<Ray> rays = generateRaysForViewPlane(camera);

        int intersectionCount = 0;
        for (Ray ray : rays)
        {
            intersectionCount += plane.findIntersections(ray) == null ? 0 : plane.findIntersections(ray).size();
        }

        //מצפים שכל הקרניים ייפגשו עם המישור
        assertEquals(9, intersectionCount, "Wrong number of intersections with Plane");
    }

    /**
     * Integration test for Camera and Triangle intersection.
     * <p>
     * Creates a camera and a triangle, generates rays through a 3x3 view plane,
     * and verifies that only one ray intersects the triangle, totaling 1 intersection point.
     */
    //למה בהכרח רק חיתוך אחד
    @Test
    public void testTriangleIntersections()
    {
        Camera camera = Camera.getBuilder()
                .setLocation(new Point(0, 0, 0))
                .setDirection(new Vector(0, 0, -1), new Vector(0, -1, 0))
                .setVpDistance(1)
                .setVpSize(3, 3)
                .setResolution(3, 3)
                .build();


        Triangle triangle = new Triangle(new Point(0, 1, -2), new Point(1, -1, -2), new Point(-1, -1, -2));

        List<Ray> rays = generateRaysForViewPlane(camera);

        int intersectionCount = 0;
        for (Ray ray : rays)
        {
            intersectionCount += triangle.findIntersections(ray) == null ? 0 : triangle.findIntersections(ray).size();
        }

        assertEquals(1, intersectionCount, "Wrong number of intersections with Triangle");
    }
}
