package it.polimi.ingsw.lb03.GUI.components.javafx.gameSelectionMenu.games;

import javafx.scene.Node;
import javafx.scene.control.ScrollPane;

public class GamesScrollPane extends ScrollPane {
    private final ScrollingVBox vBox;

    public GamesScrollPane() {
        super();

        this.vBox = new ScrollingVBox(this);
        vBox.setSpacing(10);
        setContent(vBox);
        setFitToWidth(true);
        setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        setMaxWidth(700);
        setStyle("-fx-background: transparent; -fx-background-color: rgba(10,9,1,0.38); -fx-border-color: rgba(136,117,0,0.35); -fx-background-radius: 18; -fx-border-radius: 18");
    }


    public void add(Node... nodes) {
        vBox.add(nodes);
    }

    public void clear() {
        vBox.getChildren().clear();
    }
}
