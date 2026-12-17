package it.polimi.ingsw.lb03.GUI.components.custom.gameUIs.instances;

import it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.camera.Camera;
import it.polimi.ingsw.lb03.GUI.components.custom.gameUIs.GameUI;
import it.polimi.ingsw.lb03.GUI.gameManagers.*;
import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.GUI.maths.transforms.instances.ScreenPercentageTransform;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.ScrollEvent;
import javafx.scene.paint.Color;


/**
 * An invisible plane inside which mouse can be used to
 * move and zoom the camera
 **/
public class CameraDragPlaneUI extends GameUI {
    private boolean isDragging = false;

    public CameraDragPlaneUI(Vector2 positionInScreenPercentage, Vector2 sizeInScreenPercentage) {
        super(new ScreenPercentageTransform(positionInScreenPercentage, sizeInScreenPercentage));

        TimeManager.getInstance().doLater(() -> {
            InputManager.getInstance().addMouseListener(this);
            TimeManager.getInstance().addUpdater(this);
            DragManager.getInstance().setGamePlane(this);
        });

    }

    public void update() {

        //do nothing if a card dragger is being dragged or panel is opened
        if (DragManager.getInstance().isDragging())
            return;

        //stop dragging if left button is released
        if (!InputManager.getInstance().isMouseButtonPressed(MouseButton.PRIMARY)) {
            isDragging = false;
            return;
        }

        //move camera if dragging
        if (isDragging) {
            moveCamera();
        }
    }


    /**
     * adjusts the position of the camera based on the mouse movements
     **/
    private void moveCamera() {
        Camera camera = ScenesManager.getInstance().getActiveCamera();
        Vector2 deltaMoved = camera.screenToWorldVector(InputManager.getInstance().getMousePositionDelta());
        Vector2 newPosition = Vector2.sub(camera.getPosition(), deltaMoved);

        camera.setPosition(newPosition);
    }


    @Override
    public void onMousePressed(MouseEvent mouseEvent) {
        //if mouse left button is pressed start dragging
        if (mouseEvent.getButton() == MouseButton.PRIMARY && !PanelManager.getInstance().isPanelOpened())
            isDragging = true;
    }


    @Override
    public void onMouseScroll(ScrollEvent scrollEvent) {
        //zoom camera based on mouse scroll
        Camera camera = ScenesManager.getInstance().getActiveCamera();
        camera.handleZoomRequests((float) scrollEvent.getDeltaY());
    }

    @Override
    public void render(GraphicsContext gc) {
        if (!ScenesManager.getInstance().debugMode)
            return;

        gc.setFill(Color.GREEN);
        gc.setGlobalAlpha(0.2f);
        Vector2 pos = getTransform().getScreenPositionWithTopLeftPivot();
        Vector2 size = getTransform().getScreenSize();
        gc.fillRect(pos.x, pos.y, size.x * 2, size.y * 2);
        gc.setGlobalAlpha(1);
    }
}
