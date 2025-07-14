package geometries;

import primitives.Ray;
import java.util.ArrayList;
import java.util.List;

/**
 * Composite of multiple Intersectable objects.
 * Supports optional BVH optimization by grouping primitives hierarchically.
 */
public class Geometries extends Intersectable {

    /** List of all child geometries in the group */
    private final List<Intersectable> children = new ArrayList<>();

    /**
     * Constructs a composite geometry group from zero or more shapes.
     * @param elems array of Intersectable elements to include in this group
     */
    public Geometries(Intersectable... elems) {
        for (var e : elems) {
            if (e != null) children.add(e);
        }
    }

    /**
     * Adds more geometries to the group.
     * @param elems Intersectable elements to add
     */
    public void add(Intersectable... elems) {
        for (var e : elems) {
            if (e != null) children.add(e);
        }
    }

    /**
     * Returns the internal list of children geometries.
     * @return list of Intersectables
     */
    public List<Intersectable> getChildren() {
        return children;
    }

    /**
     * Computes the bounding box that contains all children.
     * @return the enclosing bounding box
     */
    @Override
    protected BoundingBox computeBoundingBox() {
        return BoundingBox.unionOf(children);
    }

    /**
     * Computes all intersections of the ray with geometries in the group.
     * @param ray the ray to intersect
     * @return list of intersections or null if none
     */
    @Override
    protected List<Intersection> calculateIntersectionsHelper(Ray ray) {
        List<Intersection> result = null;
        for (Intersectable g : children) {
            var hits = g.calculateIntersections(ray);
            if (hits != null) {
                if (result == null) result = new ArrayList<>();
                result.addAll(hits);
            }
        }
        return result;
    }

    /**
     * Returns true if the group has no geometries.
     * @return true if empty
     */
    public boolean isEmpty() {
        return children.isEmpty();
    }

    /**
     * Builds the BVH tree from current geometries (optional acceleration).
     * After building, replaces the children list with a single BVHNode root.
     */
    public void buildBVH() {
        if (children.size() <= 1) return;
        BVHNode root = BVHNode.build(children);
        children.clear();
        children.add(root);
    }
}
