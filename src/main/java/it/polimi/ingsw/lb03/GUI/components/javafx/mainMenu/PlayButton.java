package it.polimi.ingsw.lb03.GUI.components.javafx.mainMenu;

import it.polimi.ingsw.lb03.GUI.components.javafx.errors.ErrorPopUp;
import it.polimi.ingsw.lb03.GUI.components.javafx.ResizingButton;
import it.polimi.ingsw.lb03.GUI.gameManagers.ScenesManager;
import it.polimi.ingsw.lb03.GUI.scenes.instances.GameScene;
import it.polimi.ingsw.lb03.GUI.scenes.instances.GameSelectionMenu;
import it.polimi.ingsw.lb03.controllers.Store;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;

public class PlayButton extends ResizingButton {
    private final TextField textField;

    public PlayButton(TextField textField) {
        super(3);
        styleButton();
        setOnMouseClicked(this::startClickHandle);
        this.textField = textField;
    }


    private void styleButton() {
        setText("PLAY");
        setPrefHeight(70);
        setFont(Font.font("Verdana", FontWeight.BOLD, FontPosture.REGULAR, 30f));
        setStyle("-fx-background-color: #dcb200");
    }

    private void startClickHandle(MouseEvent m) {
        Store.getInstance().getAudio().playButtonPressedSound();

        String username = textField.getText();

        if (isUsernameInvalid(username)) {
            new ErrorPopUp("Invalid username");
            return;
        }

        Store.getInstance().setUsername(username);

        ScenesManager.getInstance().loadScene(new GameSelectionMenu());
    }

    private boolean isUsernameInvalid(String username) {
        return username.isBlank();
    }
}
