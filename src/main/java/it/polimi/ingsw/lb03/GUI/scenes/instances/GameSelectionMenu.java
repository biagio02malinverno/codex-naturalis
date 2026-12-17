package it.polimi.ingsw.lb03.GUI.scenes.instances;

import it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.camera.Camera;
import it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.camera.FixedMovementCamera;
import it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.instances.Background;
import it.polimi.ingsw.lb03.GUI.components.custom.utils.ImageLoader;
import it.polimi.ingsw.lb03.GUI.components.javafx.gameSelectionMenu.GameSelectionMenuGrid;
import it.polimi.ingsw.lb03.GUI.components.javafx.gameSelectionMenu.NewRoomButton;
import it.polimi.ingsw.lb03.GUI.components.javafx.gameSelectionMenu.games.GamesScrollPane;
import it.polimi.ingsw.lb03.GUI.components.javafx.gameSelectionMenu.games.MatchListScrollCell;
import it.polimi.ingsw.lb03.GUI.gameManagers.ScenesManager;
import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.GUI.scenes.CustomScene;
import it.polimi.ingsw.lb03.controllers.Store;
import it.polimi.ingsw.lb03.models.MatchInfo;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;

public class GameSelectionMenu extends CustomScene {
    private final GamesScrollPane scrollPane = new GamesScrollPane();

    @Override
    public void start() {
        if (!Store.getInstance().getController().connectToServerHub())
            ScenesManager.getInstance().loadScene(new MainMenu());

    }

    @Override
    public void build() {
        Camera cam = new FixedMovementCamera(1, new Vector2(1, 1));
        ScenesManager.getInstance().setActiveCamera(cam);

        instantiate(new Background(ImageLoader.load("/Asset_background.png")));

        GridPane grid = new GameSelectionMenuGrid();
        getStackPane().getChildren().add(grid);

        Label title = new Label("Join a room or create a new one");
        title.setFont(Font.font("Verdana", FontWeight.BOLD, FontPosture.REGULAR, 25));
        title.setStyle("-fx-text-fill: white");


        grid.add(title, 1, 1);
        grid.add(scrollPane, 1, 2);
        grid.add(new NewRoomButton(), 1, 4);
    }


    public void updateGamesList(MatchInfo[] matches) {
        scrollPane.clear();
        for (MatchInfo match : matches) {
            MatchListScrollCell cell = new MatchListScrollCell(match);
            scrollPane.add(cell);
        }
    }
}
