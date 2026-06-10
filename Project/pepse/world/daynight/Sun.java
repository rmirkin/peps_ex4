package pepse.world.daynight;

import danogl.GameObject;
import danogl.components.CoordinateSpace;
import danogl.gui.rendering.OvalRenderable;
import danogl.util.Vector2;
import danogl.components.Transition;

import java.awt.Color;

public class Sun {
    private static final float SUN_SIZE = 100;

    public static GameObject create(Vector2 windowDimensions, float cycleLength) {
        GameObject sun = new GameObject(
                Vector2.ZERO,
                Vector2.ONES.mult(SUN_SIZE),
                new OvalRenderable(Color.YELLOW));

        sun.setCenter(new Vector2(
                windowDimensions.x() / 2,
                windowDimensions.y() / 3));

        sun.setCoordinateSpace(CoordinateSpace.CAMERA_COORDINATES);
        sun.setTag("sun");

        
        Vector2 initialSunCenter = sun.getCenter();

        Vector2 cycleCenter = new Vector2(
                windowDimensions.x() / 2,
                windowDimensions.y() * 2 / 3);

        new Transition<>(
                sun,
                (Float angle) -> sun.setCenter(
                        initialSunCenter.subtract(cycleCenter)
                                .rotated(-angle)
                                .add(cycleCenter)),
                0f,
                360f,
                Transition.LINEAR_INTERPOLATOR_FLOAT,
                cycleLength,
                Transition.TransitionType.TRANSITION_LOOP,
                null);
        
        return sun;
    }
}