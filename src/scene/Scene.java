package scene;
//import lighting.LightSource;

import java.util.LinkedList;
import java.util.List;

import lighting.AmbientLight;
import geometries.Geometries;
import primitives.Color;

/**
 * Scene class representing a 3D scene.
 * This is a Plain Data Structure (PDS) with public fields and builder-like setters.
 */
public class Scene
{
    public String name;
    public Color background;
    public AmbientLight ambientLight;
    //public List<LightSource> lights = new LinkedList<>();
    public Geometries geometries = new Geometries();

    /**
     * Constructor for Scene with a name.
     * Initializes only the name field.
     *
     * @param name the name of the scene
     */
    public Scene(String name) {
        this.name = name;
    }

    /**
     * Setter for background color, returns this (builder style).
     *
     * @param background the background color
     * @return the current Scene instance
     */
    public Scene setBackground(Color background)
    {
        this.background = background;
        return this;
    }

    /**
     * Setter for ambient light, returns this (builder style).
     *
     * @param ambientLight the ambient light
     * @return the current Scene instance
     */
    public Scene setAmbientLight(AmbientLight ambientLight) {
        this.ambientLight = ambientLight;
        return this;
    }

    /**
     * Setter for geometries, returns this (builder style).
     *
     * @param geometries the geometries
     * @return the current Scene instance
     */
    public Scene setGeometries(Geometries geometries) {
        this.geometries = geometries;
        return this;
    }
}
