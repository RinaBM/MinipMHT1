package geometries;
// bla bla bla

import primitives.Point;

/**
 * Triangle represents a triangle in 3D space defined by 3 vertices.
 * It is a subclass of Polygon with exactly 3 vertices
 */
public class Triangle extends Polygon {

    /**
     * Constructs a Triangle from three points.
     *
     * @param p1 first vertex
     * @param p2 second vertex
     * @param p3 third vertex
     */
    public Triangle(Point p1, Point p2, Point p3) {
        super(p1, p2, p3);
    }
    Plane plane = new Plane(
            new Point(0, 0, 1),
            new Point(1, 0, 1),
            new Point(0, 1, 1)
    );

}
