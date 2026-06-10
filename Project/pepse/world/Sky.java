package pepse.world;

import danogl.GameObject;
import danogl.util.Vector2;
import danogl.gui.rendering.RectangleRenderable;
import danogl.components.CoordinateSpace;


import java.awt.Color;

/**
 * Creates the sky background.
 */
public class Sky {
    
    private static final Color BASIC_SKY_COLOR = Color.decode("#80C6E5");

    /**
     * Creates the sky object for the whole window.
     *
     * @param windowDimensions size of the game window.
     * @return sky game object.
     */
    public static GameObject create(Vector2 windowDimensions) {
        GameObject sky = new GameObject(
        Vector2.ZERO,
        windowDimensions,
        new RectangleRenderable(BASIC_SKY_COLOR));

        sky.setCoordinateSpace(CoordinateSpace.CAMERA_COORDINATES);

        sky.setTag("sky");

        return sky;
    }

}
