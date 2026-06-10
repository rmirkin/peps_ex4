package pepse.world;

import danogl.gui.rendering.RectangleRenderable;
import danogl.util.Vector2;
import pepse.utils.ColorSupplier;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

public class Terrain {

    private static final int TERRAIN_DEPTH = 20;
    private static final Color BASE_GROUND_COLOR =
            new Color(212, 123, 74);

    private final Vector2 windowDimensions;
    private final int seed;
    private final float groundHeightAtX0;

    public Terrain(Vector2 windowDimensions, int seed) {
        this.windowDimensions = windowDimensions;
        this.seed = seed;
        this.groundHeightAtX0 = windowDimensions.y() * 2 / 3;
    }

    public float groundHeightAt(float x) {
        return groundHeightAtX0;
    }

    public List<Block> createInRange(int minX, int maxX) {
        List<Block> blocks = new ArrayList<>();

        int startX =
                (int) Math.floor((double) minX / Block.SIZE) * Block.SIZE;

        int endX =
                (int) Math.ceil((double) maxX / Block.SIZE) * Block.SIZE;

        for (int x = startX; x <= endX; x += Block.SIZE) {

            int topY =
                    (int) Math.floor(groundHeightAt(x) / Block.SIZE)
                            * Block.SIZE;

            for (int y = topY;
                 y < topY + TERRAIN_DEPTH * Block.SIZE;
                 y += Block.SIZE) {

                Block block = new Block(
                        new Vector2(x, y),
                        new RectangleRenderable(
                                ColorSupplier.approximateColor(
                                        BASE_GROUND_COLOR)));

                block.setTag("ground");
                blocks.add(block);
            }
        }

        return blocks;
    }
}