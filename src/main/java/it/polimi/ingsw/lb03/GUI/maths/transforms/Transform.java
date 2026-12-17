package it.polimi.ingsw.lb03.GUI.maths.transforms;

import it.polimi.ingsw.lb03.GUI.maths.transforms.instances.WorldTransform;
import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.GUI.maths.transforms.instances.ScreenTransform;

/**
 * Math class that can store position and size in different coordinates systems. <br>
 * Transforms gives a uniform interface for their values through run time conversion.
 **/
public abstract class Transform {
    public Vector2 position;
    public Vector2 size;
    public Vector2 scale = new Vector2(1, 1);

    public Transform() {
        position = Vector2.zero;
        size = Vector2.zero;
    }

    public Transform(Vector2 position, Vector2 size) {
        this.position = position;
        this.size = size;
    }

    /**
     * @return the position stored in the transform converted in screen coordinates
     **/
    public abstract Vector2 getScreenPosition();

    /**
     * @return the size stored in the transform converted in screen coordinates
     **/
    public abstract Vector2 getScreenSize();

    /**
     * @return the position stored in the transform converted in world coordinates
     **/
    public abstract Vector2 getWorldPosition();


    /**
     * @return the size stored in the transform converted in world coordinates
     **/
    public abstract Vector2 getWorldSize();


    /**
     * @return the position of the top left pivot of the transform
     * converted in screen coordinates
     **/
    public Vector2 getScreenPositionWithTopLeftPivot() {
        return Vector2.sub(getScreenPosition(), getScreenSize());
    }

    /**
     * @return the aspect ratio of the transform's size
     **/
    public float getAspectRatio() {
        return size.x / size.y;
    }
}
