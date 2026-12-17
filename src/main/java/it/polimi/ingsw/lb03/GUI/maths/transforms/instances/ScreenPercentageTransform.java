package it.polimi.ingsw.lb03.GUI.maths.transforms.instances;

import it.polimi.ingsw.lb03.GUI.gameManagers.ScenesManager;
import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.GUI.maths.transforms.Transform;


/**
 * A transform that stores position and size in screen percentage coordinates. <br><br>
 * Example: <br>
 * (0.1, 0.2)  ==>  10% of screen width and 20% of screen height.
 **/
public class ScreenPercentageTransform extends ScreenTransform {
    Transform parent;

    public ScreenPercentageTransform() {
        super();
    }

    public ScreenPercentageTransform(Vector2 position, Vector2 size) {
        super(position, size);
        parent = null;
    }

    public ScreenPercentageTransform(Vector2 position, Vector2 size, Transform parent) {
        super(position, size);
        this.parent = parent;
    }

    @Override
    public Vector2 getScreenPosition() {
        Vector2 parentSize = getParentSize();
        Vector2 parentPosition = getParentPosition();

        return percentageToScreen(parentSize, parentPosition, position);
    }

    @Override
    public Vector2 getScreenSize() {
        Vector2 parentSize = getParentSize();
        return new Vector2(size.x * parentSize.x, size.y * parentSize.y);
    }

    public static Vector2 parentRelatedPositionToScreenPosition(Vector2 childPosition, Transform parent) {
        Vector2 parentSize = parent.getScreenSize().mul(2);
        Vector2 parentPosition = parent.getScreenPositionWithTopLeftPivot();

        return percentageToScreen(parentSize, parentPosition, childPosition);
    }

    public static Vector2 parentRelatedSizeToScreenSize(Vector2 childSize, Transform parent) {
        Vector2 parentSize = parent.getScreenSize().mul(2);

        return new Vector2(childSize.x * parentSize.x, childSize.y * parentSize.y);
    }


    private static Vector2 percentageToScreen(Vector2 parentSize, Vector2 parentPosition, Vector2 position) {
        return new Vector2(parentPosition.x + position.x * parentSize.x, parentPosition.y + position.y * parentSize.y);
    }

    protected Vector2 getParentSize() {
        return (parent == null) ? new Vector2(ScenesManager.getInstance().getSceneWidth(), ScenesManager.getInstance().getSceneHeight()) : parent.getScreenSize().mul(2);
    }

    protected Vector2 getParentPosition() {
        return (parent == null) ? Vector2.zero : parent.getScreenPositionWithTopLeftPivot();
    }
}
