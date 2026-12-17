package it.polimi.ingsw.lb03.GUI.components.custom.gameUIs.instances;

import it.polimi.ingsw.lb03.GUI.components.custom.gameUIs.GameUI;
import it.polimi.ingsw.lb03.GUI.gameManagers.ScenesManager;
import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.GUI.maths.transforms.instances.FixedRatioTransform;
import it.polimi.ingsw.lb03.utils.Constants;

public class HoldableUI extends GameUI {

    public HoldableUI() {
        super(new FixedRatioTransform(
                Vector2.zero,
                Vector2.zero,
                Constants.CARD_ASPECT_RATIO
        ));
    }

    public void setPosition(Vector2 position) {
        getTransform().position = position;
    }


    public void setUIMode(boolean e) {
    }
}
