package it.polimi.ingsw.lb03.GUI.maths.transforms.instances;

import it.polimi.ingsw.lb03.GUI.maths.Vector2;

/**
 * A transform that stores position in screen coordinates. <br>
 * Its size represents the available region in which its screen size
 * will stretch by maintaining the aspect ratio. <br><br>
 * Example: <br>
 * size = (10, 10) and ratio = 2
 * <br> ==> <br>
 * screenSize = (10, 5)
 **/

public class FixedRatioTransform extends ScreenTransform {
    private final float ratio;

    public FixedRatioTransform(Vector2 position, Vector2 size, float ratio) {
        this.position = position;
        this.size = size;
        this.ratio = ratio;
    }


    @Override
    public Vector2 getScreenSize() {
        float desiredHeight = size.x / ratio;
        float desiredWidth = ratio * size.y;

        if (desiredHeight <= size.y)
            return new Vector2(size.x, desiredHeight).hadamardProd(scale);
        else
            return new Vector2(desiredWidth, size.y).hadamardProd(scale);
    }
}
