package pepse.world.daynight;

import danogl.GameObject;
import danogl.components.CoordinateSpace;
import danogl.gui.rendering.OvalRenderable;
import danogl.util.Vector2;

import java.awt.Color;

/**
 * Creates a halo that follows the sun.
 */
public class SunHalo {

    private static final Color HALO_COLOR =
            new Color(255, 255, 0, 20);

    private static final float HALO_SIZE = 150;

    /**
     * Creates a halo object around the sun.
     *
     * @param sun sun object to follow.
     * @return sun halo game object.
     */
    public static GameObject create(GameObject sun) {

        GameObject sunHalo = new GameObject(
                Vector2.ZERO,
                Vector2.ONES.mult(HALO_SIZE),
                new OvalRenderable(HALO_COLOR));

        sunHalo.setCenter(sun.getCenter());

        sunHalo.setCoordinateSpace(
                CoordinateSpace.CAMERA_COORDINATES);

        sunHalo.setTag("sunHalo");

        sunHalo.addComponent(deltaTime ->
        sunHalo.setCenter(sun.getCenter()));
        
        return sunHalo;
    }
}
