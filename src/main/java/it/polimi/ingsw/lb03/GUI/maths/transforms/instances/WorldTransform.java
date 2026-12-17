package it.polimi.ingsw.lb03.GUI.maths.transforms.instances;

import it.polimi.ingsw.lb03.GUI.gameManagers.ScenesManager;
import it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.camera.Camera;
import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.GUI.maths.transforms.Transform;

/**
 * A transform that stores position and size in world coordinates
 **/
public class WorldTransform extends Transform {
    public WorldTransform() {
        super();
    }

    public WorldTransform(Vector2 worldPosition, Vector2 worldSize) {
        super(worldPosition, worldSize);
    }

    @Override
    public Vector2 getScreenPosition() {
        Camera camera = ScenesManager.getInstance().getActiveCamera();
        return camera.worldToScreenCoords(position);
    }

    @Override
    public Vector2 getScreenSize() {
        Camera camera = ScenesManager.getInstance().getActiveCamera();
        return camera.worldToScreenSize(size).hadamardProd(scale);
    }

    @Override
    public Vector2 getWorldPosition() {
        return position;
    }

    @Override
    public Vector2 getWorldSize() {
        return size.hadamardProd(scale);
    }
}
