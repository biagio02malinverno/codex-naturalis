package it.polimi.ingsw.lb03.GUI.components.javafx.gameSelectionMenu.games;

import it.polimi.ingsw.lb03.GUI.components.javafx.MenuGrid;
import it.polimi.ingsw.lb03.controllers.Store;
import it.polimi.ingsw.lb03.models.MatchInfo;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;

public class MatchListScrollCell extends MenuGrid {
    Label roomNameLabel;
    Label playersLabel;
    int maxPlayers;

    MatchInfo matchInfo;

    public MatchListScrollCell(MatchInfo match) {
        super();
        boolean isFull = match.getPlayers().length == match.getMaxPlayers();

        if (isFull) {
            setDisable(true);
        }
        setOnMouseClicked(this::clickHandler);

        this.matchInfo = match;
        this.maxPlayers = match.getMaxPlayers();
        roomNameLabel = new Label(match.getName());
        // We use Math.max because the number of players can be 0 if the match has just been created
        // and the owner hasn't joined yet (a match with 0 players is not valid)
        playersLabel = new Label(Math.max(1, match.getPlayers().length) + "/" + maxPlayers);
        styleCell(isFull);
    }

    public void clickHandler(MouseEvent event) {
        Store.getInstance().getAudio().playButtonPressedSound();
        Store.getInstance().getController().joinGame(matchInfo);
    }

    private void styleCell(boolean isFull) {
        addRow(100);
        addColumn(70, HPos.LEFT);
        addColumn(10);
        addColumn(20, HPos.RIGHT);
        setMaxWidth(700);
        setPadding(new Insets(15));


        roomNameLabel.setFont(Font.font("Verdana", FontWeight.BOLD, FontPosture.REGULAR, 25f));
        roomNameLabel.setStyle("-fx-text-fill: black");
        add(roomNameLabel, 0, 0);

        playersLabel.setFont(Font.font("Verdana", FontWeight.BOLD, FontPosture.REGULAR, 25f));
        playersLabel.setStyle("-fx-text-fill: black");
        add(playersLabel, 2, 0);

        if (isFull) {
            setStyle("-fx-background-color: #1c1b1b; -fx-background-radius: 18");
        } else {
            setStyle("-fx-background-color: #dcb200; -fx-background-radius: 18");
        }
    }

    public void updatePlayers(int p) {
        playersLabel.setText(p + "/" + maxPlayers);
    }
}
