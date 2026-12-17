package it.polimi.ingsw.lb03.GUI.scenes.instances;

import it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.camera.Camera;
import it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.camera.FixedMovementCamera;
import it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.instances.Background;
import it.polimi.ingsw.lb03.GUI.components.custom.utils.ImageLoader;
import it.polimi.ingsw.lb03.GUI.components.javafx.mainMenu.Logo;
import it.polimi.ingsw.lb03.GUI.components.javafx.mainMenu.MainMenuGrid;
import it.polimi.ingsw.lb03.GUI.components.javafx.mainMenu.PlayButton;
import it.polimi.ingsw.lb03.GUI.components.javafx.mainMenu.UsernameField;
import it.polimi.ingsw.lb03.GUI.components.javafx.mainMenu.SoundButton;
import it.polimi.ingsw.lb03.GUI.gameManagers.ScenesManager;
import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.GUI.scenes.CustomScene;
import javafx.beans.Observable;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;

public class MainMenu extends CustomScene {
    private PlayButton playButton;
    private GridPane grid;
    private UsernameField usernameField;

    @Override
    public void build() {
        Camera cam = new FixedMovementCamera(1, new Vector2(1, 1));
        ScenesManager.getInstance().setActiveCamera(cam);

        instantiate(new Background(ImageLoader.load("/Asset_background.png")));

        grid = new MainMenuGrid();
        getStackPane().getChildren().add(grid);


        usernameField = new UsernameField();
        usernameField.textProperty().addListener(this::onTextChanged);
        playButton = new PlayButton(usernameField);


        grid.add(usernameField, 1, 2);

        Logo l = new Logo();

        grid.add(l, 1, 1);
        grid.widthProperty().addListener(c -> l.resize(0, 0));

        ImageView audio = new SoundButton();
        grid.add(audio, 0, 0);
    }

    private void onTextChanged(Observable observable, String oldText, String newText) {
        if (newText.isBlank())
            grid.getChildren().remove(playButton);
        else if (oldText.isBlank())
            grid.add(playButton, 1, 4);
    }

}
