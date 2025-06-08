package renderer;

import geometries.*;
import lighting.*;
import org.junit.jupiter.api.Test;
import primitives.*;
import scene.Scene;

/**
 * Custom image tests demonstrating transparency, reflection, and shadows
 * with multiple geometry types.
 *
 * @author Rina and Isca
 */
public class CustomImageTests {

    /**
     * Test creating a scene with four different geometry types:
     * - Reflective floor (Plane)
     * - Opaque red sphere
     * - Metallic blue triangle
     * - Transparent green cylinder
     *
     * This test demonstrates all the new effects: shadows, transparency, and reflection.
     */
    @Test
    void fourGeometriesWithEffects() {
        // יצירת הסצנה עם רקע דרמטי
        Scene scene = new Scene("Four Geometries with Effects")
                .setBackground(new Color(20, 30, 50))
                .setAmbientLight(new AmbientLight(new Color(15, 15, 20)));

        // 1. רצפה מבריקה - Plane עם השתקפות חזקה
        Geometry floor = new Plane(new Point(0, -2.5, 0), new Vector(0, 1, 0))
                .setEmission(new Color(30, 30, 35))
                .setMaterial(new Material()
                        .setKD(0.2)
                        .setKS(0.8)
                        .setKR(0.7)  // השתקפות חזקה
                        .setShininess(100));

        // 2. כדור אדום אטום - Sphere גדול
        Geometry redSphere = new Sphere(new Point(-1.5, 0, -2), 1.2)
                .setEmission(new Color(180, 50, 50))
                .setMaterial(new Material()
                        .setKD(0.7)
                        .setKS(0.3)
                        .setShininess(50));

        // 3. משולש כחול מתכתי - Triangle גדול ומבריק
        Geometry blueTriangle = new Triangle(
                new Point(2.5, 2, -1.5),
                new Point(1, -1.5, -1.5),
                new Point(4, -1.5, -1.5)
        )
                .setEmission(new Color(50, 80, 200))
                .setMaterial(new Material()
                        .setKD(0.2)
                        .setKS(0.6)
                        .setKR(0.8)  // מתכת מבריקה
                        .setShininess(120));

        // 4. צילינדר ירוק שקוף - Cylinder גדול
        Geometry greenCylinder = new Cylinder(
                new Ray(new Point(0.5, -2.5, -3.5), new Vector(0, 1, 0)),
                0.7,
                4
        )
                .setEmission(new Color(50, 150, 50))
                .setMaterial(new Material()
                        .setKD(0.1)
                        .setKS(0.2)
                        .setKT(0.8)  // שקיפות גבוהה
                        .setShininess(300));

        // הוספת כל הגופים לסצנה
        scene.geometries.add(floor, redSphere, blueTriangle, greenCylinder);

        // 5. תאורה מאוזנת - רק אור אחד חזק
        scene.lights.add(
                new SpotLight(new Color(400, 350, 300), new Point(2, 4, 1), new Vector(-1, -1, -1))
                        .setKl(0.0001)
                        .setKq(0.00001)
        );

        // יצירת המצלמה עם זווית דרמטית
        Camera camera = Camera.getBuilder()
                .setLocation(new Point(-1, 2, 4))
                .setDirection(new Point(0.5, -0.5, -2), new Vector(0, 1, 0))
                .setVpDistance(2.5)
                .setVpSize(5, 5)
                .setResolution(500, 500)
                .build()
                .setRayTracer(new SimpleRayTracer(scene));

        camera.renderImage()
                .writeToImage("fourGeometriesWithEffects");
    }
}