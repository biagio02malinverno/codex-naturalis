package it.polimi.ingsw.lb03.GUI.scenes;

import it.polimi.ingsw.lb03.GUI.components.custom.GameEntity;
import it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.GameObject;
import it.polimi.ingsw.lb03.GUI.components.custom.gameUIs.GameUI;
import it.polimi.ingsw.lb03.GUI.components.javafx.ResizableCanvas;
import it.polimi.ingsw.lb03.GUI.gameManagers.InputManager;
import it.polimi.ingsw.lb03.GUI.gameManagers.ScenesManager;
import it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.camera.Camera;
import it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.camera.WASDCamera;
import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.List;


/**
 * basic scene of the game that provides useful built in functionalities
 * such as event handling, a stack pane and a resizable canvas.  <br>
 * A scene is populated by instantiating game entities
 **/
public abstract class CustomScene extends Scene {
    private final List<GameObject> gameObjects = new ArrayList<>();
    private final List<GameUI> gameUIs = new ArrayList<>();
    private final StackPane stackPane;
    private final Canvas gameCanvas;
    private final GraphicsContext gc;

    /**
     * sets up the basic components for the scene as a stack pane and a canvas
     **/
    public CustomScene() {
        super(new StackPane(), ScenesManager.getInstance().getStageWidth(), ScenesManager.getInstance().getStageHeight());

        stackPane = (StackPane) getRoot();

        gameCanvas = new ResizableCanvas(ScenesManager.getInstance().getStageWidth(), ScenesManager.getInstance().getStageWidth());
        gc = gameCanvas.getGraphicsContext2D();

        stackPane.getChildren().add(gameCanvas);
    }

    /**
     * this method is called immediately after scene creation,
     * event handlers for the scene are set up here
     **/
    public final void awake() {
        gameCanvas.setOnKeyPressed(e -> InputManager.getInstance().handleKeysPressed(e));
        gameCanvas.setOnKeyReleased(e -> InputManager.getInstance().handleKeysReleased(e));
        gameCanvas.setOnMouseMoved(e -> InputManager.getInstance().handleMouseMoved(e));
        gameCanvas.setOnMouseDragged(e -> InputManager.getInstance().handleMouseMoved(e));
        gameCanvas.setOnMousePressed(e -> InputManager.getInstance().handleMousePressed(e));
        gameCanvas.setOnMouseReleased(e -> InputManager.getInstance().handleMouseReleased(e));
        gameCanvas.setOnScroll(e -> InputManager.getInstance().handleMouseScroll(e));
        start();
    }

    /**
     * this method is called after the scene is created.<br><br>
     * Override this method for setting up the scene
     **/
    public void start() {
    }

    /**
     * this method is called after the start method.<br><br>
     * Override this method for instantiating entities and javafx components,
     * the default build creates a WASDCamera for the scene
     **/
    public void build() {
        Camera deafultCamera = new WASDCamera(Vector2.zero);
        ScenesManager.getInstance().setActiveCamera(deafultCamera);
    }

    /**
     * @return scene stack pane, the root of the javafx scene
     **/
    public StackPane getStackPane() {
        return stackPane;
    }


    /**
     * instantiates the game entity in the scene. <br>
     * Instantiated entities will be rendered on each frame
     *
     * @param gameEntity game entity to be instantiated
     **/
    public final void instantiate(GameEntity gameEntity) {
        if (gameEntity instanceof GameObject)
            gameObjects.add((GameObject) gameEntity);
        else if (gameEntity instanceof GameUI)
            gameUIs.add((GameUI) gameEntity);
    }

    /**
     * destroys the game entity from the scene. <br>
     * Destroyed entities won't be rendered
     *
     * @param gameEntity game entity to be destroyed
     **/
    public final void destroy(GameEntity gameEntity) {
        if (gameEntity instanceof GameObject)
            gameObjects.remove((GameObject) gameEntity);
        else if (gameEntity instanceof GameUI)
            gameUIs.remove((GameUI) gameEntity);
        gameEntity.cleanup();
    }

    public boolean contains(GameUI ui) {
        return gameUIs.contains(ui);
    }

    /**
     * renders the scene and all game entities instantiated in it
     **/
    public final void render() {
        gc.clearRect(0, 0, getWidth(), getHeight());
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, getWidth(), getHeight());

        gameObjects.forEach(o -> o.render(gc));
        gameUIs.forEach(o -> o.render(gc));
    }

    private void remove(GameUI gameUI) {
        gameUIs.remove(gameUI);
    }

    public final void remove(GameObject gameObject) {
        gameObjects.remove(gameObject);
    }

    /**
     * renders the given gameUI on top of all the others entities from next frame
     **/
    public void renderAsLast(GameUI gameUI) {
        remove(gameUI);
        instantiate(gameUI);
    }

    /**
     * renders the given gameObject on top of all the others entities from next frame
     **/
    public void renderAsLast(GameObject gameObject) {
        remove(gameObject);
        instantiate(gameObject);
    }

}