package it.polimi.ingsw.lb03.GUI.components.custom.gameUIs.instances;

import it.polimi.ingsw.lb03.GUI.components.custom.gameUIs.GameUI;
import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.GUI.maths.transforms.Transform;
import it.polimi.ingsw.lb03.GUI.maths.transforms.instances.FixedRatioPercentageTransform;
import javafx.scene.image.Image;

public class ImageViewUI extends GameUI {

    public ImageViewUI(Image image, Vector2 position, Vector2 size, Transform parent) {
        super(new FixedRatioPercentageTransform(
                position,
                size,
                (float) image.getWidth() / (float) image.getHeight(),
                parent
        ));

        setSprite(image);
    }
}
