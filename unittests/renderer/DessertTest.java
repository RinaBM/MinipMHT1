package renderer;

import geometries.*;
import lighting.*;
import primitives.*;
import scene.Scene;
import org.junit.jupiter.api.Test;

/**
 * Test department to produce images of desserts with soft shadows
 * */
public class DessertTest {

    @Test
    void testDessertPartyScene()
    {
        Scene scene = new Scene("Dessert Party Scene")
                .setBackground(new Color(250, 220, 230))
                .setAmbientLight(new AmbientLight(new Color(8, 8, 10)));

        // Floor (marble-like)
        scene.geometries.add(
                new Plane(new Point(0, -60, 0), new Vector(0, 1, 0))
                        .setEmission(new Color(240, 200, 210))
                        .setMaterial(new Material().setKD(0.6).setKS(0.4).setShininess(50))
        );

        // === GEOMETRIC RING
        // Creating the geometric ring - 12 triangles in a circle
        double radius = 80;
        Color[] ringColors = {
                new Color(179, 75, 106), // pink
                new Color(171, 88, 75), // red -orange
                new Color(100, 66, 33), // orange
                new Color(185, 158, 70), // yellow - orange
                new Color(111, 149, 45), // yellow-green
                new Color(84, 154, 84), // emerald
                new Color(62, 158, 126), // Light green
                new Color(54, 112, 145), // blue
                new Color(60, 90, 159), // Light blue
                new Color(87, 56, 149), // Purple-blue
                new Color(114, 53, 145), // purple
                new Color(146, 62, 115)  // Pink-purple
        };

        for (int i = 0; i < 12; i++) {
            double angle1 = i * 2 * Math.PI / 12;
            double angle2 = (i + 1) * 2 * Math.PI / 12;

            // The outer points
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

            // Inner points (smaller radius)
            Point inner1 = new Point(
                    Math.cos(angle1) * (radius * 0.8),
                    Math.sin(angle1) * (radius * 0.8),
                    0
            );
            Point inner2 = new Point(
                    Math.cos(angle2) * (radius * 0.8),
                    Math.sin(angle2) * (radius * 0.8),
                    0
            );

            // External triangle
            scene.geometries.add(
                    new Triangle(outer1, outer2, inner1)
                            .setEmission(ringColors[i])
                            .setMaterial(new Material()
                                    .setKD(0.6).setKS(0.3).setShininess(40)
                                    .setKT(0.3))
            );

            // Inner triangle
            scene.geometries.add(
                    new Triangle(outer2, inner2, inner1)
                            .setEmission(ringColors[i].scale(0.8))
                            .setMaterial(new Material()
                                    .setKD(0.6).setKS(0.3).setShininess(40)
                                    .setKT(0.3))
            );
        }



        // Geometric lines (thin triangles)
        for (int i = 0; i < 8; i++) {
            double x1 = (Math.random() - 0.5) * 100;
            double y1 = (Math.random() - 0.5) * 70;
            double x2 = x1 + (Math.random() - 0.5) * 30;
            double y2 = y1 + (Math.random() - 0.5) * 30;
            double z = -30 - Math.random() * 10;

            scene.geometries.add(
                    new Triangle(
                            new Point(x1, y1, z),
                            new Point(x2, y2, z),
                            new Point(x1 + 0.5, y1 + 0.5, z))
                            .setEmission(new Color(200, 200, 210))
                            .setMaterial(new Material()
                                    .setKD(0.8).setKS(0.1).setShininess(10)
                                    .setKT(0.8))
            );
        }


        // === ICE CREAM  ===

        // Cone part 1 - front triangle
        scene.geometries.add(
                new Triangle(
                        new Point(-30, -58, 10),
                        new Point(-42, -18, 10),
                        new Point(-18, -18, 10))
                        .setEmission(new Color(205, 133, 63))
                        .setMaterial(new Material().setKD(0.7).setKS(0.3).setShininess(25))
        );

        // Cone part 2 - right triangle
        scene.geometries.add(
                new Triangle(
                        new Point(-30, -58, 10),
                        new Point(-18, -18, 10),
                        new Point(-30, -18, 25))
                        .setEmission(new Color(160, 100, 50))
                        .setMaterial(new Material().setKD(0.8).setKS(0.2).setShininess(20))
        );

        // Cone part 3 - left triangle
        scene.geometries.add(
                new Triangle(
                        new Point(-30, -58, 10),
                        new Point(-30, -18, 25),
                        new Point(-42, -18, 10))
                        .setEmission(new Color(180, 115, 55))
                        .setMaterial(new Material().setKD(0.8).setKS(0.2).setShininess(20))
        );


        // Flat round cup stand
        scene.geometries.add(
                new Cylinder(
                        new Ray(new Point(-30, -60, 10), new Vector(0, 1, 0)),
                        12,  // radius
                        2.5) // Small height for a flat circle
                        .setEmission(new Color(139, 69, 19))
                        .setMaterial(new Material().setKD(0.7).setKS(0.3).setShininess(25))
        );


        // Table base (circular)
        scene.geometries.add(
                new Cylinder(
                        new Ray(new Point(0, -60, 0), new Vector(0, 1, 0)),
                        70,  // radius
                        1)   // height
                        .setEmission(new Color(139, 69, 19))
                        .setMaterial(new Material().setKD(0.7).setKS(0.3).setShininess(25))
        );

        // Pink tablecloth with hanging semicircles
        for (int i = 0; i < 20; i++)
        {
            double angle = i * Math.PI * 2 / 20;
            double nextAngle = (i + 1) * Math.PI * 2 / 20;

            double x1 = Math.cos(angle) * 80;
            double z1 = Math.sin(angle) * 80;
            double x2 = Math.cos(nextAngle) * 80;
            double z2 = Math.sin(nextAngle) * 80;

            // Tablecloth top
            scene.geometries.add(
                    new Triangle(
                            new Point(0, -59, 0),
                            new Point(x1, -59, z1),
                            new Point(x2, -59, z2))
                            .setEmission(new Color(209, 118, 137))
                            .setMaterial(new Material().setKD(0.6).setKS(0.2).setShininess(15))
            );
        }



        // Scoop 1 - Strawberry
        scene.geometries.add(
                new Sphere(new Point(-30, -12, 10), 14)
                        .setEmission(new Color(255, 160, 180))
                        .setMaterial(new Material().setKD(0.4).setKS(0.6).setShininess(80).setKT(0.0))
        );

        // Scoop 2 - Mint
        scene.geometries.add(
                new Sphere(new Point(-32, 4, 15), 12)
                        .setEmission(new Color(144, 238, 144))
                        .setMaterial(new Material().setKD(0.4).setKS(0.6).setShininess(80).setKT(0.0))
        );

        // Scoop 3 - Vanilla
        scene.geometries.add(
                new Sphere(new Point(-28, 20, 18), 11)
                        .setEmission(new Color(255, 248, 220))
                        .setMaterial(new Material().setKD(0.4).setKS(0.6).setShininess(80).setKT(0.0))
        );

        // Cherry on top
        scene.geometries.add(
                new Sphere(new Point(-28, 32, 18), 2.5)
                        .setEmission(new Color(220, 20, 60))
                        .setMaterial(new Material().setKD(0.5).setKS(0.8).setShininess(100))
        );




        // === BIRTHDAY CAKE ===

        // The cake base
        createCakeLayer(scene, new Point(20, -60, 0), 25, 15, new Color(139, 69, 19));

        // Second layer
        createCakeLayer(scene, new Point(20, -45, 0), 18, 12, new Color(255, 160, 180));

        // Third layer
        createCakeLayer(scene, new Point(20, -33, 0), 12, 12, new Color(139, 69, 19));


        // Candles
        for (int i = 0; i < 5; i++)
        {
            double angle = i * Math.PI * 2 / 5;

            //רדיוס הנרות - שיהיו בתוך העוגה
            double candleX = 20 + Math.cos(angle) * 8;
            double candleZ = Math.sin(angle) * 8;

            // גוף הנר
            //הY פה - גובה בסיס הנר
            scene.geometries.add(
                    new Triangle(
                            new Point(candleX - 0.5, -21, candleZ - 0.5),
                            new Point(candleX + 0.5, -21, candleZ - 0.5),
                            //הY פה - גובה קצה הנר
                            new Point(candleX, -8, candleZ))
                            .setEmission(new Color(255, 255, 240))
                            .setMaterial(new Material().setKD(0.6).setKS(0.4).setShininess(30))
            );

            // להבה
            scene.geometries.add(
                    //הY פה - גובה הלהבה
                    new Sphere(new Point(candleX, -7, candleZ), 1.5)
                            .setEmission(new Color(255, 100, 0))
                            .setMaterial(new Material().setKD(0.3).setKS(0.1).setShininess(10))
            );
        }

        // === LIGHTING ===

// Main light source - הרחקתי ואיזנתי
        scene.lights.add(
                new PointLight(new Color(250, 200, 150), new Point(-80, 80, 100))  // הרחקתי ל-X=-80, Z=100
                        .setKl(0.002).setKq(0.0001).setRadius(35)  // רדיוס קטן יותר
        );

// Secondary light source - הרחקתי גם אותו
        scene.lights.add(
                new PointLight(new Color(180, 180, 200), new Point(80, 90, 80))  // הרחקתי ל-X=80
                        .setKl(0.003).setKq(0.0001).setRadius(30)
        );

// אור ייעודי לגלידה - מרחק בינוני
        scene.lights.add(
                new PointLight(new Color(150, 140, 120), new Point(-100, 40, 60))  // מרחק בינוני
                        .setKl(0.001).setKq(0.0001).setRadius(25)
        );

// Fill light
        scene.lights.add(
                new DirectionalLight(new Color(15, 12, 12), new Vector(0.3, -1, -0.5))
        );

// אור רך כללי
        scene.lights.add(
                new PointLight(new Color(80, 80, 100), new Point(0, 120, 120))  // מרחק גדול
                        .setKl(0.001).setKq(0.0001).setRadius(40)
        );

// Camera
        Camera camera = Camera.getBuilder()
                .setLocation(new Point(0, 40, 300))
                .setDirection(new Point(0, -10, 0), new Vector(0, 1, 0))
                .setVpSize(200, 200).setVpDistance(300)
                .setResolution(800, 800)
                .build();

// Enable soft shadows - הגדל מספר קרניים
        camera.setRayTracer(new SimpleRayTracer(scene).setNumOfRays(648)); // 25x25

        camera.renderImage().writeToImage("DessertPartyScene");
    }

