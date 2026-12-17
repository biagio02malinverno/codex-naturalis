package it.polimi.ingsw.lb03.GUI.components.custom.gameUIs;

import it.polimi.ingsw.lb03.GUI.components.custom.GameEntity;
import it.polimi.ingsw.lb03.GUI.maths.transforms.Transform;
import it.polimi.ingsw.lb03.GUI.maths.transforms.instances.ScreenTransform;
import it.polimi.ingsw.lb03.GUI.gameManagers.ScenesManager;

/**
 * Basic screen entity of a scene. <br>
 * GameUIs are described by a screen transform and a sprite. <br>
 * They can be rendered and subbed to event listeners lists <br>
 * GameUIs are always rendered after game objects
 **/
public abstract class GameUI extends GameEntity {
    public GameUI() {
        super(new ScreenTransform());
    }

    public GameUI(Transform transform) {
        super(transform);
    }
}
