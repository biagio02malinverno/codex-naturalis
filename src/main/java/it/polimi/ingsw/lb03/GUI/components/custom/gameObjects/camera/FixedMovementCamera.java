package it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.camera;

import it.polimi.ingsw.lb03.GUI.gameManagers.InputManager;
import it.polimi.ingsw.lb03.GUI.gameManagers.TimeManager;
import it.polimi.ingsw.lb03.GUI.maths.Vector2;

public class FixedMovementCamera extends Camera {
    private float movSpeed;
    private Vector2 direction;


    public FixedMovementCamera(float movSpeed, Vector2 direction) {
        super(Vector2.zero);

        this.movSpeed = movSpeed;
        this.direction = direction.normalized();

        TimeManager.getInstance().doLater(() -> TimeManager.getInstance().addUpdater(this));
    }

    @Override
    public void update() {
        Vector2 current = getTransform().position;
        getTransform().position = Vector2.add(current, direction.mul(TimeManager.getInstance().getDeltaTime() * movSpeed));
    }
}
