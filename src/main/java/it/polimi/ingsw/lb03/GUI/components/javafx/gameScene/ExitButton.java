package it.polimi.ingsw.lb03.GUI.components.javafx.gameScene;

import it.polimi.ingsw.lb03.GUI.components.javafx.PopUpPanel;
import it.polimi.ingsw.lb03.GUI.gameManagers.ScenesManager;
import it.polimi.ingsw.lb03.GUI.scenes.instances.GameSelectionMenu;
import it.polimi.ingsw.lb03.GUI.scenes.instances.MainMenu;
import it.polimi.ingsw.lb03.controllers.Store;
import javafx.scene.control.Button;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;

public class ExitButton extends Button {

    public ExitButton(PopUpPanel panel) {
        setText("Exit");
        setPrefHeight(50);
        setFont(Font.font("Verdana", FontWeight.BOLD, FontPosture.REGULAR, 20f));
        setStyle("-fx-background-color: #cba501");
        setOnMouseClicked(e -> {
            Store.getInstance().getAudio().playButtonPressedSound();
            Store.getInstance().getGameClient().close();
            ScenesManager.getInstance().loadScene(new MainMenu());
        });
    }
}
