package it.polimi.ingsw.lb03.GUI.gameManagers;


import it.polimi.ingsw.lb03.GUI.components.custom.GameEntity;
import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import javafx.scene.input.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class InputManager {
    private static InputManager instance;

    /**
     * map of the keyboard keys, keys set on true are currently being pressed
     **/
    private final HashMap<KeyCode, Boolean> pressedKeysMap = new HashMap<>();

    /**
     * map of the mouse buttons, buttons set on true are currently being pressed
     **/
    private final HashMap<MouseButton, Boolean> pressedKMouseButtonsMap = new HashMap<>();

    private Vector2 realTimeMousePosition = Vector2.zero;
    private Vector2 mousePositionLastFrame = Vector2.zero;
    private Vector2 mousePositionThisFrame = Vector2.zero;

    /**
     * game entities in this list will be notified when a mouse event occurs
     **/
    public static final List<GameEntity> mouseListeners = new ArrayList<>();


    public static InputManager getInstance() {
        if (instance == null)
            instance = new InputManager();
        return instance;
    }


    /**
     * updates mouse position for the current frame
     **/
    public void updateMousePosition() {
        mousePositionLastFrame = new Vector2(mousePositionThisFrame.x, mousePositionThisFrame.y);
        mousePositionThisFrame = new Vector2(realTimeMousePosition.x, realTimeMousePosition.y);
    }

    public void handleKeysPressed(KeyEvent keyEvent) {
        pressedKeysMap.put(keyEvent.getCode(), true);
    }

    public void handleKeysReleased(KeyEvent keyEvent) {
        pressedKeysMap.put(keyEvent.getCode(), false);
    }

    public void handleMouseMoved(MouseEvent mouseEvent) {
        mousePositionLastFrame = realTimeMousePosition;
        realTimeMousePosition = new Vector2((float) mouseEvent.getX(), (float) mouseEvent.getY());
    }

    public void handleMousePressed(MouseEvent mouseEvent) {
        pressedKMouseButtonsMap.put(mouseEvent.getButton(), true);

        mouseListeners.stream()
                .filter(e -> e.isInsideCollider(mousePositionThisFrame))
                .forEach(mouseListener -> mouseListener.onMousePressed(mouseEvent));
    }

    public void handleMouseReleased(MouseEvent mouseEvent) {
        pressedKMouseButtonsMap.put(mouseEvent.getButton(), false);

        mouseListeners.stream()
                .filter(e -> e.isInsideCollider(mousePositionThisFrame))
                .forEach(mouseListener -> mouseListener.onMouseReleased(mouseEvent));
    }

    public void handleMouseScroll(ScrollEvent scrollEvent) {
        mouseListeners.stream()
                .filter(e -> e.isInsideCollider(mousePositionThisFrame))
                .forEach(mouseListener -> mouseListener.onMouseScroll(scrollEvent));
    }

    /**
     * @return mouse position this frame
     **/
    public Vector2 getMousePositionThisFrame() {
        return mousePositionThisFrame;
    }


    /**
     * @return mouse position last frame
     **/
    public Vector2 getMousePositionLastFrame() {
        return mousePositionLastFrame;
    }

    /**
     * @return distance between mouse position last frame and this frame
     **/
    public Vector2 getMousePositionDelta() {
        return Vector2.sub(mousePositionThisFrame, mousePositionLastFrame);
    }


    /**
     * @return true iff the key is currently being pressed
     **/
    public boolean isKeyPressed(KeyCode keyCode) {
        return pressedKeysMap.getOrDefault(keyCode, false);
    }

    /**
     * @return true iff the mouse button is currently being pressed
     **/
    public boolean isMouseButtonPressed(MouseButton mouseButton) {
        return pressedKMouseButtonsMap.getOrDefault(mouseButton, false);
    }


    /**
     * adds a game entity to the mouse listeners list
     *
     * @param listener game entity that needs to be notified on mouse events
     **/
    public void addMouseListener(GameEntity listener) {
        mouseListeners.add(listener);
    }

    /**
     * removes a game entity from the mouse listeners list
     *
     * @param listener game entity that no longer needs to be notified on mouse events
     **/
    public void removeMouseListener(GameEntity listener) {
        mouseListeners.remove(listener);
    }

    /**
     * removes all game entities from the mouse listeners list
     **/
    public void clearMouseListeners() {
        mouseListeners.clear();
    }
}