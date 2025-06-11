package renderer;

import primitives.*;
import java.util.ArrayList;
import java.util.List;

    /**
     * Utility class for generating a beam of rays for super-sampling purposes such as soft shadows.
     * Generates a grid of rays distributed over a square target area.
     */
    public class RayBeamGenerator {

        /**
         * Generates a list of rays forming a beam from the source point to a target area around a center point.
         *
         * @param source    The source point (e.g., light source)
         * @param target    The target point (e.g., intersection point)
         * @param normal    A normal vector at the target point to orient the sampling grid
         * @param radius    The radius of the area to spread rays within (half-length of the square side)
         * @param samples   The total number of rays (should be a square number like 81 for 9x9 grid)
         * @return List of rays from the source to points spread within the area
         */
        public static List<Ray> generateBeam(Point source, Point target, Vector normal, double radius, int samples) {
            List<Ray> rays = new ArrayList<>();
            Vector dirToTarget = target.subtract(source).normalize();

            Vector vRight = dirToTarget.crossProduct(normal).normalize();
            Vector vUp = vRight.crossProduct(dirToTarget).normalize();

            int gridSize = (int) Math.sqrt(samples);
            double step = 2 * radius / (gridSize - 1);

            for (int i = 0; i < gridSize; i++) {
                for (int j = 0; j < gridSize; j++) {
                    double dx = -radius + i * step;
                    double dy = -radius + j * step;
                    Point offsetTarget = source.add(dirToTarget.scale(1))  // move slightly toward target
                            .add(vRight.scale(dx))
                            .add(vUp.scale(dy));
                    rays.add(new Ray(source, offsetTarget.subtract(source)));
                }
            }
            return rays;
        }
    }

