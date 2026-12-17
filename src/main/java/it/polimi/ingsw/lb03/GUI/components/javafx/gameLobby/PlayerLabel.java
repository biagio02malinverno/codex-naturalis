package it.polimi.ingsw.lb03.GUI.components.javafx.gameLobby;

import javafx.geometry.Insets;
import javafx.scene.layout.StackPane;

public class PlayerLabel extends StackPane {
    private final String username;
    
    public PlayerLabel(String username) {
        this.username = username;

        getChildren().add(new WhiteLabel(username));
        setPadding(new Insets(10));
        setMaxWidth(300);
        setStyle("-fx-background-color: #1c1b1b; -fx-background-radius: 18; -fx-border-color: #564f4f; -fx-border-radius: 18");
    }

    public String getUsername() {
        return username;
    }
}
