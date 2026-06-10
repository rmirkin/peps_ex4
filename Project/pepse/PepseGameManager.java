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


public class PepseGameManager extends GameManager {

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

        GameObject sun = Sun.create(windowDimensions, 30);
        gameObjects().addGameObject(sun, Layer.BACKGROUND + 1);

        GameObject sunHalo = SunHalo.create(sun);
        gameObjects().addGameObject(sunHalo, Layer.BACKGROUND);
        
        GameObject night = Night.create(windowDimensions, 30);
        gameObjects().addGameObject(night, Layer.FOREGROUND);
        
    }

    public static void main(String[] args) {
        new PepseGameManager().run();
    }
}