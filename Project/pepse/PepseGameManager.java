package pepse;

import danogl.GameManager;
import danogl.gui.ImageReader;
import danogl.gui.SoundReader;
import danogl.gui.UserInputListener;
import danogl.gui.WindowController;
import danogl.util.Vector2;
import danogl.GameObject;
import danogl.collisions.Layer;
import pepse.world.Block;
import pepse.world.Sky;
import pepse.world.Terrain;
import pepse.world.daynight.Night;
import pepse.world.daynight.Sun;
import pepse.world.daynight.SunHalo;


/**
 * Runs the Pepse game and creates the first objects in the world.
 */
public class PepseGameManager extends GameManager {

    /**
     * Initializes the game objects that are currently ready.
     *
     * @param imageReader image reader for game assets.
     * @param soundReader sound reader for game sounds.
     * @param inputListener user input listener.
     * @param windowController controls the game window.
     */
    @Override
    public void initializeGame(
            ImageReader imageReader,
            SoundReader soundReader,
            UserInputListener inputListener,
            WindowController windowController) {

        super.initializeGame(imageReader, soundReader,
                inputListener, windowController);
    
        Vector2 windowDimensions = windowController.getWindowDimensions();

        GameObject sky = Sky.create(windowDimensions);
        gameObjects().addGameObject(sky, Layer.BACKGROUND);

        Terrain terrain = new Terrain(windowDimensions, 0);

        for (Block block : terrain.createInRange(0, (int) windowDimensions.x())) {
            gameObjects().addGameObject(block);
        }
        // TODO: Extend Terrain around the Avatar when the camera moves in the infinite world.
        // TODO: Pass terrain::groundHeightAt to Flora so trees can be placed on the ground.

        GameObject sun = Sun.create(windowDimensions, 30);
        gameObjects().addGameObject(sun, Layer.BACKGROUND + 1);

        GameObject sunHalo = SunHalo.create(sun);
        gameObjects().addGameObject(sunHalo, Layer.BACKGROUND);
        
        GameObject night = Night.create(windowDimensions, 30);
        gameObjects().addGameObject(night, Layer.FOREGROUND);

        // TODO: Create Avatar and place it on top of the terrain.
        // TODO: Connect Avatar animations to idle, run, and jump renderables from imageReader.
        // TODO: Create EnergyDisplay and connect it to Avatar energy updates.
        // TODO: Configure layers and collisions for avatar, terrain, trunks, leaves, and fruits.
        // TODO: Add camera tracking for Avatar.
        // TODO: Extract final gameplay constants after balancing the world.
        
    }

    /**
     * Starts the game.
     *
     * @param args command line arguments.
     */
    public static void main(String[] args) {
        new PepseGameManager().run();
    }
}
