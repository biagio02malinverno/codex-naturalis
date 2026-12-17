package it.polimi.ingsw.lb03.GUI.components.javafx.gameScene;

import javafx.geometry.Pos;
import javafx.scene.control.OverrunStyle;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;

public class PlayerRow extends HBox {
    GamePlayerLabel label;
    GamePlayerLabel points;

    public PlayerRow(String username) {
        label = new GamePlayerLabel(username);
        points = new GamePlayerLabel("0");

        label.setTextOverrun(OverrunStyle.CLIP);

        setSpacing(20);
        setAlignment(Pos.BASELINE_RIGHT);

        StackPane pane = new StackPane(label);
        pane.setAlignment(Pos.CENTER);
        HBox.setHgrow(pane, Priority.ALWAYS);

        getChildren().addAll(pane, points);
    }

    public GamePlayerLabel getLabel() {
        return label;
    }

    public GamePlayerLabel getPoints() {
        return points;
    }
}
