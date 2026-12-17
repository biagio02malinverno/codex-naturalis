package it.polimi.ingsw.lb03.GUI.components.javafx.gameSelectionMenu.playersCountSelection;

import it.polimi.ingsw.lb03.GUI.gameManagers.ScenesManager;
import it.polimi.ingsw.lb03.GUI.scenes.instances.GameLobby;
import it.polimi.ingsw.lb03.controllers.Store;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;

public class PlayersCountButton extends Button {

    private final Integer playersCount;

    public PlayersCountButton(int playersCount) {
        this.playersCount = playersCount;

        setText(this.playersCount + " Players");
        setPrefHeight(60);
        setFont(Font.font("Verdana", FontWeight.BOLD, FontPosture.REGULAR, 25f));
        setStyle("-fx-background-color: #dcb200");

        setOnMouseClicked(this::clickHandler);
    }

    private void clickHandler(MouseEvent m) {
        Store.getInstance().getAudio().playButtonPressedSound();
        Store.getInstance().getController().createNewGame(playersCount);
    }
}
