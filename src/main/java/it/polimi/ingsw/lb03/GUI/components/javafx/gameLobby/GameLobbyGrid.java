package it.polimi.ingsw.lb03.GUI.components.javafx.gameLobby;

import it.polimi.ingsw.lb03.controllers.Store;
import it.polimi.ingsw.lb03.models.Player;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class GameLobbyGrid extends BorderPane {
    private VBox playerListBox;
    private int currentPlayers, maxPlayers;
    private Label message;


    public GameLobbyGrid() {
        buildTopMessage();
        buildCenter();
        buildBottom();
    }

    private void buildTopMessage() {
        message = new WhiteLabel("Waiting for players... (1/4)");
        setAlignment(message, Pos.CENTER);
        setMargin(message, new Insets(20));

        setTop(message);
    }

    private void updateTopMessage(int currentPlayers, int maxPlayers) {
        message.setText("Waiting for players... (" + currentPlayers + "/" + maxPlayers + ")");
    }

    private void buildCenter() {
        playerListBox = new VBox();
        playerListBox.setAlignment(Pos.CENTER);
        playerListBox.setSpacing(20);
        setAlignment(playerListBox, Pos.CENTER);

        setCenter(playerListBox);
    }


    public void buildBottom() {
        Button backButton = new Button("Back");
        backButton.setPrefHeight(60);
        backButton.setFont(Font.font("Verdana", FontWeight.BOLD, FontPosture.REGULAR, 25f));
        backButton.setStyle("-fx-background-color: #dcb200");
        setAlignment(backButton, Pos.CENTER);
        setMargin(backButton, new Insets(20));

        backButton.setOnMouseClicked((e) -> {
            Store.getInstance().getAudio().playButtonPressedSound();
            Store.getInstance().getController().leaveLobby();
        });

        setBottom(backButton);
    }

    public void updatePlayerList(Player[] players, int maxPlayers) {
        this.maxPlayers = maxPlayers;
        this.currentPlayers = players.length;

        playerListBox.getChildren().clear();
        Arrays.stream(players).forEach(p -> playerListBox.getChildren().add(new PlayerLabel(p.getName())));
        updateTopMessage(currentPlayers, maxPlayers);
    }

    public void removePlayer(String username) {
        List<Node> children = playerListBox.getChildren();

        children.removeIf(c -> Objects.equals(((PlayerLabel) c).getUsername(), username));

        updateTopMessage(--currentPlayers, maxPlayers);
    }

}
