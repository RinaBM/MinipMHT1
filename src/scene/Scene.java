package scene;
//import lighting.LightSource;

import java.util.LinkedList;
import java.util.List;

import lighting.AmbientLight;
import geometries.Geometries;
import lighting.LightSource;
import primitives.Color;

/**
 * Scene class representing a 3D scene.
 * This is a Plain Data Structure (PDS) with public fields and builder-like setters.
 */
public class Scene
{
    public List<LightSource> lights = new LinkedList<>();
    public String name;
    public Color background;
    public AmbientLight ambientLight;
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
     * Sets the list of light sources in the scene.
     * @param lights list of light sources
     * @return the scene itself for method chaining
     */
    public Scene setLights(List<LightSource> lights)
    {
        this.lights = lights;
        return this;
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
