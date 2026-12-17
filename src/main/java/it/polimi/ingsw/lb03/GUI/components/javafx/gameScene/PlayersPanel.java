package it.polimi.ingsw.lb03.GUI.components.javafx.gameScene;

import it.polimi.ingsw.lb03.GUI.gameManagers.ScenesManager;
import it.polimi.ingsw.lb03.controllers.Store;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class PlayersPanel extends VBox {
    List<PlayerRow> rows = new ArrayList<>();

    public PlayersPanel() {
        super();

        setMaxSize(200, 0);
        setAlignment(Pos.CENTER);
        StackPane.setAlignment(this, Pos.TOP_LEFT);
        setTranslateX(10);
        setTranslateY(10);
        VBox.setVgrow(this, Priority.NEVER);
        setStyle("-fx-background-color: #1c1b1b; -fx-background-radius: 18; -fx-border-radius: 18; -fx-border-color: #564f4f");
        setPadding(new Insets(10));
        setSpacing(10);

        StackPane stackPane = ScenesManager.getInstance().getActiveScene().getStackPane();
        stackPane.getChildren().add(this);


        rows.add(new PlayerRow(Store.getInstance().getUsername()));
        Store.getInstance().getOtherPlayers().forEach(p -> rows.add(new PlayerRow(p)));


        getChildren().addAll(rows);
    }

    public void setTurn(String playersTurn) {
        rows.forEach(playerRow -> {
            if (playerRow.getLabel().getText().equals(playersTurn))
                playerRow.getLabel().setColor(playerRow.getLabel().turnColor);
            else
                playerRow.getLabel().setColor(playerRow.getLabel().defaultColor);
        });
    }

    public void updatePoints(HashMap<String, Integer> scores) {
        rows.forEach(playerRow -> {
            playerRow.getPoints().setText(scores.get(playerRow.getLabel().getText()).toString());
        });
    }
}
