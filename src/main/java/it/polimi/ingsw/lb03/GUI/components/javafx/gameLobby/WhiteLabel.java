package it.polimi.ingsw.lb03.GUI.components.javafx.gameLobby;

import javafx.scene.control.Label;
import javafx.scene.text.Font;

public class WhiteLabel extends Label {

    public WhiteLabel(String text) {
        setText(text);
        Font font = Font.font("Verdana", 30);
        setStyle("-fx-text-fill: white");
        setFont(font);
    }

    public void setSize(double size) {
        setFont(Font.font("Verdana", size));
    }

    public void setColor(String color) {
        setStyle("-fx-text-fill: " + color);
    }

}
