package it.polimi.ingsw.lb03.GUI.gameManagers;

import it.polimi.ingsw.lb03.GUI.components.custom.GameEntity;
import it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.camera.Camera;
import it.polimi.ingsw.lb03.GUI.exceptions.NoActiveCameraException;
import it.polimi.ingsw.lb03.GUI.scenes.CustomScene;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public final class ScenesManager {
    private static ScenesManager instance;

    /**
     * in debug mode colliders are rendered
     **/
    public final boolean debugMode = false;

    private CustomScene activeScene;
    private Camera activeCamera;
    private Stage stage;


    public static ScenesManager getInstance() {
        if (instance == null)
            instance = new ScenesManager();
        return instance;
    }

    public Stage getStage() {
        return stage;
    }

    /**
     * game entities in this list will be notified on screen resize
     **/
    private final List<GameEntity> resizables = new ArrayList<>();

    /**
     * loads a new scene and closes the current scene if opened
     *
     * @param scene scene to load
     **/
    public void loadScene(CustomScene scene) {
        if (activeScene != null) closeScene();

        activeScene = scene;

        activeScene.widthProperty().addListener((observable, oldValue, newValue) -> notifyResize());
        activeScene.heightProperty().addListener((observable, oldValue, newValue) -> notifyResize());

        activeScene.awake();
        activeScene.build();

        stage.setScene(activeScene);
        stage.show();
    }

    /**
     * sets javafx stage, should be called on application launch
     **/
    public void setStage(Stage stage) {
        this.stage = stage;
    }


    /**
     * get width of the active scene
     *
     * @return width of the active scene
     **/
    public float getSceneWidth() {
        return (float) activeScene.getWidth();
    }


    /**
     * get height of the active scene
     *
     * @return height of the active scene
     **/
    public float getSceneHeight() {
        return (float) activeScene.getHeight();
    }

    public float getStageWidth() {
        return (float) stage.getWidth();
    }

    public float getStageHeight() {
        return (float) stage.getHeight();
    }


    /**
     * @return active scene, null if none is active
     **/
    public CustomScene getActiveScene() {
        return activeScene;
    }


    /**
     * force scene closure, can cause runtime exceptions.
     * use requestSceneClosure to avoid exceptions
     **/
    public void closeScene() {
        activeScene = null;
        activeCamera = null;
        DragManager.reset();
        PanelManager.reset();

        TimeManager.getInstance().doLater(() -> {
            resizables.clear();
            TimeManager.getInstance().clearUpdaters();
            InputManager.getInstance().clearMouseListeners();
        });
    }

    /**
     * set the camera that will render the scene
     *
     * @param camera camera to render from
     **/
    public void setActiveCamera(Camera camera) {
        activeCamera = camera;
    }

    /**
     * @return active camera for the current scene
     **/
    public Camera getActiveCamera() {
        if (activeCamera == null)
            throw new NoActiveCameraException();
        return activeCamera;
    }

    /**
     * adds a game entity to the list of resizables
     *
     * @param resizable game entity that needs to be notified on screen resize
     **/
    public void addResizable(GameEntity resizable) {
        resizables.add(resizable);
    }

    /**
     * removes a game entity to the list of resizables
     *
     * @param resizable game entity that no longer needs to be notified on screen resize
     **/
    public void removeResizable(GameEntity resizable) {
        resizables.remove(resizable);
    }

    /**
     * calls onResize method for each game entity in the resizables list
     **/
    public void notifyResize() {
        resizables.forEach(GameEntity::onResize);
    }

    /**
     * instantiates the game entity in the active scene.
     * Instantiated entities will be rendered on each frame
     *
     * @param gameEntity game entity to be instantiated
     **/
    public void Instantiate(GameEntity gameEntity) {
        activeScene.instantiate(gameEntity);
    }

    /**
     * destroys the game entity in the active scene.
     * Destroyed entities won't be rendered
     *
     * @param gameEntity game entity to be destroyed
     **/
    public void Destroy(GameEntity gameEntity) {
        activeScene.destroy(gameEntity);
    }
}
