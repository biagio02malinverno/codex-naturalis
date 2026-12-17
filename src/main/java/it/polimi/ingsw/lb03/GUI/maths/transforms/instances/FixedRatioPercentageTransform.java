package it.polimi.ingsw.lb03.GUI.maths.transforms.instances;

import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.GUI.maths.transforms.Transform;

public class FixedRatioPercentageTransform extends ScreenPercentageTransform {
    private float ratio;

    public FixedRatioPercentageTransform(Vector2 position, Vector2 size, float ratio, Transform parent) {
        super(position, size, parent);
        this.ratio = ratio;
    }

    @Override
    public Vector2 getScreenSize() {
        Vector2 screenSize = super.getScreenSize();
        float desiredHeight = screenSize.x / ratio;
        float desiredWidth = ratio * screenSize.y;

        if (desiredHeight <= screenSize.y)
            return new Vector2(screenSize.x, desiredHeight);
        else
            return new Vector2(desiredWidth, screenSize.y);
    }
}
