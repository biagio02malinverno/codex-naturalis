package it.polimi.ingsw.lb03.GUI.components.custom;

import it.polimi.ingsw.lb03.GUI.gameManagers.InputManager;
import it.polimi.ingsw.lb03.GUI.gameManagers.ScenesManager;
import it.polimi.ingsw.lb03.GUI.gameManagers.TimeManager;
import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.GUI.maths.transforms.Transform;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.ScrollEvent;


/**
 * Basic entity of a scene. <br>
 * Game entities are described by transform and a sprite. <br>
 * They can be rendered and subbed to event listeners lists <br>
 **/
public abstract class GameEntity {
    private final Transform transform;
    private Image sprite = null;

    /**
     * only active game entities will be rendered
     **/
    private boolean isActive = true;

    public GameEntity(Transform transform) {
        this.transform = transform;
    }


    public final Transform getTransform() {
        return transform;
    }

    public final Image getSprite() {
        return sprite;
    }

    public final void setSprite(Image sprite) {
        this.sprite = sprite;
    }


    /**
     * calculates if the given target position is inside this game entity's rectangular collider,
     * defined by his screen position and his screen size.
     * Override this method for different collider shapes.
     *
     * @param targetScreenPosition position to test in screen coordinates
     * @return true iff the target position is inside the collider of this object
     **/
    public boolean isInsideCollider(Vector2 targetScreenPosition) {
        Vector2 screenPosition = transform.getScreenPosition();
        Vector2 screenSize = transform.getScreenSize();
        Vector2 topLeftCorner = Vector2.sub(screenPosition, screenSize);
        Vector2 bottomRightCorner = Vector2.add(screenPosition, screenSize);

        return targetScreenPosition.isInsideRectangle(
                topLeftCorner,
                bottomRightCorner
        );
    }

    /**
     * renders the current game entity based on its screen aspect and its sprite
     **/
    public void render(GraphicsContext gc) {
        if (!isActive)
            return;

        Vector2 drawPosition = transform.getScreenPositionWithTopLeftPivot();
        Vector2 drawSize = transform.getScreenSize();
        gc.drawImage(
                sprite,
                drawPosition.x,
                drawPosition.y,
                drawSize.x * 2,
                drawSize.y * 2
        );
    }


    public final boolean isActive() {
        return isActive;
    }

    public final void setActive(boolean active) {
        isActive = active;
    }


    /**
     * this method is called whenever a mouse button is pressed.
     * Override this to implement logic when the event occurs
     **/
    public void onMousePressed(MouseEvent mouseEvent) {
    }


    /**
     * this method is called whenever a mouse button is released.
     * Override this to implement logic when the event occurs
     **/
    public void onMouseReleased(MouseEvent mouseDragEvent) {
    }


    /**
     * this method is called whenever the mouse scroll wheel is used.
     * Override this to implement logic when the event occurs
     **/
    public void onMouseScroll(ScrollEvent scrollEvent) {
    }


    /**
     * this method is called once per frame before rendering the scene.
     * Override this to implement logic when the event occurs
     **/
    public void update() {
    }


    /**
     * this method is called whenever the stage is resized.
     * Override this to implement logic when the event occurs
     **/
    public void onResize() {
    }


    /**
     * cleans up this game object from the lists in which it's subbed.
     * This method is automatically called on destruction
     **/
    public void cleanup() {
        TimeManager.getInstance().doLater(() -> {
            InputManager.getInstance().removeMouseListener(this);
            TimeManager.getInstance().removeUpdater(this);
            ScenesManager.getInstance().removeResizable(this);
        });
    }
}
