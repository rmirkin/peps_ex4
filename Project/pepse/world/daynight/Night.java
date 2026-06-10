package pepse.world.daynight;

import danogl.GameObject;
import danogl.components.CoordinateSpace;
import danogl.gui.rendering.RectangleRenderable;
import danogl.util.Vector2;
import danogl.components.Transition;

import java.awt.Color;

/**
 * Creates the night overlay.
 */
public class Night {

    private static final Float MIDNIGHT_OPACITY = 0.5f;

    /**
     * Creates a night object that changes opacity during the day cycle.
     *
     * @param windowDimensions size of the game window.
     * @param cycleLength length of one day cycle.
     * @return night overlay game object.
     */
    public static GameObject create(Vector2 windowDimensions, float cycleLength) {
        GameObject night = new GameObject(
                Vector2.ZERO,
                windowDimensions,
                new RectangleRenderable(Color.BLACK));

        night.setCoordinateSpace(CoordinateSpace.CAMERA_COORDINATES);
        night.setTag("night");

        new Transition<>(
                night,
                night.renderer()::setOpaqueness,
                0f,
                MIDNIGHT_OPACITY,
                Transition.CUBIC_INTERPOLATOR_FLOAT,
                cycleLength / 2,
                Transition.TransitionType.TRANSITION_BACK_AND_FORTH,
                null);
        
        return night;
    }

    
}
