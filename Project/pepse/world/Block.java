package pepse.world;

import danogl.GameObject;
import danogl.components.GameObjectPhysics;
import danogl.gui.rendering.Renderable;
import danogl.util.Vector2;


/**
 * Represents one square ground block.
 */
public class Block extends GameObject {

    /** The block side length in pixels. */
    public static final int SIZE = 30;

    /**
     * Creates a new block.
     *
     * @param topLeftCorner block position.
     * @param renderable block renderer.
     */
    public Block(Vector2 topLeftCorner, Renderable renderable) {
        super(topLeftCorner, Vector2.ONES.mult(SIZE), renderable);
        physics().preventIntersectionsFromDirection(Vector2.ZERO);
        physics().setMass(GameObjectPhysics.IMMOVABLE_MASS);

    }

}
