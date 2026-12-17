package it.polimi.ingsw.lb03.GUI.components.javafx;

import it.polimi.ingsw.lb03.GUI.gameManagers.ScenesManager;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class InfoText extends Label {
    public InfoText(String text) {
        super(text);
        setStyle("-fx-text-fill: rgba(255,255,255,1)");
        setFont(Font.font("Verdana", FontWeight.BOLD, 0));

        ScenesManager.getInstance().getActiveScene().getStackPane().getChildren().add(this);
    }

    public void setFontSize(double size) {
        setFont(Font.font("Verdana", FontWeight.BOLD, size));
    }

    public void close() {
        ScenesManager.getInstance().getActiveScene().getStackPane().getChildren().remove(this);
    }
}
