package it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.instances;

import it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.GameObject;
import it.polimi.ingsw.lb03.GUI.gameManagers.DragManager;
import it.polimi.ingsw.lb03.GUI.gameManagers.InputManager;
import it.polimi.ingsw.lb03.GUI.gameManagers.ScenesManager;
import it.polimi.ingsw.lb03.GUI.gameManagers.TimeManager;
import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/**
 * circular collider used for snapping on place cards and placing them
 **/
public class CircularCardPlacer extends GameObject {
    /**
     * radius of the collider in world coordinates
     **/
    private final float radius = 1.5f;

    public CircularCardPlacer(Vector2 position) {
        getTransform().position = position;
        getTransform().size = new Vector2(radius, radius);


        DragManager.getInstance().addPlacer(this);

        TimeManager.getInstance().doLater(() -> {
            InputManager.getInstance().addMouseListener(this);
        });

    }

    /**
     * overridden for circular collider
     **/
    @Override
    public boolean isInsideCollider(Vector2 targetScreenPosition) {
        return Vector2.sub(
                ScenesManager.getInstance().getActiveCamera().screenToWorldCoords(targetScreenPosition),
                getTransform().getWorldPosition()
        ).magnitude() <= radius;
    }

    @Override
    public void cleanup() {
        super.cleanup();
        DragManager.getInstance().removePlacer(this);
    }

    @Override
    public void render(GraphicsContext gc) {
        if (!ScenesManager.getInstance().debugMode)
            return;

        gc.setFill(Color.WHITE);
        gc.setGlobalAlpha(0.3f);
        Vector2 pos = getTransform().getScreenPositionWithTopLeftPivot();
        Vector2 size = getTransform().getScreenSize();
        gc.fillOval(pos.x, pos.y, size.x * 2, size.y * 2);
        gc.setGlobalAlpha(1);
    }
}
