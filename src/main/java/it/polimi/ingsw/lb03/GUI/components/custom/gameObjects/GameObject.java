package it.polimi.ingsw.lb03.GUI.components.custom.gameObjects;

import it.polimi.ingsw.lb03.GUI.components.custom.GameEntity;
import it.polimi.ingsw.lb03.GUI.maths.transforms.instances.WorldTransform;
import it.polimi.ingsw.lb03.GUI.gameManagers.ScenesManager;

/** Basic world entity of a scene. <br>
 *  Game objects are described by a world transform and a sprite. <br>
 *  They can be rendered and subbed to event listeners lists. <br>
 *  Game objects are always rendered before gameUIs **/
public abstract class GameObject extends GameEntity {
    public GameObject(){
        super(new WorldTransform());
    }
}

