package it.polimi.ingsw.lb03.GUI.components.javafx.gameSelectionMenu.games;

import javafx.scene.Node;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

import java.util.Arrays;

public class ScrollingVBox extends VBox {
    ScrollPane scrollPane;


    public ScrollingVBox(ScrollPane scrollPane) {
        super();

        setFillWidth(true);
        this.scrollPane = scrollPane;
        scrollPane.setContent(this);
    }

    public void add(Node node) {
        getChildren().add(node);
    }

    public void add(Node... nodes) {
        Arrays.stream(nodes).forEach(this::add);
    }
}
