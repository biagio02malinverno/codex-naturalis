package it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.camera;

import it.polimi.ingsw.lb03.GUI.gameManagers.InputManager;
import it.polimi.ingsw.lb03.GUI.gameManagers.ScenesManager;
import it.polimi.ingsw.lb03.GUI.gameManagers.TimeManager;
import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import javafx.scene.input.KeyCode;

/**
 * A camera that can be moved using wasd,
 * zoom out with z and zoom in with x
 **/
public class WASDCamera extends Camera {

    public WASDCamera(Vector2 position) {
        super(position);

        TimeManager.getInstance().doLater(
                () -> TimeManager.getInstance().addUpdater(this)
        );

    }

    public void update() {
        InputManager inputManager = InputManager.getInstance();

        float xMov = 0, yMov = 0;
        if (inputManager.isKeyPressed(KeyCode.A))
            xMov -= 1;
        if (inputManager.isKeyPressed(KeyCode.D))
            xMov += 1;
        if (inputManager.isKeyPressed(KeyCode.W))
            yMov += 1;
        if (inputManager.isKeyPressed(KeyCode.S))
            yMov -= 1;

        handleMovementRequests(new Vector2(xMov, yMov));

        float deltaZoom = 0;
        if (inputManager.isKeyPressed(KeyCode.X))
            deltaZoom += 5f;
        if ((inputManager.isKeyPressed(KeyCode.Z)))
            deltaZoom -= 5f;

        handleZoomRequests(deltaZoom);
    }
}