    private void createCakeLayer(Scene scene, Point center, double radius, double height, Color color) {
        // Creating a cylinder with triangles
        int segments = 16;
        for (int i = 0; i < segments; i++) {
            double angle1 = i * 2 * Math.PI / segments;
            double angle2 = (i + 1) * 2 * Math.PI / segments;

            Vector offset1 = new Vector(Math.cos(angle1) * radius, 0, Math.sin(angle1) * radius);
            Vector offset2 = new Vector(Math.cos(angle2) * radius, 0, Math.sin(angle2) * radius);
            Vector heightOffset = new Vector(0, height, 0);

            Point p1 = center.add(offset1);
            Point p2 = center.add(offset2);
            Point p1Top = center.add(offset1).add(heightOffset);
            Point p2Top = center.add(offset2).add(heightOffset);

            // Sides
            scene.geometries.add(
                    new Triangle(p1, p2, p1Top)
                            .setEmission(color)
                            .setMaterial(new Material().setKD(0.6).setKS(0.4).setShininess(30))
            );

            scene.geometries.add(
                    new Triangle(p2, p2Top, p1Top)
                            .setEmission(color)
                            .setMaterial(new Material().setKD(0.6).setKS(0.4).setShininess(30))
            );

            // top
            scene.geometries.add(
                    new Triangle(center.add(heightOffset), p1Top, p2Top)
                            .setEmission(color.scale(0.85))
                            .setMaterial(new Material().setKD(0.5).setKS(0.5).setShininess(40))
            );
        }
    }



}