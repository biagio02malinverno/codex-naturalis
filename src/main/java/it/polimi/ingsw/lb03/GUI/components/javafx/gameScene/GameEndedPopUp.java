package it.polimi.ingsw.lb03.GUI.components.javafx.gameScene;

import it.polimi.ingsw.lb03.GUI.components.javafx.PopUpPanel;
import it.polimi.ingsw.lb03.GUI.components.javafx.gameLobby.WhiteLabel;
import it.polimi.ingsw.lb03.GUI.components.javafx.gameSelectionMenu.playersCountSelection.CancelButton;
import it.polimi.ingsw.lb03.GUI.components.javafx.gameSelectionMenu.playersCountSelection.PlayersCountButton;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.OverrunStyle;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class GameEndedPopUp extends PopUpPanel {

    public GameEndedPopUp(List<Map.Entry<String, Integer>> scores) {
        super(550, 100, "#111515", "black");
        build(scores);
    }

    private void build(List<Map.Entry<String, Integer>> scores) {
        VBox panel = getPanel();

        //adding border
        panel.setStyle(panel.getStyle() + "-fx-border-color: white;");

        //creating header text
        Label headerText = new Label("Game ended");
        headerText.setStyle("-fx-text-fill: white");
        headerText.setFont(Font.font("Verdana", FontWeight.BOLD, 25));
        getHeader().getChildren().add(headerText);

        //creating body
        VBox players = new VBox();
        players.setAlignment(Pos.CENTER);
        players.setSpacing(20);
        players.setPadding(new Insets(20));

        List<HBox> playerScoreList = new ArrayList<>();

        //creating scores
        scores.forEach(
                s -> {
                    HBox h = new HBox();
                    WhiteLabel pos = new WhiteLabel(scores.indexOf(s) + 1 + "°");
                    WhiteLabel name = new WhiteLabel(s.getKey());
                    name.textOverrunProperty().set(OverrunStyle.CLIP);
                    pos.textOverrunProperty().set(OverrunStyle.CLIP);
                    StackPane namePane = new StackPane(name);
                    WhiteLabel score = new WhiteLabel(s.getValue().toString());
                    h.getChildren().addAll(pos, namePane, score);
                    HBox.setHgrow(namePane, Priority.ALWAYS);
                    h.setSpacing(20);
                    playerScoreList.add(h);
                }
        );

        players.getChildren().addAll(playerScoreList);
        getBody().getChildren().add(players);


        Button cancel = new ExitButton(this);
        getBottom().getChildren().add(cancel);
    }
}
