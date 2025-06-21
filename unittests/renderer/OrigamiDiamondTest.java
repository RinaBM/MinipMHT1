package renderer;

import geometries.*;
import lighting.*;
import org.junit.jupiter.api.Test;
import primitives.*;
import scene.Scene;

/**
 * Creates a simplified version of the geometric ring with transparent triangles
 */
public class OrigamiDiamondTest {

    @Test
    void testGeometricRing() {
        Scene scene = new Scene("Geometric Ring")
                .setBackground(new Color(120, 149, 120)) // רקע אפור-לבן עדין
                .setAmbientLight(new AmbientLight(new Color(80, 80, 85)));

        // יצירת הטבעת הגיאומטרית - 12 משולשים בעיגול
        double radius = 35;
        Color[] ringColors = {
                new Color(179, 75, 106), // ורוד
                new Color(171, 88, 75), // אדום-כתום
                new Color(149, 100, 55), // כתום
                new Color(185, 158, 70), // צהוב-כתום
                new Color(111, 149, 45), // צהוב-ירוק
                new Color(84, 154, 84), // ירוק בהיר
                new Color(62, 158, 126), // ירוק-תכלת
                new Color(54, 112, 145), // תכלת
                new Color(60, 90, 159), // כחול בהיר
                new Color(87, 56, 149), // סגול-כחול
                new Color(114, 53, 145), // סגול
                new Color(146, 62, 115)  // ורוד-סגול
        };

        for (int i = 0; i < 12; i++) {
            double angle1 = i * 2 * Math.PI / 12;
            double angle2 = (i + 1) * 2 * Math.PI / 12;

            // נקודות החיצוניות
            Point outer1 = new Point(
                    Math.cos(angle1) * radius,
                    Math.sin(angle1) * radius,
                    0
            );
            Point outer2 = new Point(
                    Math.cos(angle2) * radius,
                    Math.sin(angle2) * radius,
                    0
            );

            // נקודות הפנימיות (רדיוס קטן יותר)
            Point inner1 = new Point(
                    Math.cos(angle1) * (radius * 0.6),
                    Math.sin(angle1) * (radius * 0.6),
                    0
            );
            Point inner2 = new Point(
                    Math.cos(angle2) * (radius * 0.6),
                    Math.sin(angle2) * (radius * 0.6),
                    0
            );

            // משולש חיצוני
            scene.geometries.add(
                    new Triangle(outer1, outer2, inner1)
                            .setEmission(ringColors[i])
                            .setMaterial(new Material()
                                    .setKD(0.6).setKS(0.3).setShininess(40)
                                    .setKT(0.3)) // שקיפות
            );

            // משולש פנימי
            scene.geometries.add(
                    new Triangle(outer2, inner2, inner1)
                            .setEmission(ringColors[i].scale(0.8)) // צבע כהה יותר
                            .setMaterial(new Material()
                                    .setKD(0.6).setKS(0.3).setShininess(40)
                                    .setKT(0.3)) // שקיפות
            );
        }



        // קווים גיאומטריים (משולשים דקים)
        for (int i = 0; i < 8; i++) {
            double x1 = (Math.random() - 0.5) * 100;
            double y1 = (Math.random() - 0.5) * 70;
            double x2 = x1 + (Math.random() - 0.5) * 30;
            double y2 = y1 + (Math.random() - 0.5) * 30;
            double z = -20 - Math.random() * 10;

            scene.geometries.add(
                    new Triangle(
                            new Point(x1, y1, z),
                            new Point(x2, y2, z),
                            new Point(x1 + 0.5, y1 + 0.5, z))
                            .setEmission(new Color(200, 200, 210))
                            .setMaterial(new Material()
                                    .setKD(0.8).setKS(0.1).setShininess(10)
                                    .setKT(0.6)) // שקיפות גבוהה
            );
        }

        // תאורה רכה
        scene.lights.add(
                new PointLight(new Color(400, 400, 420), new Point(-50, 50, 80))
                        .setKl(0.001).setKq(0.0001).setRadius(10)
        );

        scene.lights.add(
                new DirectionalLight(new Color(100, 100, 110), new Vector(0.3, -0.7, -0.5))
        );

        // Camera
        Camera camera = Camera.getBuilder()
                .setLocation(new Point(0, 0, 100))
                .setDirection(new Point(0, 0, 0), new Vector(0, 1, 0))
                .setVpSize(120, 80).setVpDistance(100)
                .setResolution(900, 600)
                .build();

        camera.setRayTracer(new SimpleRayTracer(scene).setNumOfRays(144));

        camera.renderImage().writeToImage("geometric_ring");
    }


}