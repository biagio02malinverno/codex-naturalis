package it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.camera;

import it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.GameObject;
import it.polimi.ingsw.lb03.GUI.gameManagers.ScenesManager;
import it.polimi.ingsw.lb03.GUI.gameManagers.TimeManager;
import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.GUI.maths.transforms.Transform;

/**
 * A game object that defines the position and the scale of
 * all the other game objects during rendering
 **/
public abstract class Camera extends GameObject {

    /**
     * Movement speed of the camera in viewWidths per second
     */
    private final float MOVEMENT_SPEED = 1f;

    /**
     * Zoom speed of the camera
     */
    private final float ZOOM_SPEED = .5f;


    /**
     * Max zoom of the camera view width in world coordinates
     */
    private final float MAX_ZOOM = 10f;

    /**
     * Min zoom of the camera view width in world coordinates
     */
    private final float MIN_ZOOM = 60f;

    /**
     * dimensions of the screen on which the camera will render
     **/
    private Vector2 screenCenter, screenSize;

    /**
     * horizontal field of view of the camera in world coordinates
     **/
    private float viewWidth = 30f;

    /**
     * Transform of the region on which the camera will render. <br>
     * If null the camera will use the scene dimensions
     **/
    private Transform gameRegion;

    public Camera(Vector2 position) {
        getTransform().position = position;
        updateScreenVectors();

        TimeManager.getInstance().doLater(
                () -> ScenesManager.getInstance().addResizable(this)
        );
    }

    public final void setViewWidth(float viewWidth) {
        this.viewWidth = viewWidth;
    }

    public final void setPosition(Vector2 position) {
        getTransform().position = position;
    }

    public final float getViewWidth() {
        return viewWidth;
    }

    public final Vector2 getPosition() {
        return getTransform().position;
    }


    /**
     * scales the view width camera by a factor proportional to the given delta zoom
     **/
    public final void handleZoomRequests(float deltaZoom) {
        float deltaTime = TimeManager.getInstance().getDeltaTime();
        float desiredViewWidth = getViewWidth() * (1 - ZOOM_SPEED * deltaTime * deltaZoom);
        setViewWidth(Math.min(MIN_ZOOM, Math.max(MAX_ZOOM, desiredViewWidth)));
    }

    /**
     * moves the camera in the given direction
     **/
    public final void handleMovementRequests(Vector2 direction) {
        getTransform().position = Vector2.add(
                getTransform().position,
                direction.normalized().mul(MOVEMENT_SPEED * TimeManager.getInstance().getDeltaTime() * getViewWidth())
        );
    }

    /**
     * converts the given world coordinates to screen coordinates
     **/
    public final Vector2 worldToScreenCoords(Vector2 coords) {
        Vector2 cameraPosition = getTransform().position;
        return new Vector2(
                (coords.x - cameraPosition.x) * screenSize.x / viewWidth + screenCenter.x,
                (cameraPosition.y - coords.y) * screenSize.x / viewWidth + screenCenter.y
        );
    }

    /**
     * converts the given screen coordinates to world coordinates
     **/
    public final Vector2 screenToWorldCoords(Vector2 coords) {
        Vector2 cameraPosition = getTransform().position;
        return new Vector2(
                cameraPosition.x + viewWidth * (coords.x - screenCenter.x) / screenSize.x,
                cameraPosition.y - viewWidth * (coords.y - screenCenter.y) / screenSize.x
        );
    }

    /**
     * converts the given world size to screen size
     **/
    public final Vector2 worldToScreenSize(Vector2 size) {
        return size.mul(getScreenWorldRatio());
    }

    /**
     * converts the given screen size to world size
     **/
    public final Vector2 screenToWorldSize(Vector2 size) {
        return size.div(getScreenWorldRatio());
    }

    /**
     * converts the given world vector to a screen vector
     **/
    public final Vector2 worldToScreenVector(Vector2 v) {
        return worldToScreenSize(v).flipY();
    }

    /**
     * converts the given screen vector to a world vector
     **/
    public final Vector2 screenToWorldVector(Vector2 v) {
        return screenToWorldSize(v).flipY();
    }

    /**
     * @return the screen size divided by the view width of the camera
     **/
    public final float getScreenWorldRatio() {
        return screenSize.x / viewWidth;
    }

    @Override
    public void onResize() {
        updateScreenVectors();
    }

    /**
     * Sets the game region of the camera.
     * The game region is a transform that defines region on which the camera will render. <br>
     * If null the camera will use the scene dimensions
     **/
    public final void setGameRegion(Transform gameRegion) {
        this.gameRegion = gameRegion;
        updateScreenVectors();
    }

    /**
     * updates region dimensions
     **/
    private void updateScreenVectors() {
        if (gameRegion == null) {
            Vector2 size = new Vector2(ScenesManager.getInstance().getSceneWidth() / 2, ScenesManager.getInstance().getSceneHeight() / 2);
            screenSize = size;
            screenCenter = size;
        } else {
            screenCenter = gameRegion.getScreenPosition();
            screenSize = gameRegion.getScreenSize();
        }
    }
}