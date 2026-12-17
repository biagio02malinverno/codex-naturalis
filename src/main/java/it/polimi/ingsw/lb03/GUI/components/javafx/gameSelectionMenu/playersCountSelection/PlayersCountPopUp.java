package it.polimi.ingsw.lb03.GUI.components.javafx.gameSelectionMenu.playersCountSelection;

import it.polimi.ingsw.lb03.GUI.components.javafx.MenuGrid;
import it.polimi.ingsw.lb03.GUI.components.javafx.PopUpPanel;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class PlayersCountPopUp extends PopUpPanel {
    public PlayersCountPopUp() {
        super(400, 400, "#111515", "black");
        build();
    }

    private void build() {
        VBox panel = getPanel();

        //adding border
        panel.setStyle(panel.getStyle() + "-fx-border-color: white;");

        //creating header text
        Label headerText = new Label("Select room size");
        headerText.setStyle("-fx-text-fill: white");
        headerText.setFont(Font.font("Verdana", FontWeight.BOLD, 25));
        getHeader().getChildren().add(headerText);

        //creating body
        VBox buttons = new VBox();
        buttons.setAlignment(Pos.CENTER);
        buttons.setSpacing(20);
        buttons.setPadding(new Insets(20));

        //creating buttons
        Button b1 = new PlayersCountButton(2);
        Button b2 = new PlayersCountButton(3);
        Button b3 = new PlayersCountButton(4);


        buttons.getChildren().addAll(b1, b2, b3);
        getBody().getChildren().add(buttons);


        Button cancel = new CancelButton(this);
        getBottom().getChildren().add(cancel);
    }

}
