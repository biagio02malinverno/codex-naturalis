package it.polimi.ingsw.lb03.GUI.components.javafx.gameSelectionMenu;

import it.polimi.ingsw.lb03.GUI.components.javafx.ResizingButton;
import it.polimi.ingsw.lb03.GUI.components.javafx.gameSelectionMenu.playersCountSelection.PlayersCountPopUp;
import it.polimi.ingsw.lb03.controllers.Store;
import javafx.scene.input.MouseEvent;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;

public class NewRoomButton extends ResizingButton {

    public NewRoomButton() {
        super(4);
        styleButton();
        setOnMouseClicked(this::startClickHandler);
    }


    private void styleButton() {
        setText("New Room");
        setPrefHeight(70);
        setFont(Font.font("Verdana", FontWeight.BOLD, FontPosture.REGULAR, 30f));
        setStyle("-fx-background-color: #dcb200");
    }

    private void startClickHandler(MouseEvent m) {
        Store.getInstance().getAudio().playButtonPressedSound();
        new PlayersCountPopUp();
    }
}
