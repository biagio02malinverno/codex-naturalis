package it.polimi.ingsw.lb03.GUI.components.javafx.gameScene;

import it.polimi.ingsw.lb03.GUI.components.javafx.gameLobby.WhiteLabel;

public class GamePlayerLabel extends WhiteLabel {
    String defaultColor = "#c9bebe";
    String turnColor = "green";

    public GamePlayerLabel(String s) {
        super(s);
        setColor(defaultColor);
        setSize(20);
    }
}
