package it.polimi.ingsw.lb03.GUI.scenes.instances;

import it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.camera.Camera;
import it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.camera.FixedMovementCamera;
import it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.instances.Background;
import it.polimi.ingsw.lb03.GUI.components.custom.utils.ImageLoader;
import it.polimi.ingsw.lb03.GUI.components.javafx.gameLobby.GameLobbyGrid;
import it.polimi.ingsw.lb03.GUI.gameManagers.ScenesManager;
import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.GUI.scenes.CustomScene;
import it.polimi.ingsw.lb03.models.Player;
import javafx.scene.layout.StackPane;

public class GameLobby extends CustomScene {
    GameLobbyGrid lobbyGrid;

    @Override
    public void build() {
        Camera cam = new FixedMovementCamera(1, new Vector2(1, 1));
        ScenesManager.getInstance().setActiveCamera(cam);

        instantiate(new Background(ImageLoader.load("/Asset_background.png")));

        StackPane pane = getStackPane();
        lobbyGrid = new GameLobbyGrid();


        pane.getChildren().add(lobbyGrid);
    }

    public void updatePlayerList(Player[] players, int maxPlayers) {
        lobbyGrid.updatePlayerList(players, maxPlayers);
    }

    public void removePlayer(String username) {
        lobbyGrid.removePlayer(username);
    }
}
