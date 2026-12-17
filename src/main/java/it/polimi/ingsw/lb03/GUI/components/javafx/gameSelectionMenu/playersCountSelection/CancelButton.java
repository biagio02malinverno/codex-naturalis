package it.polimi.ingsw.lb03.GUI.components.javafx.gameSelectionMenu.playersCountSelection;

import it.polimi.ingsw.lb03.GUI.components.javafx.PopUpPanel;
import it.polimi.ingsw.lb03.controllers.Store;
import javafx.scene.control.Button;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;

public class CancelButton extends Button {

    public CancelButton(PopUpPanel panel) {
        setText("Cancel");
        setPrefHeight(50);
        setFont(Font.font("Verdana", FontWeight.BOLD, FontPosture.REGULAR, 20f));
        setStyle("-fx-background-color: #cba501");
        setOnMouseClicked(e -> {
                    Store.getInstance().getAudio().playButtonPressedSound();
                    panel.close();
                }
        );
    }
}
