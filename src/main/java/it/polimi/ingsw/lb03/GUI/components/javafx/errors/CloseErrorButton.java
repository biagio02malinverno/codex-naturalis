package it.polimi.ingsw.lb03.GUI.components.javafx.errors;

import it.polimi.ingsw.lb03.GUI.components.javafx.PopUpPanel;
import javafx.scene.control.Button;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;

public class CloseErrorButton extends Button {

    public CloseErrorButton(PopUpPanel panel) {
        setText("Close");
        setPrefHeight(40);
        setFont(Font.font("Verdana", FontWeight.BOLD, FontPosture.REGULAR, 20f));
        setStyle("-fx-background-color: #520000; -fx-text-fill: white");

        setOnMouseClicked(e -> panel.close());
    }
}
