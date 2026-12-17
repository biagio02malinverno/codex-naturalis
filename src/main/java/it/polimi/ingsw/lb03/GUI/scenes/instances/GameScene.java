package it.polimi.ingsw.lb03.GUI.scenes.instances;

import it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.instances.Background;
import it.polimi.ingsw.lb03.GUI.components.custom.gameUIs.instances.CameraDragPlaneUI;
import it.polimi.ingsw.lb03.GUI.components.custom.gameUIs.instances.HandDisplayerUI;
import it.polimi.ingsw.lb03.GUI.components.custom.gameUIs.instances.SlidingPanelUI;
import it.polimi.ingsw.lb03.GUI.components.custom.utils.ImageLoader;
import it.polimi.ingsw.lb03.GUI.components.javafx.gameScene.PlayersPanel;
import it.polimi.ingsw.lb03.GUI.gameManagers.PanelManager;
import it.polimi.ingsw.lb03.GUI.gameManagers.ScenesManager;
import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.GUI.scenes.CustomScene;
import it.polimi.ingsw.lb03.models.GameItemsCollection;

import java.util.HashMap;

public class GameScene extends CustomScene {
    PlayersPanel playersPanel;

    @Override
    public void build() {
        super.build();

        instantiate(new Background(ImageLoader.load("/Asset_background.png")));

        CameraDragPlaneUI cameraDragPlaneUI = new CameraDragPlaneUI(
                new Vector2(.5f, .35f),
                new Vector2(.5f, .35f)
        );
        instantiate(cameraDragPlaneUI);

        HandDisplayerUI hand = new HandDisplayerUI(
                new Vector2(0.5f, 0.85f),
                new Vector2(0.5f, 0.15f),
                new Vector2(.05f, .5f)
        );


        ScenesManager.getInstance().getActiveCamera().setGameRegion(cameraDragPlaneUI.getTransform());

        SlidingPanelUI slidingPanelUI = new SlidingPanelUI(new Vector2(1.135f, 0.5f), new Vector2(.82f, 0.5f), new Vector2(0.18f, 0.5f));
        instantiate(slidingPanelUI);

        PanelManager.getInstance().updateStats(new GameItemsCollection(), 0);

        playersPanel = new PlayersPanel();
    }

    public void setTurn(String username) {
        playersPanel.setTurn(username);
    }

    public void updatePoints(HashMap<String, Integer> scores) {
        playersPanel.updatePoints(scores);
    }
}
