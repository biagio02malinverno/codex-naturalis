package it.polimi.ingsw.lb03.GUI.maths.transforms.instances;

import it.polimi.ingsw.lb03.GUI.gameManagers.ScenesManager;
import it.polimi.ingsw.lb03.GUI.maths.transforms.Transform;
import it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.camera.Camera;
import it.polimi.ingsw.lb03.GUI.maths.Vector2;


/**
 * A transform that stores position and size in screen coordinates
 **/
public class ScreenTransform extends Transform {

    public ScreenTransform() {
        super();
    }

    public ScreenTransform(Vector2 screenPosition, Vector2 screenSize) {
        super(screenPosition, screenSize);
    }

    @Override
    public Vector2 getScreenPosition() {
        return position;
    }

    @Override
    public Vector2 getScreenSize() {
        return size.hadamardProd(scale);
    }

    @Override
    public Vector2 getWorldPosition() {
        Camera camera = ScenesManager.getInstance().getActiveCamera();
        return camera.screenToWorldCoords(getScreenPosition());
    }

    @Override
    public Vector2 getWorldSize() {
        Camera camera = ScenesManager.getInstance().getActiveCamera();
        return camera.screenToWorldSize(getScreenSize()).hadamardProd(scale);
    }
}